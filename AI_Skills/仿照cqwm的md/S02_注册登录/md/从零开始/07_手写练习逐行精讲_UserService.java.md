# S02 · 07　控制器怎么知道业务层提供哪些方法？

[课程目录](../00_账号密码注册登录.md) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/service/UserService.java) · [文件说明](../sky-server/src/main/java/com/sky/service/UserService.java.md)

先站在控制器的角度想一想。有人注册时，我只需要知道写入成功还是重名。有人登录时，我还想拿到匹配的用户，才能在响应中告诉客户端登录的是谁。于是两个方法接收相同的输入，返回类型各有用途。

## 在 IDEA 里写在哪里

沿用 S01 的手写项目 `AI_Skills/学习仿照cqwm项目`，本课新建 `sky-server/src/main/java/com/sky/service/UserService.java`。

1. 在手写项目里展开 `sky-server → src → main → java`。缺少目录时，先在模块下按层级新建目录 `src/main/java`。
2. 右击 `java`，选择 **新建 → 包**，输入 `com.sky.service`。已有这个包时直接打开。
3. 右击 `com.sky.service`，选择 **新建 → Java 类**，输入 `UserService`，类型选 **接口（Interface）**。IDEA 自动生成的 `package` 和接口声明各保留一份。

## 这个文件的完整写法

```java
// service 包放业务接口。
package com.sky.service;

// 注册和登录都接收请求里的账号密码。
import com.sky.dto.UserLoginDTO;
// 登录成功后返回查到的用户记录。
import com.sky.entity.User;
// 本地文件读写失败时，异常会传递给控制器。
import java.io.IOException;

// 控制器通过这个接口使用注册和登录功能，具体步骤写在 UserServiceImpl。
public interface UserService {

    // 控制器传入注册信息。注册成功返回 true，重名返回 false，读写失败抛出 IOException。
    boolean register(UserLoginDTO userLoginDTO) throws IOException;

    // 控制器传入登录信息。匹配返回用户，失败返回 null，读取失败抛出 IOException。
    User login(UserLoginDTO userLoginDTO) throws IOException;
}
```

## 逐行读懂

行号从上面文件最上面的包说明注释开始，空行也计入。IDEA 折叠了导入语句时，点 `import` 旁的省略号即可展开。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～9 | `package`、`import` | 这个接口放在 `com.sky.service`，会用到请求对象、用户记录和文件读写异常。 |
| 11～12 | `public interface UserService` | `interface` 声明接口。它列出调用方可以使用的方法，具体步骤留给下一课的实现类。 |
| 14～15 | `boolean register(...)` | `boolean` 只有 `true` 和 `false`。控制器已经排除了空输入，所以这里只需区分保存成功和重名。 |
| 17～18 | `User login(...)` | 登录成功返回找到的用户，账号不存在或密码不匹配都返回 `null`。 |
| 15、18 | `UserLoginDTO userLoginDTO` | 左边的大写名称说明参数类型，右边的小写名称是本次收到的对象在方法里的名字。 |
| 15、18 | `throws IOException;` | 文件无法读写时让调用方知道出现了异常。这里方法声明以分号结尾，具体语句写在实现类中。 |
| 19 | `}` | 接口结束。 |

### 接口这个词有两种用法

| 在哪里看到 | 谁在调用 | 这里的例子 |
| --- | --- | --- |
| HTTP 接口 | 客户端向后端发请求 | `POST /user/user/register` |
| Java 接口 | 一段 Java 代码调用另一个对象 | `userService.register(userLoginDTO)` |

后面将看到，控制器声明的字段类型是 `UserService`，Spring 给这个字段放入的实际对象是 `UserServiceImpl`。

---

[上一课 · 账号保存在哪里，怎样按名字查找？](06_手写练习逐行精讲_UserMapper.java.md) · **[下一课 · 注册怎么保存密码，登录又怎么比对？](08_手写练习逐行精讲_UserServiceImpl.java.md)**
