# 03 · UserController.java　谁决定回复“账号或密码错误”？

[8 篇案例目录](00_从一次登录看懂8个文件.md) · [打开手写源码](../../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/controller/user/UserController.java) · `sky-server`

**小明输错密码后，决定回复“账号或密码错误”的是 `UserController`。** 它先把登录信息交给业务层，等业务层返回后再选一句合适的回复。

## 它在哪一步？

```text
小明提交 xiaoming 和 cat8
    ↓
UserController.login              ← 第一次看这里，接收请求
    ↓ 调用 userService.login(...)
UserServiceImpl 核对密码，返回 null
    ↓
UserController.login              ← 回到同一次调用，决定回复
    ↓
Result.error("账号或密码错误")
```

图里两次看到控制器，是为了把“发出调用”和“拿到结果”分开看。小明只点了一次登录。

## 为什么请求来到这个方法？

第 36 行 `@RequestMapping("/user/user")` 加上第 56 行 `@PostMapping("/login")`，对应 `POST /user/user/login`。第 57 行的 `@RequestBody` 让框架把请求体交给 [UserLoginDTO](02_UserLoginDTO.java.md)。

小明的账号和密码都有内容，所以第 58 行 `isMissing(...)` 返回 `false`。这一步只检查有没有填，`cat8` 填错了也能走到下面。

## 先去业务层，再回来读下一行

```java
// ① 先执行等号右边的登录方法，等它给出结果。
User user = userService.login(userLoginDTO);
// ② 这次 user 是 null，进入下面的分支。
if (user == null) {
    return Result.error("账号或密码错误");
}
```

右边调用了 [UserService](04_UserService.java.md) 接口的 `login`，具体比对在 [UserServiceImpl.java 第 55 行](../../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java)。那里发现密码错误，返回 `null`。于是第 65 行把这句话传给 [Result.error](../04_sky-common是干嘛的_登录时在哪一步用到.md)。

```json
{"code":0,"msg":"账号或密码错误","data":null}
```

## 失败以后，哪些行不会执行？

第 65 行出现了 `return`，本次方法执行到这里就结束。第 69～75 行的会话和 VO 代码都不会执行。

如果小明改回正确密码，业务层会返回 `User`。控制器便能取出账号，放入会话，再创建 [UserLoginVO](08_UserLoginVO.java.md) 作为成功响应中的数据。

**找提示文字就看控制器，找密码为什么不匹配就看 [业务实现类](05_UserServiceImpl.java.md)。**

---

[上一篇 · UserLoginDTO](02_UserLoginDTO.java.md) · **[下一篇 · UserService](04_UserService.java.md)**
