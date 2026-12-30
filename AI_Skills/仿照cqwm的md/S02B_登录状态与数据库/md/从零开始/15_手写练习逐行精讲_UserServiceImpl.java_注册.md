# S02B · 15　手写注册，把账号存进 MySQL

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) · [文件说明](../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java.md)

现在写接口里的第一个方法。旧版最后一句 `return userMapper.insert(user);` 不能沿用，因为新 Mapper 的 insert 返回 void。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\service\impl\UserServiceImpl.java
```

1. 接着第 14 课，在构造方法结束的右花括号后按两次 Enter，保留最下面顶格的类结束符。
2. 把下面的方法写在这一处。`@Override` 前面 4 个空格，方法内的语句 8 个空格。
3. 如果从上次的旧文件接着改，就把旧 register 方法连同它上方的注释和 `@Override` 一起换成这一段。

## 在类里面写 register 方法

```java
    // 控制器传入注册信息。保存成功返回 true，重名返回 false。
    @Override
    public boolean register(UserLoginDTO userLoginDTO) {
        // 去掉账号首尾空格，保留密码原样。
        String username = userLoginDTO.getUsername().trim();
        // 注册时调用 encode，生成用于以后比对的字符串。
        String passwordHash = passwordEncoder.encode(userLoginDTO.getPassword());
        // 把账号和摘要组成一条记录。
        User user = new User();
        user.setUsername(username);
        user.setPasswordHash(passwordHash);
        try {
            userMapper.insert(user);
            return true;
        } catch (DuplicateKeyException duplicate) {
            // 数据库用唯一键保证同名账号只能注册一次。
            return false;
        }
    }
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～3 | `@Override、boolean register` | 实现接口第一个方法，参数是控制器收到的 DTO。返回 true 或 false。 |
| 4～5 | `getUsername().trim()` | 先取表单账号，再去掉首尾空格，保存为局部变量 username。 |
| 6～7 | `passwordEncoder.encode` | 取原样输入的密码，交给编码器得到可保存的字符串 passwordHash。 |
| 8～9 | `new User()` | 用第 07 课的无参构造创建一份空实体。 |
| 10～11 | `两个 setter` | 把处理后的 username 和 passwordHash 填入实体。id、createTime 交给数据库生成。 |
| 12～14 | `try、insert、return true` | 调用第 09 课的 insert，实际 SQL 是第 10 课写的那条。正常执行完后由这里返回 true。 |
| 15～17 | `catch、return false` | 第 03 课的账号唯一键挡住了重名，捕获特定异常后返回 false。 |
| 18～19 | `两个右花括号` | 依次结束 catch 和 register。外层类的结束符还在下面。 |

### 用三个变量串起来

```text
userLoginDTO     输入的账号和密码
       ↓ trim、encode
user             username = xiaoming，passwordHash = H1
       ↓ userMapper.insert(user)
数据库的行        id = 7，username = xiaoming，password_hash = H1，create_time = 注册时间
```

这里只有重复键异常被转为 false，其他数据库异常不会被误写成“账号已存在”。

---

[上一课 · 整理业务实现类，接上新的 Mapper](14_手写练习逐行精讲_UserServiceImpl.java_类和依赖.md) · **[下一课 · 手写登录，查出用户并核对密码](16_手写练习逐行精讲_UserServiceImpl.java_登录.md)**
