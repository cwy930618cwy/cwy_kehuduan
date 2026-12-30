# S02B · 13　给业务接口加上按编号查人的方法

**[先看小明登录的例子 · UserService 和 UserServiceImpl 各在什么时候用？](../答疑/13_UserService和UserServiceImpl什么时候用_为什么要拆impl.md)**　同一个 login 方法，接口里写到分号，具体判断在实现类里。

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/service/UserService.java) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/service/UserService.java) · [文件说明](../sky-server/src/main/java/com/sky/service/UserService.java.md)

Mapper 已经会按编号查人。现在让控制器能通过业务层使用这个能力，先改业务接口，再写实现。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\service\UserService.java
```

1. 打开手写版 `sky-server → src → main → java → com.sky → service → UserService.java`，这一步先别进 impl。
2. 保留 DTO、User 两个导入。去掉旧的 `import java.io.IOException;` 及对应文件读写注释。
3. 原来的 register 与 login 去掉 `throws IOException`，保留方法名、参数和返回类型。
4. 在 login 声明下一行，接口最后的右花括号前，新增 `User getById(Long id);`。

## 这个接口改完后的完整写法

```java
// service 包放业务接口。
package com.sky.service;

// 注册和登录共用同一种请求数据。
import com.sky.dto.UserLoginDTO;
// 用 User 表示数据库查到的用户。
import com.sky.entity.User;

// 控制器调用这三个方法，具体步骤由 UserServiceImpl 实现。
public interface UserService {

    // 接收注册表单，保存成功返回 true，账号重复返回 false。
    boolean register(UserLoginDTO userLoginDTO);

    // 接收登录表单，密码匹配返回用户，失败返回 null。
    User login(UserLoginDTO userLoginDTO);

    // 接收会话里记住的用户编号，返回当前资料，找不到时返回 null。
    User getById(Long id);
}
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～2 | `package com.sky.service` | 包名不变。控制器继续从这里引用 UserService。 |
| 4～7 | `UserLoginDTO、User` | 前者接收提交的账号密码，后者装数据库查出的记录。 |
| 9～10 | `public interface UserService` | 接口只负责说清楚控制器可以调用什么。 |
| 12～13 | `boolean register(...)` | 向调用方报告能不能成功保存账号。这里仍然要 boolean，即使 Mapper.insert 已改成 void。 |
| 15～16 | `User login(...)` | 调用者交进来 DTO，账号密码匹配就取到 User，失败取到 null。 |
| 18～20 | `User getById(Long id)` | 只传编号就能查资料。它不需要账号密码表单，所以没有 DTO 参数。 |

### 为什么去掉 IOException？

原来的代码用 Java 文件流访问账号文件，方法声明把这种读写异常往外传。新的 Mapper 用数据库访问。这里同步去掉旧的文件异常声明，重名由实现类专门处理。

下一课先整理 `UserServiceImpl` 的类头，接着按这个接口的顺序实现三个方法。

---

[上一课 · 写刷新时按编号查询的 SELECT](12_手写练习逐行精讲_UserMapper.xml_按编号查.md) · **[下一课 · 整理业务实现类，接上新的 Mapper](14_手写练习逐行精讲_UserServiceImpl.java_类和依赖.md)**
