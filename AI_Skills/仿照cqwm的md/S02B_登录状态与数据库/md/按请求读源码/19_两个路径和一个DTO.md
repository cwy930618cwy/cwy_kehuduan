# 19　浏览器发来的 JSON 怎样变成 Java 的 UserLoginDTO？

小明注册　/　[上一课 · 18](18_把输入框拼成请求.md) · [分步目录](00_分步学习目录.md) · [手写顺序](../从零开始/00_手写练习目录.md)

切到 [UserController.java](../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java)，先看类上面的路径，再看 register 方法上面的路径。

[UserController.java](../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java) · 第 33–36 行

```java
// 完整地址由类路径和方法路径拼成。
@RestController
@RequestMapping("/user/user")
public class UserController {
```

[UserController.java](../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java) · 第 42–44 行

```java
// 浏览器提交注册表单。返回成功、输入不完整或重名提示，注册后仍需登录。
@PostMapping("/register")
public Result<Void> register(@RequestBody UserLoginDTO userLoginDTO) {
```

```text
类上的 /user/user  +  方法上的 /register  →  POST /user/user/register
```

- `@RestController` 把类作为 Web 请求入口，方法返回值会写到响应体。
- `@PostMapping` 限定这次匹配 POST 方法。
- `@RequestBody` 让 Spring MVC 从请求体读取内容。这里的 JSON 转换器把请求正文转换成声明的 Java 类型。
- `UserLoginDTO` 是类型名，紧跟的 `userLoginDTO` 是这次调用中使用的变量名。

[UserLoginDTO.java](../../../../../sky-pojo/src/main/java/com/sky/dto/UserLoginDTO.java) · 第 9–19 行

```java
// 注册和登录都只提交账号、密码，两个接口共用这个类。
@Getter
@Setter
public class UserLoginDTO {

    // 用户输入的账号，对应 JSON 中的 username。
    private String username;

    // 本次请求输入的密码，只用于注册或比对。
    private String password;
}
```

`username` 对上 JSON 的同名键。Lombok 的 `@Setter` 让类有写入方法，`@Getter` 让业务层能调用 `getUsername()`。密码走相同过程。

```text
JSON 中的 "username":"xiaoming"
             ↓
变量 userLoginDTO 指向的对象
             ↓ 调用 getUsername()
Java 得到字符串 "xiaoming"
```

---

旧版 DTO 已经有这两个字段。数据库新增了 id 和注册时间，前端仍然只交账号和密码。

[下一课 · 20　账号为空时，为什么不会执行数据库插入？](20_注册入口怎样提前返回.md)
