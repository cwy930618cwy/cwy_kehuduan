# S02B · 22　写 me，刷新后按会话查回小明

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/controller/user/UserController.java) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java) · [文件说明](../sky-server/src/main/java/com/sky/controller/user/UserController.java.md)

现在写一个新的查询方法。浏览器刷新页面时不再提交账号密码，后端直接读出上一课存下的 `userId`。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\controller\user\UserController.java
```

1. 在同一个控制器里找到 login 的最后一句 `return Result.success(toVO(user));`。
2. 把光标放在它下面的右花括号之后，空一行，插入到 `toVO` 的中文注释前。
3. 这一段分三次写。前 7 行负责取编号，第 8～10 行处理取不到编号，第 11 行开始按编号找人。

## 在 login 下面新增 me 方法

```java
    // 刷新时浏览器只需带上会话 Cookie。没有有效会话就返回提示，有会话就查最新资料。
    @GetMapping("/me")
    public Result<UserLoginVO> me(HttpServletRequest request) {
        // false 表示只取已有会话，未登录时不创建新会话。
        HttpSession session = request.getSession(false);
        // 只用后端在登录时写入的编号，不接收前端指定的用户 ID。
        Long userId = session == null ? null : (Long) session.getAttribute("userId");
        if (userId == null) {
            return Result.error("请先登录");
        }
        // 按主键查库。如果账号已经不存在，这次登录也随之失效。
        User user = userService.getById(userId);
        if (user == null) {
            session.invalidate();
            return Result.error("请先登录");
        }
        return Result.success(toVO(user));
    }
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～3 | `@GetMapping("/me")` | 完整路径是 GET /user/user/me。参数只需要当前请求，没有 DTO，也没有前端传入的用户编号。 |
| 4～6 | `request.getSession(false)` | 括号里的 false 表示只找已有会话。没有就得到 null，无需创建空会话。 |
| 7 | `Long userId` | 准备一个能够保存用户编号或者 null 的变量。 |
| 7 | `session == null ? null : ...` | 问号前是条件。如果会话为空就取问号后的 null，否则才计算冒号后的取值表达式。 |
| 7 | `(Long) session.getAttribute("userId")` | 键名与上一课一致。getAttribute 返回 Object，按写入时的类型转回 Long。 |
| 8～10 | `if (userId == null)` | 没取到编号就返回“请先登录”，不会继续查库。 |
| 11～12 | `userService.getById(userId)` | 用编号调用第 17 课的业务方法，再由第 12 课的 SQL 查资料。 |
| 13～16 | `if (user == null)` | 会话里有编号但数据库查不到此人，先让会话失效，再提示登录。 |
| 17～18 | `Result.success(toVO(user))` | 查到时沿用同一个 VO。把三项资料放进 data，随后结束方法。 |

### 第 7 行太长，拆成两种情况读

| 进入时的情况 | 赋给 userId 的值 | 接下来执行什么 |
| --- | --- | --- |
| 没有会话 | null | 返回请先登录 |
| 有会话，但没存 userId | null | 返回请先登录 |
| 有会话，登录时存了 7 | 7 | 按 id 为 7 查用户资料 |

为什么写在会话里的是 `"userId"`，而 XML 用的是 `#{id}`？前者只负责从会话取值，取出的数字再作为参数传给 Mapper，后者是 Mapper 为这个参数取的名字。

---

[上一课 · 写登录接口，记住 userId 并返回用户资料](21_手写练习逐行精讲_UserController.java_登录.md) · **[下一课 · 写 logout，只结束这次登录](23_手写练习逐行精讲_UserController.java_退出.md)**
