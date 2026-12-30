# S02B · 07　把两个字段的 User 改成一行数据库记录

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-pojo/src/main/java/com/sky/entity/User.java) · [完成版源码](../../../../../sky-pojo/src/main/java/com/sky/entity/User.java) · [文件说明](../sky-pojo/src/main/java/com/sky/entity/User.java.md)

旧 `User` 只有账号和密码摘要。现在对着第 03 课的表写出编号和注册时间，让它能接住一条完整的查询结果。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-pojo\src\main\java\com\sky\entity\User.java
```

1. 打开 `AI_Skills → 学习仿照cqwm项目 → sky-pojo → src → main → java → com.sky → entity → User.java`，这次修改已有类。
2. 保留 `package com.sky.entity;` 和 Getter，去掉旧的 `AllArgsConstructor` 导入和注解。补上 Setter、LocalDateTime 的导入和 `@Setter`。
3. 把两个旧字段上的 `final` 去掉。先在 username 上方写 id，再在 passwordHash 下方写 createTime。类的左右花括号各保留一个。
4. 下面给出的是修改后的整份文件。可以直接对照重写，别把第二份 class 追加到原文件末尾。

## 这个文件改完后的完整写法

```java
// entity 包里的 User 对应数据库的一行用户记录。
package com.sky.entity;

// 为业务层生成读取字段的方法。
import lombok.Getter;
// 为注册和 MyBatis 查询结果提供写入字段的方法。
import lombok.Setter;
// 接收数据库中的注册时间。
import java.time.LocalDateTime;

// 注册时由业务层创建，查询时由 MyBatis 创建并填入各列的值。
@Getter
@Setter
public class User {

    // 数据库自动分配的主键，也是当前会话记住的用户编号。
    private Long id;

    // 用户输入的账号，去掉首尾空格后保存。
    private String username;

    // 只在注册保存和登录比对时使用，不放进登录响应。
    private String passwordHash;

    // MySQL 插入记录时填写的时间。
    private LocalDateTime createTime;
}
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～2 | `package com.sky.entity` | 包名与文件夹对应。后面的 XML 用这个完整包名查找 User。 |
| 4～7 | `Getter、Setter` | 导入 Lombok 的读取与写入注解，供下面两行注解使用。 |
| 8～9 | `java.time.LocalDateTime` | 引入 JDK 自带的日期时间类型，用来接住注册时间。 |
| 11～14 | `@Getter、@Setter` | 创建后能逐项写入，也能取值。当前类没有显式构造方法，Java 提供无参构造。 |
| 16～17 | `Long id` | 数据库分配的主键。新建对象尚未拿到编号时能保持 null。 |
| 19～20 | `String username` | 账号。小明输入的 xiaoming 最后保存在这里。 |
| 22～23 | `String passwordHash` | 保存密码编码结果，写成驼峰形式，对应表里的 password_hash。 |
| 25～27 | `LocalDateTime createTime` | 接收数据库生成的时间。最后一个右花括号关掉整个类。 |

### 为什么这一课要去掉 final？

旧写法用 `new User(username, passwordHash)` 一次传完。现在第 15 课会先 `new User()`，再用 `setUsername` 和 `setPasswordHash` 分两次写入。普通 setter 不能改已经固定的 final 字段。

原来的 [UserLoginDTO](../../../../学习仿照cqwm项目/sky-pojo/src/main/java/com/sky/dto/UserLoginDTO.java) 只接收输入框的两项内容，保持原样。

---

[上一课 · 让 MyBatis 找到 XML，认出下划线字段](06_手写练习逐行精讲_application.yml_映射文件.md) · **[下一课 · 让登录结果能带回编号、账号和注册时间](08_手写练习逐行精讲_UserLoginVO.java.md)**
