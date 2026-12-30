package com.sky.vo;

import lombok.Data;
import java.time.LocalDate;

// 球员当场身份和公开档案，不返回后台编辑信息。
@Data
public class FootballPlayerVO {
    // 球员编号
    private Long playerId;
    // 姓名
    private String name;
    // 默认头像
    private String avatar;
    // 当场球队编号
    private Long teamId;
    // 是否首发
    private Boolean starter;
    // 当场号码
    private Integer shirtNumber;
    // 当场位置
    private String positionName;
    // 原文名
    private String originalName;
    // 国籍
    private String nationality;
    // 出生日期
    private LocalDate birthDate;
    // 简介
    private String bio;
    // 参赛队名
    private String teamName;
    // 比赛日期
    private LocalDate matchDate;
    // 届次名称
    private String season;
}
