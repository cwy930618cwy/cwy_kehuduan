// entity 包里的 User 对应数据库的一行用户记录。
package com.sky.entity;

// 为业务层生成读取字段的方法。
import lombok.Getter;
// 为注册和 MyBatis 查询结果提供写入字段的方法。
import lombok.Setter;
// 接收数据库中的注册时间。
import java.time.LocalDateTime;

// 注册时由业务层创建，查询时由 MyBatis 创建并填入各列的值。
@Getter
@Setter
public class User {

    // 数据库自动分配的主键，也是当前会话记住的用户编号。
    private Long id;

    // 用户输入的账号，去掉首尾空格后保存。
    private String username;

    // 只在注册保存和登录比对时使用，不放进登录响应。
    private String passwordHash;

    // MySQL 插入记录时填写的时间。
    private LocalDateTime createTime;
}
