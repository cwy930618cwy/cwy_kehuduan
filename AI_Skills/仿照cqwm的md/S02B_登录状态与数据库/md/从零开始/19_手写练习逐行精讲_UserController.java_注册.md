# S02B · 19　写注册接口，处理成功和重名

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/controller/user/UserController.java) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java) · [文件说明](../sky-server/src/main/java/com/sky/controller/user/UserController.java.md)

现在接上注册按钮。业务层的 `register` 已经会返回 true 或 false，控制器需要把它变成网页理解的统一结果。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\controller\user\UserController.java
```

1. 在 `UserController.java` 里搜 `private UserService userService;`。
2. 在字段后空一行，把下面方法写在 `isMissing` 上面的中文注释之前。保留那条注释和 isMissing。
3. 方法虽然也叫 register，调用实现时前面要写 `userService.`。

## 新增 register 方法

```java
    // 浏览器提交注册表单。返回成功、输入不完整或重名提示，注册后仍需登录。
    @PostMapping("/register")
    public Result<Void> register(@RequestBody UserLoginDTO userLoginDTO) {
        if (isMissing(userLoginDTO)) {
            return Result.error("账号和密码不能为空");
        }
        if (userLoginDTO.getUsername().trim().length() > 64) {
            return Result.error("账号最多 64 个字符");
        }
        if (!userService.register(userLoginDTO)) {
            return Result.error("账号已存在");
        }
        return Result.success();
    }
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～2 | `@PostMapping("/register")` | 和类上的路径拼成 POST /user/user/register。 |
| 3 | `Result<Void>` | 成功只发成功标记，此处不需要携带用户资料。`@RequestBody` 把提交的 JSON 转成 DTO。 |
| 4～6 | `isMissing` | 先使用上节写好的公共判断。输入为空就马上返回提示。 |
| 7～9 | `trim().length() > 64` | 去掉账号两端空格后判断长度，对应第 03 课 username 列的上限。 |
| 10～12 | `!userService.register(...)` | 先调用第 15 课的代码。重名时业务层返回 false，前面加感叹号就进入提示分支。 |
| 13～14 | `Result.success()` | 注册成功，调用无参版本，data 仍为 null。右花括号结束 register。 |

### 这一步为什么没有写 session？

小明注册成功只说明 MySQL 已经保存了账号。账号密码的核对和会话的写入都交给登录接口。这样你能分开看到“有这个账号”和“浏览器已经登录”之间的区别。

---

[上一课 · 搭好控制器，保留账号密码的空值判断](18_手写练习逐行精讲_UserController.java_类和公共判断.md) · **[下一课 · 先写 toVO，决定页面能看到哪些资料](20_手写练习逐行精讲_UserController.java_返回资料.md)**
