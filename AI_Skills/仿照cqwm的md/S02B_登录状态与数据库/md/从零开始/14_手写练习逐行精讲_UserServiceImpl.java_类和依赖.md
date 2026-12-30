# S02B · 14　整理业务实现类，接上新的 Mapper

**[图解 · 为什么还要拆出 impl？点一次登录，实际执行哪个方法？](../答疑/13_UserService和UserServiceImpl什么时候用_为什么要拆impl.md)**　把启动时的构造方法和点击登录时的业务方法分开看。

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) · [文件说明](../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java.md)

这一课只整理类头、注入的 Mapper 和密码编码器。**下面是中间写法，三个业务方法在接下来的三课补齐。**

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\service\impl\UserServiceImpl.java
```

1. 打开手写版 `sky-server → src → main → java → com.sky → service → impl → UserServiceImpl.java`。
2. 从旧文件开头到构造方法这一段，对照下面改。`java.io.IOException` 换成 `org.springframework.dao.DuplicateKeyException`。Mapper 和密码编码器继续用。
3. 本课先把这个手写文件整理成下方框架。旧注册、登录方法下一步会换掉，不要在原方法后再叠加一份同名方法。
4. 注意末尾连续两个右花括号。缩进的那个结束构造方法，顶格的那个结束类。后面都在两者之间加方法。

## 先写类、成员和构造方法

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
}
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～2 | `package com.sky.service.impl` | impl 目录放业务接口的具体实现。 |
| 4～11 | `四个 com.sky 导入` | 分别使用提交表单、用户记录、数据库接口和业务接口。 |
| 12～15 | `Autowired、DuplicateKeyException` | 前者用于让 Spring 注入 Mapper，后者用于接住数据库的重复键错误。 |
| 16～19 | `Pbkdf2PasswordEncoder、Service` | 保留上一阶段的密码处理库和业务组件注解。 |
| 21～23 | `@Service、implements UserService` | 让 Spring 管理这份实现，并说明它要提供第 13 课的三个方法。 |
| 25～27 | `private UserMapper userMapper` | Spring 注入第 09 课那个接口的代理。下面的方法都会通过它访问数据库。 |
| 29～30 | `passwordEncoder` | 沿用现有参数，依次是空的额外密钥字符串、16 字节随机盐、60 万次迭代、256 位摘要。 |
| 32～35 | `public UserServiceImpl()` | 类名和构造方法同名，没有返回类型。构造时设置后续编码与比对使用的算法。 |
| 36 | `}` | 最外面的右花括号，留着关掉整个类。 |

### 先分清接口文件和实现类文件

`UserService.java` 里面的方法只有分号。`UserServiceImpl.java` 才放具体方法体。现在这个框架尚未实现接口要求的方法，接下来依次补 register、login、getById。

---

[上一课 · 给业务接口加上按编号查人的方法](13_手写练习逐行精讲_UserService.java.md) · **[下一课 · 手写注册，把账号存进 MySQL](15_手写练习逐行精讲_UserServiceImpl.java_注册.md)**
