# 07 · User.java　已经有了 DTO，为什么还需要 User？

[8 篇案例目录](00_从一次登录看懂8个文件.md) · [打开手写源码](../../../../../学习仿照cqwm项目/sky-pojo/src/main/java/com/sky/entity/User.java) · `sky-pojo`

**`User` 代表一条已经保存或准备保存的账号记录。** 登录时，小明手里有这次填写的密码，程序还需要知道他注册时留下了什么。后面这份数据就装在 `User` 里。

## 它在哪一步？

```text
文件里读到 xiaoming=H1
    ↓
UserMapper 调用 new User(username, passwordHash)
    ↓
User                                  ← 你在这里
    ├── username = xiaoming
    └── passwordHash = H1
    ↓
UserServiceImpl 从这个对象里拿到 H1
```

小明注册时输入 `cat7`，当时生成并保存的长字符串在这里简写为 `H1`。今天小明输成了 `cat8`，原来的账号记录依然是这一条。

## 为什么两个类里都有 username？

| 同一时刻的两个对象 | 账号 | 另一个字段 | 值从哪来 |
| --- | --- | --- | --- |
| `userLoginDTO` | `xiaoming` | `password = cat8` | 本次填写的内容 |
| `user` | `xiaoming` | `passwordHash = H1` | 用账号查询到的记录 |

DTO 提供查找用的账号，Mapper 拿同一个账号查文件，再把账号和查到的摘要一起放进 `User`。两个字段同名不会自动同步。

## 两次 new User，哪一次用的是文件里的值？

打开这两个文件，观察 `passwordHash` 来自哪里。

**第一次在注册时。** [UserServiceImpl 第 43～45 行](../../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) 用用户首次填写的密码生成摘要。

```java
// 注册时先生成摘要，再创建准备保存的记录。
String passwordHash = passwordEncoder.encode(userLoginDTO.getPassword());
// 把账号和摘要组成一条记录。
User user = new User(username, passwordHash);
```

**第二次在登录时。** [UserMapper 第 48～49 行](../../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/mapper/UserMapper.java) 按账号读取已经保存的摘要。

```java
// 查到记录时，从文件中读出的值成为第二个构造参数。
String passwordHash = users.getProperty(username);
return passwordHash == null ? null : new User(username, passwordHash);
```

`User.java` 中的 `@AllArgsConstructor` 让 Lombok 按字段顺序生成构造方法。第一个参数给 `username`，第二个给 `passwordHash`。`@Getter` 提供读取方法。

## 为什么 Mapper 返回了 User，控制器却拿到 null？

```text
Mapper 找到了记录       → 返回 User 给业务层
业务层发现 cat8 不匹配  → 返回 null 给控制器
```

**这是两个方法各自的返回值。** 账号存在和密码正确是两个判断。只有两项都满足，业务层才把这条记录继续交给控制器。

---

[上一篇 · UserMapper](06_UserMapper.java.md) · **[下一篇 · UserLoginVO](08_UserLoginVO.java.md)**
