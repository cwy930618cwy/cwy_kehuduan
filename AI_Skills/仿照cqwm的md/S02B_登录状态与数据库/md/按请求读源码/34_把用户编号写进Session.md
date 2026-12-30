# 34　session.setAttribute 这行代码把 7 存到哪儿了？

小明登录　/　[上一课 · 33](33_创建会话和更换编号.md) · [分步目录](00_分步学习目录.md) · [手写顺序](../从零开始/00_手写练习目录.md)

这次只读一行。先算第二个参数，再读第一个参数给它起的名字。

[UserController.java](../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java) · 第 72 行

```java
session.setAttribute("userId", user.getId());
```

| 片段 | 这次实际表示 |
| --- | --- |
| `session` | 前一讲取得的会话对象 |
| `setAttribute` | 用一个名字保存一个值 |
| `"userId"` | 由我们自己约定的属性名，是字符串 |
| `user.getId()` | 从查出来的 User 读取编号，值为 Long 类型的 7 |

```text
写入前  会话 A17  没有 userId 这个属性
写入后  会话 A17  userId → 7
```

### 和上节的手写代码放在一起

旧版存 `"username"` 和 `user.getUsername()`。现在用户表有了主键，用编号查这一行更直接。写入的名字与下一次读取时的名字必须一致。

[UserController.java](../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java) · 第 82 行

```java
Long userId = session == null ? null : (Long) session.getAttribute("userId");
```

这一行的 `getAttribute("userId")` 正好读回上面保存的值。取成 `"username"` 就找不到刚刚存的这一项。稍后我们再把这一整行拆开。

写入会话不会自动修改 MySQL，也不会自动把 7 展示到页面。展示需要紧接着的 return。

---

存进 Session 是为了下一次请求还能找到小明，现在要解决的是本次登录如何返回资料。

[下一课 · 35　user 有四个字段，为什么响应里只有三个？](35_从User挑三项给VO.md)
