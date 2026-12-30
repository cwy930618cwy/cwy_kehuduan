package com.sky.entity;

import lombok.Data;

// 管理端届次记录。
@Data
public class FootballSeason {
    // 编号
    private Long id;
    // 所属赛事
    private Long competitionId;
    // 届次全称
    private String name;
    // 开始年份
    private Integer startYear;
    // 结束年份
    private Integer endYear;
}
