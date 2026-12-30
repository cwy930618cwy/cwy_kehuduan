package com.sky.entity;

import lombok.Data;

// 管理端赛事记录。
@Data
public class FootballCompetition {
    // 编号
    private Long id;
    // 通用赛事名称
    private String name;
    // 杯赛或联赛
    private String type;
}
