package com.sky.entity;

import lombok.Data;
import java.util.Arrays;

// 例如 4-2-3-1 从后场排到前场，另加一名门将。
@Data
public class FootballFormation {
    private String code;
    private String category;

    public static boolean valid(String code) {
        return code != null && code.matches("[1-5](-[1-5]){2,4}")
                && Arrays.stream(code.split("-")).mapToInt(Integer::parseInt).sum() == 10;
    }
}
