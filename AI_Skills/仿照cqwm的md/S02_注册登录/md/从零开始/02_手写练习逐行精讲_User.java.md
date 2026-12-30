# S02 · 02　保存一条账号记录需要什么？

[课程目录](../00_账号密码注册登录.md) · [完成版源码](../../../../../sky-pojo/src/main/java/com/sky/entity/User.java) · [文件说明](../sky-pojo/src/main/java/com/sky/entity/User.java.md)

第 01 课的 DTO 收到了用户输入的密码。注册时，业务层把密码交给编码器处理，再把账号和处理结果组成一个 `User`。登录时，数据访问层按账号找到这条记录，重新组装出一个 `User`。

## 在 IDEA 里写在哪里

沿用 S01 的手写项目 `AI_Skills/学习仿照cqwm项目`，本课新建 `sky-pojo/src/main/java/com/sky/entity/User.java`。

1. 在手写项目里展开 `sky-pojo → src → main → java`。缺少目录时，先在模块下按层级新建目录 `src/main/java`。
2. 右击 `java`，选择 **新建 → 包**，输入 `com.sky.entity`。已有这个包时直接打开。
3. 右击 `com.sky.entity`，选择 **新建 → Java 类**，输入 `User`，类型选 **类（Class）**。IDEA 自动生成的 `package` 和类声明各保留一份。

## 这个文件的完整写法

```java
// entity 包放表示一条业务记录的类。
package com.sky.entity;

// 生成接收全部字段的构造方法。
import lombok.AllArgsConstructor;
// 生成读取账号和密码摘要的方法。
import lombok.Getter;

// 一条本地账号记录。注册时由业务层创建，登录时由 Mapper 读出。
@Getter
@AllArgsConstructor
public class User {

    // 去掉首尾空格的账号，也是查找这条记录的键。
    private final String username;

    // 注册时由密码编码器生成的结果，包含随机盐和密码摘要。
    private final String passwordHash;
}
```

## 逐行读懂

行号从上面文件最上面的包说明注释开始，空行也计入。IDEA 折叠了导入语句时，点 `import` 旁的省略号即可展开。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～2 | `com.sky.entity` | `entity` 表示实体，这里描述保存的一条账号记录。 |
| 4～7 | `import` | 引入 Lombok 的构造方法注解和读取字段的注解。 |
| 9～11 | `@Getter` | 提供 `getUsername()` 和 `getPasswordHash()`。这里创建时就给齐数据，所以没有加 `@Setter`。 |
| 11 | `@AllArgsConstructor` | 按字段声明顺序生成一个构造方法。第一个参数是账号，第二个是密码摘要。 |
| 12 | `public class User` | 类名用单数，一份 `User` 表示一个用户。 |
| 14～15 | `private final String username` | `final` 让这个字段只赋值一次。这个练习直接用唯一账号查找用户。 |
| 17～19 | `passwordHash` | 注册时来自 `encode`，登录时从文件中取出，交给 `matches` 判断。 |

### 两个 String 怎么分清顺序？

读到 `new User(username, passwordHash)` 时，从左到右对照类里的字段。第一个值交给 `username`，第二个值交给 `passwordHash`。两者都是字符串，写反了也可能编译通过，所以要按声明顺序理解。

同一个账号经过这两个类时，`UserLoginDTO.password` 是这一次输入的值，`User.passwordHash` 是保存下来供以后比对的值。

---

[上一课 · JSON 里的账号和密码，Java 用什么接收？](01_手写练习逐行精讲_UserLoginDTO.java.md) · **[下一课 · 登录成功为什么只返回账号？](03_手写练习逐行精讲_UserLoginVO.java.md)**
