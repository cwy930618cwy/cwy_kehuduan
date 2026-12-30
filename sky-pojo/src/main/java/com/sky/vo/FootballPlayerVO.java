package com.sky.vo;

import lombok.Data;
import lombok.EqualsAndHashCode;
import com.sky.entity.FootballLineup;
import java.time.LocalDate;

// 球员当场身份和公开档案，不返回后台编辑信息。
@Data
@EqualsAndHashCode(callSuper = true)
public class FootballPlayerVO extends FootballLineup {
    // 姓名
    private String name;
    // 默认头像
    private String avatar;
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
