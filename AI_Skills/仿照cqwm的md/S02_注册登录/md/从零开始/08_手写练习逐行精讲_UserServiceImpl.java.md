# S02 · 08　注册怎么保存密码，登录又怎么比对？

[课程目录](../00_账号密码注册登录.md) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) · [文件说明](../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java.md)

这课先看四个动词。注册时先 `encode` 处理输入的密码，再 `insert` 保存用户。登录时先 `getByUsername` 查人，再用 `matches` 判断密码是否匹配。

```text
注册    输入密码 → encode → 密码摘要 → new User → insert
登录    输入账号 → getByUsername → 已保存的 User
        本次输入的密码 + User 里的密码摘要 → matches → true 或 false
```

## 在 IDEA 里写在哪里

沿用 S01 的手写项目 `AI_Skills/学习仿照cqwm项目`，本课新建 `sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java`。

1. 在手写项目里展开 `sky-server → src → main → java`。缺少目录时，先在模块下按层级新建目录 `src/main/java`。
2. 右击 `java`，选择 **新建 → 包**，输入 `com.sky.service.impl`。已有这个包时直接打开。
3. 右击 `com.sky.service.impl`，选择 **新建 → Java 类**，输入 `UserServiceImpl`，类型选 **类（Class）**。IDEA 自动生成的 `package` 和类声明各保留一份。

## 这个文件的完整写法

```java
// impl 包放业务接口的具体实现。
package com.sky.service.impl;

// 接收控制器传来的账号和密码。
import com.sky.dto.UserLoginDTO;
// 表示要保存或已查到的用户。
import com.sky.entity.User;
// 负责读写本地账号记录。
import com.sky.mapper.UserMapper;
// 规定注册和登录的方法签名。
import com.sky.service.UserService;
// 让 Spring 注入数据访问对象。
import org.springframework.beans.factory.annotation.Autowired;
// 提供生成和比对密码摘要的方法。
import org.springframework.security.crypto.password.Pbkdf2PasswordEncoder;
// 把业务实现类交给 Spring 创建。
import org.springframework.stereotype.Service;
// 账号文件读写失败时向调用方传递异常。
import java.io.IOException;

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

    // 控制器传入注册信息。保存成功返回 true，重名返回 false，读写失败抛出 IOException。
    @Override
    public boolean register(UserLoginDTO userLoginDTO) throws IOException {
        // 去掉账号首尾空格，保留密码原样。
        String username = userLoginDTO.getUsername().trim();
        // 注册时调用 encode，生成用于以后比对的字符串。
        String passwordHash = passwordEncoder.encode(userLoginDTO.getPassword());
        // 把账号和摘要组成一条记录。
        User user = new User(username, passwordHash);
        return userMapper.insert(user);
    }

    // 控制器传入登录信息。匹配返回已保存的用户，否则返回 null，读取失败抛出 IOException。
    @Override
    public User login(UserLoginDTO userLoginDTO) throws IOException {
        // 按注册时相同的规则处理账号，再查找对应的记录。
        User user = userMapper.getByUsername(userLoginDTO.getUsername().trim());
        // 没有这个账号，或者输入的密码与已保存的摘要不匹配。
        if (user == null || !passwordEncoder.matches(userLoginDTO.getPassword(), user.getPasswordHash())) {
            return null;
        }
        return user;
    }
}
```

## 逐行读懂

行号从上面文件最上面的包说明注释开始，空行也计入。IDEA 折叠了导入语句时，点 `import` 旁的省略号即可展开。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～20 | `import` | 前几项是本项目已经写好的类。`Pbkdf2PasswordEncoder` 来自刚才加在服务模块里的密码处理库。 |
| 21～23 | `@Service`、`implements` | Spring 根据注解创建业务对象。`implements UserService` 表示这个类负责实现上一课声明的两个方法。 |
| 25～27 | `@Autowired` | Spring 把已创建的 `UserMapper` 放进这个字段，下面两个方法都可以调用它。 |
| 29～30 | `passwordEncoder` | 创建一次编码器。四个参数依次表示无额外密钥、16 字节随机盐、600000 次迭代、256 位输出。它们是编码器设置，和账号密码填写规则无关。 |
| 32～35 | `public UserServiceImpl()` | 和类同名、没有返回类型的是构造方法。创建对象时执行一次，设定 PBKDF2 使用 HMAC-SHA256。 |
| 37～39 | `@Override` | 标明下面的 `register` 是接口里声明过的方法。写错方法名或参数类型时，编译器能发现。 |
| 40～41 | `getUsername().trim()` | 从请求对象拿到账号并去掉首尾普通空格。例如用户输入 ` xiaoming `，保存时使用 `xiaoming`。 |
| 42～43 | `encode` | 把密码交给编码器，获得包含随机盐和摘要的字符串。输入的密码保持原样。 |
| 44～47 | `new User`、`insert` | 用账号和摘要构造记录，交给 Mapper。将 Mapper 返回的成功或重名结果直接交回控制器。 |
| 49～53 | `getByUsername` | 登录使用和注册相同的账号处理方式。按账号读取已保存的用户，缺少记录时得到 `null`。 |
| 54～57 | `user == null` 和逻辑或 | 逻辑或 `\|\|` 左边为真时，右边不会执行。这样找不到用户时，就不会对空对象调用 `getPasswordHash()`。 |
| 55 | `!passwordEncoder.matches(...)` | 第一个参数是本次输入的密码，第二个参数是已存摘要。匹配时得到 `true`，前面的 `!` 把它反过来，表示不匹配时进入失败分支。 |
| 58～60 | `return user` | 走到这里说明人找到了、密码也匹配，返回记录给控制器。 |

### 为什么登录不用 encode 再算一遍？

注册时编码器会生成随机盐。即使两个人选了相同的密码，分别调用 `encode` 得到的结果通常也不同。登录时 `matches` 从保存的结果里取出原来的盐，再按同一套参数比对。应用只需要知道是否匹配。

阅读这段代码先记住参数顺序。注册用 `encode(输入密码)`，登录用 `matches(输入密码, 已存摘要)`。算法参数供以后查阅，相关依据见 [OWASP 密码存储指南的 PBKDF2 部分](https://cheatsheetseries.owasp.org/cheatsheets/Password_Storage_Cheat_Sheet.html#pbkdf2)。

---

[上一课 · 控制器怎么知道业务层提供哪些方法？](07_手写练习逐行精讲_UserService.java.md) · **[下一课 · 两个 POST 请求是怎样走到业务层的？](09_手写练习逐行精讲_UserController.java.md)**
