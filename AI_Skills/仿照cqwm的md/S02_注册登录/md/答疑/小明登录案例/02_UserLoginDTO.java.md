# 02 · UserLoginDTO.java　小明输错的 cat8 放在哪里？

[8 篇案例目录](00_从一次登录看懂8个文件.md) · [打开手写源码](../../../../../学习仿照cqwm项目/sky-pojo/src/main/java/com/sky/dto/UserLoginDTO.java) · `sky-pojo`

**这次输错的 `cat8`，就在 `UserLoginDTO` 的 `password` 字段里。** 小明注册时用的是 `cat7`，这次登录最后一个字符按错了。DTO 只记录他这次填了什么。

## 它在哪一步？

```text
小明在登录页面输入账号和密码
    ↓ 客户端发出 JSON
Spring MVC 请 Jackson 把 JSON 填进对象
    ↓
UserLoginDTO                      ← 你在这里
    ├── username = "xiaoming"
    └── password = "cat8"
    ↓
控制器把这一份 DTO 传给业务层
```

## 哪一行接住了这两个值？

打开 [UserController.java 第 57 行](../../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/controller/user/UserController.java)，看 `login` 方法括号里的 `@RequestBody UserLoginDTO userLoginDTO`。左边的 `UserLoginDTO` 指定类型，右边的 `userLoginDTO` 是这个参数的名字。

小明提交的 JSON 如下。

```json
{"username":"xiaoming","password":"cat8"}
```

再看你写的 `UserLoginDTO.java` 第 10～19 行。

```java
// Lombok 生成读取和写入两个字段的方法。
@Getter
@Setter
public class UserLoginDTO {

    // 用户输入的账号，对应 JSON 中的 username。
    private String username;

    // 本次请求输入的密码，只用于注册或比对。
    private String password;
}
```

| JSON 传来的值 | 填进对象的动作 | 业务层怎样读出来 |
| --- | --- | --- |
| `"xiaoming"` | `setUsername("xiaoming")` | `userLoginDTO.getUsername()` |
| `"cat8"` | `setPassword("cat8")` | `userLoginDTO.getPassword()` |

Lombok 提供读写方法，Jackson 处理这份 JSON。你可以把填值过程理解成上表中间一栏的两次调用。

## 下一步它被交给了谁？

```java
// 控制器传入这份 DTO。等业务层完成查询和密码比对后，才给左边的 user 赋值。
User user = userService.login(userLoginDTO);
```

这次 `userLoginDTO` 有值，里面装着小明填写的内容。左边的 `user` 最后却是 `null`，因为密码没有通过比对。**收到输入和登录成功是两件事。**

如果小明再输一次 `cat7`，下一次请求会有一份新的 DTO。两次输入都不会直接覆盖账号文件。

---

[上一篇 · SkyApplication](01_SkyApplication.java.md) · **[下一篇 · UserController](03_UserController.java.md)**
