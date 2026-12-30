# S02B · 21　写登录接口，记住 userId 并返回用户资料

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/controller/user/UserController.java) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java) · [文件说明](../sky-server/src/main/java/com/sky/controller/user/UserController.java.md)

这一课写你最关心的两件事，**登录成功后记住小明**，同时**把他的资料返回给页面**。它们对应方法最后两条语句。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\controller\user\UserController.java
```

1. 在手写版 `UserController.java` 里找到上节的 `private UserLoginVO toVO`，把光标移到它上方的中文注释前。
2. 在 `register` 和 `toVO` 之间插入下面的 login。先写方法签名与左右花括号，再依次填入三段，输入判断、查人、写会话并返回。
3. 旧版的 `setAttribute("username", ...)` 和单参数构造 VO 两行都由下面的写法替代，不再单独保留。

## 在 register 下面写完整的 login

```java
    // 浏览器提交账号密码。密码正确时记住用户编号并返回资料，失败时返回提示。
    @PostMapping("/login")
    public Result<UserLoginVO> login(@RequestBody UserLoginDTO userLoginDTO, HttpServletRequest request) {
        if (isMissing(userLoginDTO)) {
            return Result.error("账号和密码不能为空");
        }
        // 登录时按照表单里的账号查库，并比对密码。
        User user = userService.login(userLoginDTO);
        if (user == null) {
            return Result.error("账号或密码错误");
        }

        // 登录成功后创建或取得会话，更换会话编号，在服务器上记住用户 ID。
        HttpSession session = request.getSession();
        request.changeSessionId();
        session.setAttribute("userId", user.getId());
        return Result.success(toVO(user));
    }
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～2 | `@PostMapping("/login")` | 接收 POST /user/user/login。它和 register 共用同一个控制器。 |
| 3 | `Result<UserLoginVO>` | 返回一份标准结果，data 中能携带第 08 课的三项用户资料。 |
| 3 | `@RequestBody UserLoginDTO userLoginDTO` | 读取网页提交的账号密码。 |
| 3 | `HttpServletRequest request` | 框架另外传进来的当前请求对象，后面用它取得会话。 |
| 4～6 | `isMissing` | 字段为空时先返回，后面的查库和写会话不会执行。 |
| 7～8 | `User user = userService.login(...)` | 调用第 16 课。匹配时拿到数据库里的 User，编号例如 7。 |
| 9～11 | `if (user == null)` | 登录失败只返回错误提示。return 让这次方法立即结束。 |
| 13～14 | `request.getSession()` | 先取当前请求的会话，没有就创建。用局部变量 session 接住。 |
| 15 | `request.changeSessionId()` | 登录成功后更新会话编号。用户表里的主键 7 保持不变。 |
| 16 | `session.setAttribute("userId", user.getId())` | 第一个参数是会话里约定的键名，第二个参数是数字 7。下一课要用同样的键取回来。 |
| 17～18 | `return Result.success(toVO(user))` | 先调用上一课写的 toVO，再调用 Result 的有参 success 把 VO 放进 data，最后结束 login。 |

### 为什么最后要写两行？

| 只看这一行 | 它解决什么问题 |
| --- | --- |
| `session.setAttribute(...)` | 下次请求来了，后端能够找到小明的编号 |
| `return Result.success(...)` | 这次请求结束，浏览器立刻拿到资料 |

把最里面的 `toVO(user)` 换成它算出的内容来理解，下面是发给浏览器的示意结果，不写进 Java。

```json
{"code":1,"msg":null,"data":{"id":7,"username":"xiaoming","createTime":"2026-12-29T20:19:04"}}
```

用户编号出现两次各有用处。会话里的一份用于后续查人，响应里的一份供页面展示。

---

[上一课 · 先写 toVO，决定页面能看到哪些资料](20_手写练习逐行精讲_UserController.java_返回资料.md) · **[下一课 · 写 me，刷新后按会话查回小明](22_手写练习逐行精讲_UserController.java_当前用户.md)**
