# 30　SQL 返回的是一行数据，为什么 Java 能调用 user.getId()？

小明登录　/　[上一课 · 29](29_按username找到小明.md) · [分步目录](00_分步学习目录.md) · [手写顺序](../从零开始/00_手写练习目录.md)

打开 [UserMapper.xml](../../../../../sky-server/src/main/resources/mapper/UserMapper.xml) 看 `resultType`。它给 MyBatis 指定每一行结果要装进哪个 Java 类型。

[UserMapper.xml](../../../../../sky-server/src/main/resources/mapper/UserMapper.xml) · 第 13–16 行

```xml
<select id="getByUsername" resultType="com.sky.entity.User">
    SELECT id, username, password_hash, create_time
    FROM `user` WHERE username = #{username}
</select>
```

`com.sky.entity.User` 是包名加类名。再看配置中的自动映射。

[application.yml](../../../../../sky-server/src/main/resources/application.yml) · 第 26–28 行

```yaml
configuration:
  # 把表里的 password_hash 和 create_time 映射到 Java 的驼峰字段。
  map-underscore-to-camel-case: true
```

| MySQL 列 | 映射到 User 的属性 | 以后调用 | 拿到的示例值 |
| --- | --- | --- | --- |
| id | id | getId() | 7 |
| username | username | getUsername() | xiaoming |
| password_hash | passwordHash | getPasswordHash() | H1 |
| create_time | createTime | getCreateTime() | 对应的 LocalDateTime |

`@Setter` 为 [User.java](../../../../../sky-pojo/src/main/java/com/sky/entity/User.java) 提供写入方法，`@Getter` 提供读取方法。MyBatis 完成这一行到对象的映射后，前一课等号右侧的调用才返回。

### 两个叫 user 的变量

注册时的 `user` 属于 register 方法，方法结束后不靠它记住账号。登录时的 `user` 属于另一次请求的 login 方法，由数据库查询重新得到。Java 变量名相同，并不意味着是内存中的同一对象。

---

现在 User 有了真正的 7。控制器稍后才会决定用不用这个编号。

[下一课 · 31　user 为 null、双竖线和感叹号该按什么顺序读？](31_逐项读懂密码比对.md)
