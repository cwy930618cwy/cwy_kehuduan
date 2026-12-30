# 29　没登录，还不知道编号 7，怎么查到小明？

小明登录　/　[上一课 · 28](28_登录发起第二次请求.md) · [分步目录](00_分步学习目录.md) · [手写顺序](../从零开始/00_手写练习目录.md)

按顺序看 Java 调用、Mapper 形参和 XML 里的 WHERE 条件。查询的起点是输入框里的账号。

[UserServiceImpl.java](../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) · 第 57–61 行

```java
// 控制器传入登录信息。匹配返回已保存的用户，否则返回 null。
@Override
public User login(UserLoginDTO userLoginDTO) {
    // 按注册时相同的规则处理账号，再查找对应的记录。
    User user = userMapper.getByUsername(userLoginDTO.getUsername().trim());
```

`userLoginDTO.getUsername()` 取本次输入。`trim()` 让账号与注册时的处理一致。传给 Mapper 的参数就是字符串 `xiaoming`。

[UserMapper.java](../../../../../sky-server/src/main/java/com/sky/mapper/UserMapper.java) · 第 18–19 行

```java
// 登录时根据账号读取含密码摘要的记录，没有找到就返回 null。
User getByUsername(@Param("username") String username);
```

`@Param("username")` 把值命名为 username，供 SQL 使用。返回类型 User 表示按一个账号取一条记录。

[UserMapper.xml](../../../../../sky-server/src/main/resources/mapper/UserMapper.xml) · 第 12–16 行

```xml
<!-- 登录时根据账号查出记录，密码摘要仅供业务层比对。 -->
<select id="getByUsername" resultType="com.sky.entity.User">
    SELECT id, username, password_hash, create_time
    FROM `user` WHERE username = #{username}
</select>
```

1. `SELECT` 后列出需要的四列。第三列 `password_hash` 留给业务层比对密码。
2. `FROM` 指明数据来自 user 表。
3. `WHERE` 筛选账号等于绑定值的那一行。左边 `username` 是列，右边 `#{username}` 才是 Java 传过来的参数。

```text
查询条件  username 等于 xiaoming
查到一行  7 / xiaoming / H1 / 2026-12-29 20:19:04
查不到    Java 拿到 null
```

---

这条查询只根据账号定位记录。查到账号仅说明它存在，下一步还要核对密码。

[下一课 · 30　SQL 返回的是一行数据，为什么 Java 能调用 user.getId()？](30_一行数据怎样变成User.md)
