package com.sky.service.impl;

import com.sky.dto.FootballMatchDTO;
import com.sky.entity.*;
import java.time.LocalDate;
import java.util.List;
import com.sky.result.PageResult;
import com.sky.vo.FootballCatalogVO;
import com.sky.mapper.FootballMapper;
import com.sky.service.FootballService;
import com.sky.service.FootballAssets;
import com.sky.service.FootballFormationService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;
import java.util.*;

// 资料共用，球队与位置只记录在具体场次的阵容中。
@Service
@RequiredArgsConstructor
public class FootballServiceImpl implements FootballService {
    // 注入足球表的读写接口
    private final FootballMapper mapper;
    private final FootballAssets assets;
    private final FootballFormationService formations;

    // 管理端初始化选择器
    @Override
    public FootballCatalogVO catalog() {
        List<FootballPlayer> players = mapper.players();
        players.forEach(player -> player.setAvatarUrl(assets.url(player.getAvatar())));
        return new FootballCatalogVO(mapper.competitions(), mapper.seasons(), mapper.teams(), players, formations.templates());
    }

    // 清理并校验档案名称
    private String name(String value, int limit) {
        Assert.hasText(value, "请填写名称");
        Assert.isTrue(value.trim().length() <= limit, "名称过长");
        return value.trim();
    }

    // 保存赛事分类，保持原编号
    @Override
    public Long saveCompetition(FootballCompetition item) {
        item.setName(name(item.getName(), 80));
        Assert.isTrue("杯赛".equals(item.getType()) || "联赛".equals(item.getType()), "请选择赛事类型");
        if (item.getId() == null) mapper.insertCompetition(item);
        else Assert.isTrue(mapper.updateCompetition(item) == 1, "赛事不存在");
        return item.getId();
    }

    // 修改前锁定届次，确保已录比赛仍在年份范围内
    @Override
    @Transactional
    public Long saveSeason(FootballSeason item) {
        item.setName(name(item.getName(), 120));
        Assert.notNull(item.getCompetitionId(), "请选择赛事");
        Assert.isTrue(item.getStartYear() != null && item.getEndYear() != null
                && item.getStartYear() >= 1930 && item.getEndYear() <= 9999
                && item.getEndYear() >= item.getStartYear(), "请检查届次起止年份");
        if (item.getId() == null) {
            mapper.insertSeason(item);
        } else {
            Assert.notNull(mapper.lockSeason(item.getId()), "届次不存在");
            Assert.isTrue(mapper.outsideSeason(item) == 0, "年份范围必须包含本届已有比赛");
            mapper.updateSeason(item);
        }
        return item.getId();
    }

    // 根据球队编号增改国家队或俱乐部
    @Override
    public Long saveTeam(FootballTeam item) {
        item.setName(name(item.getName(), 100));
        Assert.hasText(item.getCountry(), "请填写国家或地区");
        Assert.isTrue("国家队".equals(item.getType()) || "俱乐部".equals(item.getType()), "请选择球队类型");
        if (item.getId() == null) mapper.insertTeam(item);
        else Assert.isTrue(mapper.updateTeam(item) == 1, "球队不存在");
        return item.getId();
    }

    // 允许同名球员，生日和照片可后补
    @Override
    public Long savePlayer(FootballPlayer item) {
        item.setName(name(item.getName(), 100));
        if (item.getId() == null) mapper.insertPlayer(item);
        else Assert.isTrue(mapper.updatePlayer(item) == 1, "球员不存在");
        return item.getId();
    }

    // 管理端能同时查看草稿与已发布比赛
    @Override
    public PageResult matches(Integer year, Long competitionId, int page, int pageSize) {
        Assert.isTrue(year == null || (year >= 1930 && year <= 9999), "年份从 1930 年开始");
        Assert.isTrue(page > 0 && pageSize > 0 && pageSize <= 100, "请检查分页参数");
        PageHelper.startPage(page, pageSize);
        // 联表只查比赛摘要，不对阵容分页
        Page<FootballMatchDTO> rows = mapper.matches(year, competitionId);
        return new PageResult(rows.getTotal(), rows.getResult());
    }

    // 在同一个读事务里查比分和名单
    @Override
    @Transactional(readOnly = true)
    public FootballMatchDTO match(Long id) {
        // 从列表传入比赛编号
        FootballMatchDTO item = mapper.match(id);
        Assert.notNull(item, "比赛不存在");
        item.setLineup(mapper.lineup(id, null));
        Set<String> codes = formations.codes();
        item.setHomeFormation(formations.resolve(id, item.getHomeTeamId(), item.getLineup(), codes));
        item.setAwayFormation(formations.resolve(id, item.getAwayTeamId(), item.getLineup(), codes));
        return item;
    }

    // 只读上一场的队员信息，不复制比分
    @Override
    @Transactional(readOnly = true)
    public List<FootballLineup> previous(Long seasonId, Long teamId, LocalDate date) {
        // 同届同队的前一场，不包含本场
        Long id = mapper.previous(seasonId, teamId, date);
        return id == null ? Collections.emptyList() : mapper.lineup(id, teamId);
    }

    // 只接受非负数，草稿允许比分留空
    private boolean validScore(Integer score, boolean published) {
        return score == null ? !published : score >= 0 && score <= 999;
    }

    // 先校验，再更新主表和全部明细。任一环节失败都回滚。
    @Override
    @Transactional
    public Long saveMatch(FootballMatchDTO item) {
        Assert.notNull(item.getSeasonId(), "请选择届次");
        Assert.notNull(item.getMatchDate(), "请选择比赛日期");
        item.setStage(name(item.getStage(), 100));
        Assert.isTrue(item.getHomeTeamId() != null && item.getAwayTeamId() != null
                && !item.getHomeTeamId().equals(item.getAwayTeamId()), "请选择两支不同的球队");
        Assert.notNull(item.getPublished(), "请选择发布状态");
        Assert.isTrue(validScore(item.getHomeScore(), item.getPublished())
                && validScore(item.getAwayScore(), item.getPublished()), "请检查比分，发布时两队比分均须填写");
        validateLineup(item);
        // 用比赛地年份核对届次
        FootballSeason season = mapper.lockSeason(item.getSeasonId());
        Assert.isTrue(season != null && item.getMatchDate().getYear() >= season.getStartYear()
                && item.getMatchDate().getYear() <= season.getEndYear(), "日期不在该届次范围内");
        if (item.getId() == null) {
            mapper.insertMatch(item);
        } else {
            Assert.isTrue(mapper.updateMatch(item) == 1, "比赛已变更，请刷新后再编辑");
            mapper.clearLineup(item.getId());
        }
        formations.save(item);
        if (!item.getLineup().isEmpty()) mapper.insertLineup(item);
        return item.getId();
    }

    // 阵容允许未收齐。同一球员不能在本场重复出现。
    private void validateLineup(FootballMatchDTO item) {
        Assert.notNull(item.getLineup(), "请提交阵容，暂无资料时可传空列表");
        // 每场只计一次的球员编号
        Set<Long> players = new HashSet<>();
        // 按队累计首发人数
        Map<Long, Integer> counts = new HashMap<>();
        for (FootballLineup row : item.getLineup()) {
            Assert.isTrue(row != null && row.getPlayerId() != null && row.getStarter() != null, "请补全阵容");
            Assert.isTrue(item.getHomeTeamId().equals(row.getTeamId())
                    || item.getAwayTeamId().equals(row.getTeamId()), "球员必须属于本场参赛队");
            Assert.isTrue(players.add(row.getPlayerId()), "球员在本场重复出现");
            if (row.getStarter()) {
                Assert.isTrue(counts.merge(row.getTeamId(), 1, Integer::sum) <= 11, "每队最多 11 名首发");
            }
            Assert.isTrue(row.getShirtNumber() == null || (row.getShirtNumber() >= 0
                    && row.getShirtNumber() <= 999), "请检查球衣号码");
            Assert.isTrue((row.getPitchX() == null && row.getPitchY() == null)
                    || (row.getPitchX() != null && row.getPitchY() != null
                    && row.getPitchX().signum() >= 0 && row.getPitchX().doubleValue() <= 100
                    && row.getPitchY().signum() >= 0 && row.getPitchY().doubleValue() <= 100), "坐标必须成对填写并在 0 到 100 之间");
        }
    }
}
