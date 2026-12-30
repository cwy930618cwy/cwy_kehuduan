# S02 · 03　登录成功为什么只返回账号？

[课程目录](../00_账号密码注册登录.md) · [完成版源码](../../../../../sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java) · [文件说明](../sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java.md)

小明登录成功，页面只需显示他的账号。VO 是 View Object，可以理解为“给页面看的数据”。单独写一个只有账号的类，后面就可以明确控制返回内容。

## 在 IDEA 里写在哪里

沿用 S01 的手写项目 `AI_Skills/学习仿照cqwm项目`，本课新建 `sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java`。

1. 在手写项目里展开 `sky-pojo → src → main → java`。缺少目录时，先在模块下按层级新建目录 `src/main/java`。
2. 右击 `java`，选择 **新建 → 包**，输入 `com.sky.vo`。已有这个包时直接打开。
3. 右击 `com.sky.vo`，选择 **新建 → Java 类**，输入 `UserLoginVO`，类型选 **类（Class）**。IDEA 自动生成的 `package` 和类声明各保留一份。

## 这个文件的完整写法

```java
// vo 包放准备返回给客户端的数据。
package com.sky.vo;

// 生成接收账号的构造方法。
import lombok.AllArgsConstructor;
// 生成 getUsername()，供 Spring MVC 输出 JSON。
import lombok.Getter;

// 登录成功后，控制器只把这个对象放进 Result 的 data。
@Getter
@AllArgsConstructor
public class UserLoginVO {

    // 来自已登录用户的账号，页面可以用它显示当前用户。
    private final String username;
}
```

## 逐行读懂

行号从上面文件最上面的包说明注释开始，空行也计入。IDEA 折叠了导入语句时，点 `import` 旁的省略号即可展开。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～2 | `com.sky.vo` | 把准备输出的类放在 `vo` 包里，和传进来的 DTO 分开。 |
| 4～7 | `import` | 用到和 `User` 相同的两个 Lombok 注解。 |
| 9～11 | `@Getter`、`@AllArgsConstructor` | 生成 `getUsername()` 和一个只接收账号的构造方法。 |
| 12 | `UserLoginVO` | 表示登录成功后给客户端看的对象。 |
| 14～16 | `private final String username` | 由控制器从已确认的 `User` 里取出，创建 VO 时一次赋值。 |

### 为什么不直接返回 User？

`User` 的 `getPasswordHash()` 也能被 JSON 序列化工具读取。控制器只取 `user.getUsername()` 构造 VO，就不会把密码摘要放进响应。对照三个类，观察密码在哪一步离开了返回路径。

| 对象 | 里面有什么 | 谁需要它 |
| --- | --- | --- |
| `UserLoginDTO` | 账号、本次输入的密码 | 接收请求的控制器和处理请求的业务层 |
| `User` | 账号、已保存的密码摘要 | 业务层和数据访问层 |
| `UserLoginVO` | 账号 | 登录成功后的客户端 |

下一课加上外层的 `Result`，这个 VO 就会出现在 JSON 的 `data` 里。

**[前三课串讲 · 三个类怎么关联？从一个账号追到控制器、业务层、Mapper 和返回的 JSON](../答疑/03_DTO、Entity、VO有什么区别_代码怎么把它们连起来.md)**

---

[上一课 · 保存一条账号记录需要什么？](02_手写练习逐行精讲_User.java.md) · **[下一课 · 注册和登录怎样共用一份返回格式？](04_手写练习逐行精讲_Result.java.md)**
