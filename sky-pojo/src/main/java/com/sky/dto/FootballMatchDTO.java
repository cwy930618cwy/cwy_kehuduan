package com.sky.dto;

import lombok.Data;
import java.time.LocalDate;
import com.sky.entity.FootballLineup;
import com.sky.vo.FootballFormationVO;
import java.util.List;

// 管理端比赛表单，整场提交。
@Data
public class FootballMatchDTO {
    // 编号，新增时为空
    private Long id;
    // 所属届次
    private Long seasonId;
    // 比赛地日期
    private LocalDate matchDate;
    // 阶段或轮次
    private String stage;
    // 主队
    private Long homeTeamId;
    // 客队
    private Long awayTeamId;
    // 主队进球数
    private Integer homeScore;
    // 客队进球数
    private Integer awayScore;
    // 球场
    private String stadium;
    // 比赛经过
    private String summary;
    // 资料来源，每行一个链接
    private String source;
    // 是否发布
    private Boolean published;
    // 编辑时提交上次读取的版本
    private Integer version;
    // 本场双方阵容，列表页不加载
    private List<FootballLineup> lineup;
    private FootballFormationVO homeFormation;
    private FootballFormationVO awayFormation;
}
