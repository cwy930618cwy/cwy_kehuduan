# 01 · SkyApplication.java　登录之前，谁把后端准备好？

[8 篇案例目录](00_从一次登录看懂8个文件.md) · [打开手写源码](../../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/SkyApplication.java) · `sky-server`

**小明点“登录”之前，`SkyApplication` 已经完成了启动工作。** 它让后端能接收请求。密码输对还是输错，都不会让程序重新执行一次 `main`。

## 它在哪一步？

```text
后端启动
    ↓
SkyApplication.main                     ← 你在这里
    ↓ SpringApplication.run(...)
Spring 准备好 Controller、Service、Mapper
    ↓
等客户端发来请求
    ↓
小明提交 xiaoming 和 cat8，进入登录流程
```

## 先看启动类的两处代码

第 21 行的 `@SpringBootApplication` 启用了组件扫描。启动类位于 `com.sky`，本项目里的控制器、业务实现和 Mapper 都在它的下级包里。

再看第 38～43 行。前面那些注解可以先略过，读下面的 `run` 就够了。

```java
// Java 从这里启动后端，args 是启动时传入的参数。
public static void main(String[] args) {
    // 以当前类作为主要配置来源，把启动参数交给 Spring Boot。
    SpringApplication.run(SkyApplication.class, args);
    // 上一行正常返回后，输出启动提示。
    log.info("server started");
}
```

`args` 是启动参数。小明后来填写的密码放在每次请求的 DTO 里，和 `args` 没有关系。端口 `8080` 来自 [application.yml](../../../../../学习仿照cqwm项目/sky-server/src/main/resources/application.yml)。

## 启动后，谁准备好了登录需要的对象？

| Spring 找到了谁 | 靠什么识别 | 准备做什么 |
| --- | --- | --- |
| [UserController.java](../../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/controller/user/UserController.java) | `@RestController` | 接收登录请求 |
| [UserServiceImpl.java](../../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) | `@Service` | 调用 Mapper 查账号，核对密码 |
| [UserMapper.java](../../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/mapper/UserMapper.java) | `@Repository` | 读写账号文件 |

在控制器第 40～41 行，你已经写了下面的字段。

```java
// Spring 把实现 UserService 的业务对象放进这里，供控制器调用。
@Autowired
private UserService userService;
```

本项目里实现这个接口的是 `UserServiceImpl`。所以小明提交请求时，控制器可以直接调用 `userService.login(...)`。之后另一个人来登录，后端继续接收新的请求，每次请求各有自己的 [UserLoginDTO](02_UserLoginDTO.java.md)。

**记住时间顺序。** 启动时准备处理请求的组件。用户点击登录后，才有这一份账号密码。

---

[案例目录](00_从一次登录看懂8个文件.md) · **[下一篇 · UserLoginDTO](02_UserLoginDTO.java.md)**
