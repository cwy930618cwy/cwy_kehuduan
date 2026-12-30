# 05 · UserServiceImpl.java　哪一行发现密码输错了？

[8 篇案例目录](00_从一次登录看懂8个文件.md) · [打开手写源码](../../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) · `sky-server`

**密码输错这件事，是在 `UserServiceImpl.login` 第 55 行发现的。** 这行同时用到了这次输入的密码和以前保存的摘要。

## 它在哪一步？

```text
控制器传来的 DTO                 Mapper 查到的 User
    │ password = cat8                 │ passwordHash = H1
    └──────────────┬──────────────────┘
                   ↓
      passwordEncoder.matches(...)     ← 你在这里
                   ↓
             false，密码不匹配
                   ↓
      login 返回 null，回到控制器
```

小明注册时用的密码是 `cat7`。这次讲解用 `H1` 代表当时保存的整段密码摘要，方便你对照两个值。

## 先看第 53 行。怎么拿到第二份数据？

```java
// 从本次请求里取出账号，按账号查找注册过的用户。
User user = userMapper.getByUsername(userLoginDTO.getUsername().trim());
```

把最里面的 `userLoginDTO.getUsername().trim()` 换成小明的账号，这次调用就相当于 `userMapper.getByUsername("xiaoming")`。[UserMapper](06_UserMapper.java.md) 找到了记录，所以这里的变量 `user` 有值。

## 再看第 55 行。查到用户为什么还会失败？

```java
// 没有用户，或者密码不匹配，立即返回 null。
if (user == null || !passwordEncoder.matches(userLoginDTO.getPassword(), user.getPasswordHash())) {
    return null;
}
// 只有密码匹配时才走到这一行。
return user;
```

| 这次读到的表达式 | 结果 | 怎么理解 |
| --- | --- | --- |
| `user == null` | `false` | 文件里找到了小明 |
| `userLoginDTO.getPassword()` | `cat8` | 从本次 DTO 读取 |
| `user.getPasswordHash()` | `H1` | 从已查到的记录读取 |
| `matches("cat8", H1)` | `false` | 这次的密码不匹配 |
| `!false` | `true` | 前面有取反符号，进入失败分支 |

**这里有两个不同的返回值。** `matches` 返回的是布尔值 `false`。外层的 `login` 根据这个结果执行 `return null;`，所以 [控制器](03_UserController.java.md) 最后接到的是 `null`。

## H1 最早从哪来？

回看同一个文件的 `register` 方法。小明第一次注册时，里面的密码是 `cat7`。

```java
// 取出账号，处理注册密码，再交给 Mapper 保存。
String username = userLoginDTO.getUsername().trim();
// 注册时调用 encode，生成用于以后比对的字符串。
String passwordHash = passwordEncoder.encode(userLoginDTO.getPassword());
// 把账号和摘要组成一条记录。
User user = new User(username, passwordHash);
return userMapper.insert(user);
```

`encode` 生成了保存用的字符串。登录时 `matches` 使用已存结果中带的盐来核对这次输入。小明如果改回 `cat7`，比对成功，方法就走到第 58 行，把查到的 `User` 交回控制器。

---

[上一篇 · UserService](04_UserService.java.md) · **[下一篇 · UserMapper](06_UserMapper.java.md)**
