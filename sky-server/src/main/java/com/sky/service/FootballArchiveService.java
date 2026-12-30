package com.sky.service;

import com.sky.vo.FootballMatchVO;
import com.sky.vo.FootballPlayerVO;
import com.sky.result.PageResult;

// 只读档案，不开放管理端的增改操作。
public interface FootballArchiveService {
    // 按年、赛事分页，结果只含已发布的比赛
    PageResult matches(int year, String competition, int page);

    // 单次读取比赛和双方阵容
    FootballMatchVO match(Long id);

    // 查询一名球员在这场比赛中的档案
    FootballPlayerVO player(Long matchId, Long playerId);
}
