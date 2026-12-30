// 接收网页参数。
package com.sky.dto;

// 生成访问器，供 Spring 和业务层读写。
import lombok.Data;
// 沿用参考项目的序列化接口。
import java.io.Serializable;

// Spring MVC 把地址问号后的同名参数放进这个对象。
@Data
public class UserPageQueryDTO implements Serializable {

    // 搜索框里的账号片段，留空时查全部账号。
    private String username;

    // PageHelper 的页码从 1 开始。
    private int page = 1;

    // 每页默认显示 10 个用户。
    private int pageSize = 10;
}
