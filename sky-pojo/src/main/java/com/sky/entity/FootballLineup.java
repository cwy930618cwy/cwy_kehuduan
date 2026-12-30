package com.sky.entity;

import lombok.Data;
import java.math.BigDecimal;

// 管理端阵容明细记录。
@Data
public class FootballLineup {
    // 参赛球队
    private Long teamId;
    // 球员档案编号
    private Long playerId;
    // 是否首发
    private Boolean starter;
    // 当场号码
    private Integer shirtNumber;
    // 当场位置
    private String positionName;
    // 横向位置百分比
    private BigDecimal pitchX;
    // 纵向位置百分比
    private BigDecimal pitchY;
}
