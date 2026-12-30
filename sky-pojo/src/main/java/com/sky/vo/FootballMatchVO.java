package com.sky.vo;

import lombok.Data;
import java.time.LocalDate;
import java.util.List;

// 已发布比赛的客户端字段，不返回后台编辑信息。
@Data
public class FootballMatchVO {
    // 比赛编号
    private Long id;
    // 比赛当地日期
    private LocalDate matchDate;
    // 赛事筛选名
    private String competition;
    // 当届赛事名称
    private String season;
    // 阶段或轮次
    private String stage;
    // 主队编号
    private Long homeTeamId;
    // 主队名称
    private String homeName;
    // 主队图标
    private String homeLogo;
    // 主队进球
    private Integer homeScore;
    // 客队编号
    private Long awayTeamId;
    // 客队名称
    private String awayName;
    // 客队图标
    private String awayLogo;
    // 客队进球
    private Integer awayScore;
    // 球场
    private String stadium;
    // 比赛经过
    private String summary;
    // 详情页加载本场阵容
    private List<FootballPlayerVO> lineup;
    private FootballFormationVO homeFormation;
    private FootballFormationVO awayFormation;
}
