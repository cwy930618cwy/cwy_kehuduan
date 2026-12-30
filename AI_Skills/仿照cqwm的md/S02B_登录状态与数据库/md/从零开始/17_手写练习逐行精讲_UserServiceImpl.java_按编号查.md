# S02B · 17　把会话里的编号交给 Mapper

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) · [文件说明](../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java.md)

最后补上业务接口新增的 `getById`。小明已经登录，后面查询时控制器拿到的是编号，所以这里直接转给 Mapper。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\service\impl\UserServiceImpl.java
```

1. 在 `UserServiceImpl.java` 找到 login 末尾的 `return user;`。
2. 光标移到它下面那个右花括号之后，按两次 Enter。
3. 在最后一个顶格的右花括号前加入下面方法。若你原来的手写文件只写到了 login 的结束符，最下面还要另有一个顶格的右花括号结束整个类。

## 只追加这个方法

```java
    // 控制器传入会话里的编号，按编号读取最新资料，用户不存在时返回 null。
    @Override
    public User getById(Long id) {
        return userMapper.getById(id);
    }
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～2 | `@Override` | 对应第 13 课接口中的第三个方法。 |
| 3 | `User getById(Long id)` | 调用者给出用户编号，返回类型为 User。Long 与 User.id 的类型一致。 |
| 4 | `return userMapper.getById(id)` | 把入参转交给 Mapper。这里写的是 userMapper，所以调用第 09 课的接口，执行第 12 课的 SQL。 |
| 5 | `}` | 结束方法，再往下是前面保留的类结束符。 |

### 两个 getById 为什么不冲突？

左边的 `UserServiceImpl.getById` 负责接收控制器的调用，方法体中的 `userMapper.getById` 负责查库。调用对象不同。若把方法体写成只调用自己的 `getById(id)`，就会不停地调用自己。

从下一课开始改控制器，业务层的三个方法已经有了落点。

## 全部写完后的对照

下面是前几步拼好的整个文件，只用来找位置，**不用再写第二遍**。

<details>
<summary>展开查看 UserServiceImpl.java 全文</summary>

```java
// impl 包放业务接口的具体实现。
package com.sky.service.impl;

// 接收控制器传来的账号和密码。
import com.sky.dto.UserLoginDTO;
// 表示要保存或已查到的用户。
import com.sky.entity.User;
// 负责读写 MySQL 中的用户记录。
import com.sky.mapper.UserMapper;
// 规定注册和登录的方法签名。
import com.sky.service.UserService;
// 让 Spring 注入数据访问对象。
import org.springframework.beans.factory.annotation.Autowired;
// 让业务层识别数据库报告的账号重复。
import org.springframework.dao.DuplicateKeyException;
// 提供生成和比对密码摘要的方法。
import org.springframework.security.crypto.password.Pbkdf2PasswordEncoder;
// 把业务实现类交给 Spring 创建。
import org.springframework.stereotype.Service;

// Spring 创建这个对象，控制器调用 UserService 时执行这里的代码。
@Service
public class UserServiceImpl implements UserService {

    // Spring 注入同一个 UserMapper，供注册和登录共用。
    @Autowired
    private UserMapper userMapper;

    // 使用 16 字节随机盐、60 万次迭代和 256 位摘要，空字符串表示不额外加密钥。
    private final Pbkdf2PasswordEncoder passwordEncoder = new Pbkdf2PasswordEncoder("", 16, 600000, 256);

    // Spring 创建服务时调用无参构造方法，为注册和登录选定同一种算法。
    public UserServiceImpl() {
        passwordEncoder.setAlgorithm(Pbkdf2PasswordEncoder.SecretKeyFactoryAlgorithm.PBKDF2WithHmacSHA256);
    }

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

    // 控制器传入会话里的编号，按编号读取最新资料，用户不存在时返回 null。
    @Override
    public User getById(Long id) {
        return userMapper.getById(id);
    }
}
```

</details>

---

[上一课 · 手写登录，查出用户并核对密码](16_手写练习逐行精讲_UserServiceImpl.java_登录.md) · **[下一课 · 搭好控制器，保留账号密码的空值判断](18_手写练习逐行精讲_UserController.java_类和公共判断.md)**
