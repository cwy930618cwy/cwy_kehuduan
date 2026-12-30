# S02B · 08　让登录结果能带回编号、账号和注册时间

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java) · [完成版源码](../../../../../sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java) · [文件说明](../sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java.md)

上一课的 User 有四个值。现在写一份给页面看的数据，只挑编号、账号、注册时间。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-pojo\src\main\java\com\sky\vo\UserLoginVO.java
```

1. 打开手写版 `sky-pojo → src → main → java → com.sky → vo → UserLoginVO.java`。别改到 dto 下的同名开头文件。
2. 保留原来的 `@Getter`、`@AllArgsConstructor` 和 username 字段。在 import 区补上 `java.time.LocalDateTime`。
3. 在 username 前加 id，在它后面加 createTime。这三个字段都保留 `final`。

## 这个文件改完后的完整写法

```java
// vo 包放准备返回给客户端的数据。
package com.sky.vo;

// 按下面三个字段的顺序生成构造方法。
import lombok.AllArgsConstructor;
// 生成供 Spring MVC 输出 JSON 的读取方法。
import lombok.Getter;
// 表示从用户表读出的注册时间。
import java.time.LocalDateTime;

// 登录成功和刷新页面时，控制器都把相同的三个字段放进 Result.data。
@Getter
@AllArgsConstructor
public class UserLoginVO {

    // 数据库生成的用户编号。
    private final Long id;

    // 页面上显示的账号。
    private final String username;

    // 用户第一次注册的时间。
    private final LocalDateTime createTime;
}
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～2 | `package com.sky.vo` | 仍放在 vo 包，表示给调用方展示的结果。 |
| 4～9 | `import` | 保留构造与读取注解，新增日期类型，与 User.createTime 的类型保持一致。 |
| 11～14 | `@Getter、@AllArgsConstructor` | 生成读取方法和全参构造方法。页面所需的三项值在创建 VO 时一次给齐。 |
| 16～17 | `Long id` | 构造方法的第一个位置，来自 user.getId()。 |
| 19～20 | `String username` | 第二个位置，来自 user.getUsername()。 |
| 22～24 | `LocalDateTime createTime` | 第三个位置，来自 user.getCreateTime()。最后一行结束类。 |

### 上一课去掉 final，为什么这里保留？

注册创建 User 时只拿到两个值，之后查询才能取得四项。创建返回对象的时刻不同，用户已经查出来了，三个值可以直接交给构造方法。

| 这三个文件 | 自己要写的字段 |
| --- | --- |
| UserLoginDTO，沿用旧版 | username、password |
| User，上一课 | id、username、passwordHash、createTime |
| UserLoginVO，这一课 | id、username、createTime |

以后在控制器里创建 VO 时，就按现在的顺序写三个参数。

---

[上一课 · 把两个字段的 User 改成一行数据库记录](07_手写练习逐行精讲_User.java.md) · **[下一课 · 把读写文件的类改成数据库接口](09_手写练习逐行精讲_UserMapper.java.md)**
