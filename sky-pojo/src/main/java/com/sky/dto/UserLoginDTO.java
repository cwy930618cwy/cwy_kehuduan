// dto 包放接收请求参数的类。
package com.sky.dto;

// 生成读取字段的方法，供控制器和业务层取值。
import lombok.Getter;
// 生成写入字段的方法，供 Spring MVC 把 JSON 内容填进来。
import lombok.Setter;

// 注册和登录都只提交账号、密码，两个接口共用这个类。
@Getter
@Setter
public class UserLoginDTO {

    // 用户输入的账号，对应 JSON 中的 username。
    private String username;

    // 本次请求输入的密码，只用于注册或比对。
    private String password;
}
