# 23　一份 DTO 已经装了账号密码，为什么又 new 一个 User？

小明注册　/　[上一课 · 22](22_账号去空格与密码编码.md) · [分步目录](00_分步学习目录.md) · [手写顺序](../从零开始/00_手写练习目录.md)

打开 [UserServiceImpl.java](../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) 第 45 行。这次是 Java 主动创建对象，并用两个 setter 逐项写值。

[UserServiceImpl.java](../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) · 第 44–47 行

```java
// 把账号和摘要组成一条记录。
User user = new User();
user.setUsername(username);
user.setPasswordHash(passwordHash);
```

`User user` 左边的大写 User 表示类型，小写 user 是变量。`new User()` 创建一个空的用户对象。这里没有执行 SQL。

[User.java](../../../../../sky-pojo/src/main/java/com/sky/entity/User.java) · 第 12–27 行

```java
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
```

| 时间点 | id | username | passwordHash | createTime |
| --- | --- | --- | --- | --- |
| 刚 new 完 | null | null | null | null |
| setUsername 之后 | null | xiaoming | null | null |
| setPasswordHash 之后 | null | xiaoming | H1 | null |

`Long` 是引用类型，未赋值时可以为 null。`LocalDateTime` 表示日期和时间，等数据库以后查询时再读回来。

### 和手写版有什么区别

上次 `new User(username, passwordHash)` 用全参构造方法一次填两个字段。这里用 `@Getter` 和 `@Setter` 配合可写字段，类里没显式声明构造方法，Java 提供无参构造。注册时先填两项，查询时 MyBatis 再按列赋值。

---

DTO 带来的是 password，User 准备保存的是 passwordHash。字段名字不同，这一步由业务代码亲自转换。

[下一课 · 24　userMapper.insert(user) 如何把两个值送进 SQL？](24_从insert方法到占位符.md)
