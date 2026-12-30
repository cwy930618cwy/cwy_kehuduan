// vo 包放准备返回给客户端的数据。
package com.sky.vo;

// 按下面三个字段的顺序生成构造方法。
import lombok.AllArgsConstructor;
// 生成供 Spring MVC 输出 JSON 的读取方法。
import lombok.Getter;
// 表示从用户表读出的注册时间。
import java.time.LocalDateTime;

// 登录成功和刷新页面时，控制器都把相同的三个字段放进 Result.data。
@Getter
@AllArgsConstructor
public class UserLoginVO {

    // 数据库生成的用户编号。
    private final Long id;

    // 页面上显示的账号。
    private final String username;

    // 用户第一次注册的时间。
    private final LocalDateTime createTime;
}
