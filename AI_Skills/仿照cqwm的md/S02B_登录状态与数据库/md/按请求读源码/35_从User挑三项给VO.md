# 35　user 有四个字段，为什么响应里只有三个？

小明登录　/　[上一课 · 34](34_把用户编号写进Session.md) · [分步目录](00_分步学习目录.md) · [手写顺序](../从零开始/00_手写练习目录.md)

沿着第 73 行的括号，从里面的 `toVO(user)` 开始读。

[UserController.java](../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java) · 第 72–73 行

```java
session.setAttribute("userId", user.getId());
return Result.success(toVO(user));
```

[UserController.java](../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java) · 第 106–109 行

```java
// 登录和查询共用此方法，从查到的 User 中只取可展示的字段。
private UserLoginVO toVO(User user) {
    return new UserLoginVO(user.getId(), user.getUsername(), user.getCreateTime());
}
```

`private` 表示这是控制器内部使用的辅助方法。`UserLoginVO` 是它要返回的类型。括号里的 `User user` 接收业务层刚刚查到的对象。

[UserLoginVO.java](../../../../../sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java) · 第 11–24 行

```java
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
```

`@AllArgsConstructor` 根据字段声明顺序生成全参构造方法。把三个位置逐一连起来。

| 在括号里排第几 | 从 User 读取 | VO 里的字段 | 用途 |
| --- | --- | --- | --- |
| 1 | getId() | Long id | 页面显示用户编号 7 |
| 2 | getUsername() | String username | 页面显示账号 xiaoming |
| 3 | getCreateTime() | LocalDateTime createTime | 页面显示注册时间 |

`final` 表示这些字段在构造完成后不能被重新赋值。`@Getter` 生成读取方法，供写 JSON 时使用。

这里没有调用 `getPasswordHash()`，VO 也没有这个字段，所以本次装进 VO 的属性里没有 H1。

---

toVO 只挑出页面要看的三项，外面还有一层 Result.success 等着接它。

[下一课 · 36　Result.success(toVO(user)) 里哪行真正给 data 赋值？](36_Result怎样把VO放进data.md)
