# 04 · UserService.java　这里没写方法体，为什么还能调用？

[8 篇案例目录](00_从一次登录看懂8个文件.md) · [打开手写源码](../../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/service/UserService.java) · `sky-server`

**`UserService` 告诉控制器，调用登录功能要交出什么、可以拿回什么。** 业务层按这个约定提供登录功能。

## 它在哪一步？

```text
UserController 写下 userService.login(userLoginDTO)
    │
    ├── 方法怎么写、能返回什么？看 UserService       ← 你在这里
    │
    └── 真正执行哪些语句？看 UserServiceImpl.login
```

一次登录只执行一份登录逻辑。读接口是为了看懂调用方式。

## 先把接口中两个方法并排看

```java
// 控制器能调用的两个业务方法，具体实现写在 UserServiceImpl。
public interface UserService {

    // 注册用户，成功返回 true，重名返回 false
    boolean register(UserLoginDTO userLoginDTO) throws IOException;

    // 登录用户，成功返回 User，失败返回 null
    User login(UserLoginDTO userLoginDTO) throws IOException;
}
```

先看括号里面。两个方法都接收 `UserLoginDTO`，因为注册和登录都需要输入账号和密码。再看方法名前面，返回类型就有区别了。

| 控制器要问什么 | 方法 | 能拿到什么 |
| --- | --- | --- |
| 账号保存成功了吗？ | `register(...)` | `boolean`，这里成功是 `true`，重名是 `false` |
| 通过密码比对的是哪个用户？ | `login(...)` | `User`，本项目约定登录失败时返回 `null` |

## 只有声明，为什么能调用？

第一处在 [UserController.java 第 40～41 行](../../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/controller/user/UserController.java)。

```java
// 字段类型写成接口，Spring 负责提供实现这个接口的对象。
@Autowired
private UserService userService;
```

第二处在 [UserServiceImpl.java 第 22～23 行](../../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java)。类名后面写着 `implements UserService`，表示这个类实现了上面的接口。`@Service` 让 Spring 在扫描时找到它。

```java
// 控制器调用接口中的 login，实际执行的是注入对象的 login 方法。
User user = userService.login(userLoginDTO);
```

这次右边传入装着 `xiaoming` 和 `cat8` 的 DTO。业务实现发现密码错了，返回 `null`。左边变量的类型是 `User`，允许接收这个空引用。控制器接着决定显示哪条提示。

**在 `UserService.java` 看方法声明，在 [UserServiceImpl.java](05_UserServiceImpl.java.md) 看为什么会返回这个结果。**

---

[上一篇 · UserController](03_UserController.java.md) · **[下一篇 · UserServiceImpl](05_UserServiceImpl.java.md)**
