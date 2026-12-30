package com.sky.entity;

import lombok.Data;
import java.time.LocalDate;

// 管理端球员记录。
@Data
public class FootballPlayer {
    // 编号
    private Long id;
    // 中文名，可重名
    private String name;
    // 原文名
    private String originalName;
    // 出生日期
    private LocalDate birthDate;
    // 国籍
    private String nationality;
    // 默认头像的对象路径，也兼容完整链接
    private String avatar;
    // 只用于后台预览，编辑时仍保存 avatar
    private String avatarUrl;
    // 人物简介
    private String bio;
}
