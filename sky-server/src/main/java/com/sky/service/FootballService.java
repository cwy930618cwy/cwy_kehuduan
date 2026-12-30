package com.sky.service;

import com.sky.dto.FootballMatchDTO;
import com.sky.entity.*;
import java.time.LocalDate;
import java.util.List;
import com.sky.result.PageResult;
import com.sky.vo.FootballCatalogVO;

// 管理端足球档案和比赛录入。
public interface FootballService {
    // 读取四类基础资料
    FootballCatalogVO catalog();
    // 新增或修改赛事，返回编号
    Long saveCompetition(FootballCompetition item);
    // 新增或修改届次，返回编号
    Long saveSeason(FootballSeason item);
    // 新增或修改球队，返回编号
    Long saveTeam(FootballTeam item);
    // 新增或修改球员，返回编号
    Long savePlayer(FootballPlayer item);
    // 按自然年和赛事分页
    PageResult matches(Integer year, Long competitionId, int page, int pageSize);
    // 读取比赛与阵容
    FootballMatchDTO match(Long id);
    // 提供上场阵容副本
    List<FootballLineup> previous(Long seasonId, Long teamId, LocalDate date);
    // 一次保存比分和双方名单
    Long saveMatch(FootballMatchDTO match);
}
