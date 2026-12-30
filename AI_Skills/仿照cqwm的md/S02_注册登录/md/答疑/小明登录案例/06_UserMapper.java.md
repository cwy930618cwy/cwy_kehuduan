# 06 · UserMapper.java　只知道账号，怎么查到注册记录？

[8 篇案例目录](00_从一次登录看懂8个文件.md) · [打开手写源码](../../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/mapper/UserMapper.java) · `sky-server`

**`UserMapper` 负责按账号读写文件。** 在这次失败的登录里，它其实已经成功查到了小明的记录。

## 它在哪一步？

```text
UserServiceImpl 传入 "xiaoming"
    ↓
UserMapper.getByUsername("xiaoming")  ← 你在这里
    ↓ 读取账号文件
xiaoming=H1
    ↓
new User("xiaoming", H1)
    ↓
交回业务层，业务层再去核对这次输入的 cat8
```

`H1` 是讲解中为密码摘要取的简写。文件位置由第 31 行决定，位于当前用户主目录的 `.cwy-kehuduan/s02-users.properties`。

## 注册时，谁把这一条写进文件？

当时 [UserServiceImpl 第 46 行](../../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) 调用 `userMapper.insert(user)`。读这个文件的 `insert` 方法，先看第 55 行的查重。同名账号已经存在就返回 `false`，第一次注册才继续往下走。

```java
// 先把这次要保存的两个值装进一份键值表。
Properties record = new Properties();
record.setProperty(user.getUsername(), user.getPasswordHash());
```

第一个参数是键 `xiaoming`，第二个参数是这个键对应的值 `H1`。第 66 行的 `record.store(output, null)` 才把记录写进文件。这里的 `null` 表示没有额外的文件注释，密码摘要在前面已经填入。

## 登录时，只传一个账号为什么就够了？

看第 41～49 行的读取过程。

```java
// 先把文件中的键值对读进 users。
Properties users = new Properties();
// 从文件加载键值对，离开大括号时自动关闭输入流。
try (InputStream input = Files.newInputStream(file)) {
    users.load(input);
}

// 用账号作键，只取出这个账号对应的摘要。
String passwordHash = users.getProperty(username);
// 找到就把账号和摘要交给 User 的构造方法。
return passwordHash == null ? null : new User(username, passwordHash);
```

| 业务层传过来什么 | `getProperty` 读到什么 | Mapper 返回什么 |
| --- | --- | --- |
| 已经注册的 `xiaoming` | 对应的摘要 `H1` | 一个 [User 对象](07_User.java.md) |
| 一个从未注册的账号 | `null` | `null` |

小明输入 `cat7` 还是 `cat8`，传进查询方法的都是相同的账号 `xiaoming`。查询方法只负责取出记录。**这就解释了为什么输错密码时，Mapper 仍然会返回 User。** 后面由 [UserServiceImpl](05_UserServiceImpl.java.md) 判断能否登录。

---

[上一篇 · UserServiceImpl](05_UserServiceImpl.java.md) · **[下一篇 · User](07_User.java.md)**
