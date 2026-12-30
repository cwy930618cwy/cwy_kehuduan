// 接收网页参数。
package com.sky.dto;

// 生成访问器，供 Spring 和业务层读写。
import lombok.Data;
// 沿用参考项目的序列化接口。
import java.io.Serializable;

// 编辑只接收目标编号和新账号，保留密码和注册时间。
@Data
public class UserDTO implements Serializable {

    // 详情接口返回的用户编号。
    private Long id;

    // 编辑框里填写的新账号。
    private String username;
}
