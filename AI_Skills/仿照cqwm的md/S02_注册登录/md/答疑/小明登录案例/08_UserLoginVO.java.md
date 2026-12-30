# 08 · UserLoginVO.java　密码输错时，它去哪儿了？

[8 篇案例目录](00_从一次登录看懂8个文件.md) · [打开手写源码](../../../../../学习仿照cqwm项目/sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java) · `sky-pojo`

**小明这次输错密码，程序根本不会创建 `UserLoginVO`。** 只有成功登录以后，控制器才需要组织给客户端展示的账号信息。

## 它在哪一步？

```text
UserController 拿到业务层的返回值
    ├── 得到 null，输错密码
    │       ↓
    │   返回错误提示，data = null
    │
    └── 得到 User，密码匹配
            ↓
        取出 user.getUsername()
            ↓
        创建 UserLoginVO                ← 只在成功时走到这里
            ↓
        Result.success(userLoginVO)
```

## 先看这次输错密码为什么没走到 VO

在 [UserController.java 第 63～66 行](../../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/controller/user/UserController.java)，`cat8` 没有通过业务层的密码比对。

```java
// 业务层返回 null，控制器立即返回错误结果。
User user = userService.login(userLoginDTO);
if (user == null) {
    return Result.error("账号或密码错误");
}
```

第 65 行已经 `return`，所以方法到这里就结束了。客户端能看到错误原因，`data` 为空。

```json
{"code":0,"msg":"账号或密码错误","data":null}
```

## 换回正确密码 cat7，会多走哪两行？

成功时控制器拿到 `User`，先把账号记到会话，再走到第 74～75 行。

```java
// 从 User 里只选账号，构造一份给客户端展示的数据。
UserLoginVO userLoginVO = new UserLoginVO(user.getUsername());
// 把这个 VO 放到成功结果的 data 中。
return Result.success(userLoginVO);
```

把第一行拆成两个动作。先读 `user.getUsername()`，得到 `"xiaoming"`。接着执行 `new UserLoginVO("xiaoming")`。你在这个类里只写了一个字段，所以构造方法也只接收一个账号。

## 最后谁把它放进 data？

看 [Result.java 第 34 行](../../../../../学习仿照cqwm项目/sky-common/src/main/java/com/sky/result/Result.java) 的 `result.data = object;`。这一次，参数 `object` 指向的就是刚创建的 VO。

```json
{"code":1,"msg":null,"data":{"username":"xiaoming"}}
```

外层的 `code`、`msg`、`data` 由 [Result](../04_sky-common是干嘛的_登录时在哪一步用到.md) 提供。里面的 `username` 来自 VO。**控制器只取了账号，所以本次输入的密码和文件里的摘要都不会跟着返回。**

---

[上一篇 · User](07_User.java.md) · **[继续看 · Result 如何包装回复](../04_sky-common是干嘛的_登录时在哪一步用到.md)**
