# S02B · 20　先写 toVO，决定页面能看到哪些资料

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/controller/user/UserController.java) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java) · [文件说明](../sky-server/src/main/java/com/sky/controller/user/UserController.java.md)

下一步写登录时要返回资料。先写一个小方法，专门负责把数据库里的 User 变成第 08 课的 UserLoginVO。登录和刷新都会使用它。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\controller\user\UserController.java
```

1. 在同一个控制器里，找到 register 方法最后的 `return Result.success();`。
2. 把光标放到它下面的右花括号之后，按两次 Enter。下面仍保留 `isMissing` 及它的注释。
3. 写下面 4 行。这个方法没有 `@PostMapping`，它只在控制器内部调用。

## 在 register 与 isMissing 之间新增 toVO

```java
    // 登录和查询共用此方法，从查到的 User 中只取可展示的字段。
    private UserLoginVO toVO(User user) {
        return new UserLoginVO(user.getId(), user.getUsername(), user.getCreateTime());
    }
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1 | `方法注释` | 说明谁需要它。第 21 课的 login 和第 22 课的 me 会共用这里。 |
| 2 | `private UserLoginVO` | private 限制在类内部使用，返回类型表示需要交出去的是用户展示对象。 |
| 2 | `toVO(User user)` | 方法名是 toVO。参数类型 User，参数名 user，代表已经查出的记录。 |
| 3 | `new UserLoginVO(...)` | 第 08 课的全参构造方法需要三个参数，按字段声明顺序传入。 |
| 3 | `user.getId()` | 第一个位置给用户编号，例如 7。 |
| 3 | `user.getUsername()` | 第二个位置给账号，例如 xiaoming。 |
| 3～4 | `user.getCreateTime()` | 第三个位置给注册时间。return 交回新对象，最后一行关掉方法。 |

### 你亲手决定了哪三项能出去

```text
User.id            → UserLoginVO.id
User.username      → UserLoginVO.username
User.passwordHash  → 不放进 VO
User.createTime    → UserLoginVO.createTime
```

如果你之前写过 `new UserLoginVO(user.getUsername())`，现在它已经变成上面这份三参数写法。下一课只需调用 `toVO(user)`。

---

[上一课 · 写注册接口，处理成功和重名](19_手写练习逐行精讲_UserController.java_注册.md) · **[下一课 · 写登录接口，记住 userId 并返回用户资料](21_手写练习逐行精讲_UserController.java_登录.md)**
