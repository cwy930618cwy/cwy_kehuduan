package com.sky.entity;

import lombok.Data;

// 管理端球队记录。
@Data
public class FootballTeam {
    // 编号
    private Long id;
    // 队名
    private String name;
    // 国家队或俱乐部
    private String type;
    // 国家或地区
    private String country;
    // 队徽地址
    private String logo;
}
