# S02B · 16　手写登录，查出用户并核对密码

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) · [文件说明](../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java.md)

接着写 login。这里收到的仍然是一份 DTO，和注册的区别是先查已经保存的记录，再决定是否把这个 User 交给控制器。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\service\impl\UserServiceImpl.java
```

1. 在手写版 `UserServiceImpl.java` 里，找到上节 register 方法的结尾。
2. 在该方法下方空一行，保持下面还有一个顶格的类结束符。
3. 新增下面的 login 方法。若旧的 login 仍在，直接替换旧方法，并去掉旧的 `throws IOException`。

## 在 register 下方写 login

```java
    // 控制器传入登录信息。匹配返回已保存的用户，否则返回 null。
    @Override
    public User login(UserLoginDTO userLoginDTO) {
        // 按注册时相同的规则处理账号，再查找对应的记录。
        User user = userMapper.getByUsername(userLoginDTO.getUsername().trim());
        // 没有这个账号，或者输入的密码与已保存的摘要不匹配。
        if (user == null || !passwordEncoder.matches(userLoginDTO.getPassword(), user.getPasswordHash())) {
            return null;
        }
        return user;
    }
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～3 | `User login(...)` | 这次返回 User。控制器还要从中拿到编号和注册时间，所以成功时需要具体对象。 |
| 4～5 | `userMapper.getByUsername(...)` | 先取本次输入的账号，再 trim，最后按账号查询。第 11 课写的 SQL 会把摘要也查出来。 |
| 6～7 | `user == null` | 左边成立代表没有查到账号。逻辑或会短路，不再对空对象调用取值方法。 |
| 7 | `passwordEncoder.matches` | 第一个参数来自 DTO，是这次输入的密码。第二个来自数据库 User，是之前保存的摘要。 |
| 7～9 | `! 和 return null` | matches 为 false 时取反成 true，进入失败分支。账号不存在或密码不匹配都返回 null。 |
| 10～11 | `return user` | 两个失败条件都没满足，才把查到的对象交给控制器。最后一行关掉 login。 |

### 这句 if 里，三种情况怎么走？

| 查询与比对 | 这个方法交回什么 |
| --- | --- |
| 没有这个账号 | null，跳过密码比对 |
| 找到小明，输入错密码 | null |
| 找到小明，密码匹配 | 带编号、账号、摘要和注册时间的 User |

Java 业务层能用到完整的 User。给浏览器返回哪些字段，稍后交给控制器挑选。

---

[上一课 · 手写注册，把账号存进 MySQL](15_手写练习逐行精讲_UserServiceImpl.java_注册.md) · **[下一课 · 把会话里的编号交给 Mapper](17_手写练习逐行精讲_UserServiceImpl.java_按编号查.md)**
