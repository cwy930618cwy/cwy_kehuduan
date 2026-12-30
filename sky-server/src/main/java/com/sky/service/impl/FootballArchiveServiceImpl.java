package com.sky.service.impl;

import com.sky.vo.FootballMatchVO;
import com.sky.vo.FootballPlayerVO;
import com.sky.result.PageResult;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.mapper.FootballArchiveMapper;
import com.sky.service.FootballArchiveService;
import com.sky.service.FootballAssets;
import com.sky.service.FootballFormationService;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// 比赛和名单在同一读事务中加载。
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FootballArchiveServiceImpl implements FootballArchiveService {
    // 注入只读查询
    private final FootballArchiveMapper mapper;
    private final FootballAssets assets;
    private final FootballFormationService formations;

    // 每页返回二十场
    @Override
    public PageResult matches(int year, String competition, int page) {
        PageHelper.startPage(page, 20);
        // 保留总场数用于分页
        Page<FootballMatchVO> rows = mapper.matches(year, competition);
        return new PageResult(rows.getTotal(), rows.getResult());
    }

    // 只为有效比赛组装名单
    @Override
    public FootballMatchVO match(Long id) {
        // 赛况和比分
        FootballMatchVO match = mapper.match(id);
        if (match != null) {
            match.setLineup(mapper.lineup(id));
            match.getLineup().forEach(this::resolveAvatar);
            Set<String> codes = formations.codes();
            match.setHomeFormation(formations.resolve(id, match.getHomeTeamId(), match.getLineup(), codes));
            match.setAwayFormation(formations.resolve(id, match.getAwayTeamId(), match.getLineup(), codes));
        }
        return match;
    }

    // 球员必须属于该场已发布比赛
    @Override
    public FootballPlayerVO player(Long matchId, Long playerId) {
        FootballPlayerVO player = mapper.player(matchId, playerId);
        if (player != null) resolveAvatar(player);
        return player;
    }

    private void resolveAvatar(FootballPlayerVO player) {
        player.setAvatar(assets.url(player.getAvatar()));
    }
}
