package com.sky.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FootballFormationVO {
    // 后台只提交 selectedCode，空值代表按名单自动排阵。
    private String selectedCode;
    // 以下由后端计算，不回写成史料。
    private String code;
    private String source;
    // 从本方门将到前锋，保存当场球员 ID，空位为 null。
    private List<List<Long>> rows;
}
