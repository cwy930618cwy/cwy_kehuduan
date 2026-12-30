# S02 · 01　Lombok 是什么？@Getter 和 @Setter 帮我写了什么？

第一次接触这个库，先看[认识 Lombok 本身，打开 JAR 看里面有什么](01_先认识Lombok_它是什么_里面有什么_为什么要用.md)。

[打开你手写的 UserLoginDTO.java](../../../../学习仿照cqwm项目/sky-pojo/src/main/java/com/sky/dto/UserLoginDTO.java) · [回到第 01 课](../从零开始/01_手写练习逐行精讲_UserLoginDTO.java.md)

**Lombok 是一个帮你在编译时自动生成常用 Java 代码的工具库。** 在你刚写的 `UserLoginDTO` 里，两个字段配上两个注解，Lombok 就能帮你写出四个方法。

| 你写的字段 | `@Setter` 生成的方法，用来写入 | `@Getter` 生成的方法，用来读取 |
| --- | --- | --- |
| `username` 账号 | `setUsername("xiaoming")` | `getUsername()` |
| `password` 密码 | `setPassword(...)` | `getPassword()` |

先记一句话，**set 是放进去，get 是取出来**。下面先只看账号这一项。

## 1. 为什么需要这两个方法？

你在类里写了一个字段。

```java
// 保存这一次请求里的账号。
private String username;
```

`private` 表示这个字段由类内部管理。在后面写的 `UserServiceImpl` 里，直接写 `userLoginDTO.username` 会受到访问限制。我们可以给这个类加两个公开的方法，让别的类通过方法存取账号。

假设程序收到了账号 `xiaoming`。下面三行演示数据怎么进入对象，再被读出来。读懂就行，不用加进你的 DTO 文件。

```java
// 创建一个空的请求对象，变量名叫 userLoginDTO。
UserLoginDTO userLoginDTO = new UserLoginDTO();

// 调用写入方法，把账号放进这个对象。
userLoginDTO.setUsername("xiaoming");

// 调用读取方法，拿到刚刚存进去的账号。
String name = userLoginDTO.getUsername();
```

| 读到哪一步 | 对象里的 `username` | 发生了什么 |
| --- | --- | --- |
| `new UserLoginDTO()` | `null` | 对象建好了，账号还没填。 |
| `setUsername("xiaoming")` | `"xiaoming"` | 把传进来的字符串存到字段中。 |
| `getUsername()` | `"xiaoming"` | 把字段的值返回给调用者，变量 `name` 得到 `"xiaoming"`。原来的值仍然在对象里。 |

## 2. 你写的四行 Lombok 代码，分别是什么意思？

这是你当前文件的写法。先看 `import`，再看类上面的两个 `@`。

```java
// 这个类放在 com.sky.dto 包里。
package com.sky.dto;

// 引入 Getter 注解，后面就能直接写 @Getter。
import lombok.Getter;
// 引入 Setter 注解，后面就能直接写 @Setter。
import lombok.Setter;

// 给下面的两个字段生成读取方法。
@Getter
// 给下面的两个字段生成写入方法。
@Setter
public class UserLoginDTO {

    // 保存用户输入的账号。
    private String username;

    // 保存本次请求输入的密码。
    private String password;
}
```

| 代码 | 怎么读 |
| --- | --- |
| `import lombok.Getter;` | `lombok` 是包名，`Getter` 是包里的注解名。`import` 让你可以用短名字 `Getter`。 |
| `import lombok.Setter;` | 同理，引入 `Setter` 这个名字。两个 `import` 都只负责引入名字。 |
| `@Getter` | `@` 表示在这里使用注解。Lombok 看到它，就为当前类的两个字段生成读取方法。 |
| `@Setter` | 让 Lombok 生成写入方法，接收一个值并保存到对应字段中。 |

**只写 `import` 能生成方法吗？** 不能。要把注解用在类或字段上。你这里把注解写在类上，所以两个字段都能用。想了解命名规则，可以看 [Lombok 官方的 Getter 和 Setter 说明](https://projectlombok.org/features/GetterSetter)。

## 3. 如果不用 Lombok，四个方法要怎么手写？

下面是功能相同的普通 Java 写法，专门用来对照。**你原来的文件保留上一节的写法即可，两份代码选一份。**

```java
// 包名保持不变。
package com.sky.dto;

// 仍然用这个类接收账号和密码。
public class UserLoginDTO {

    // 当前对象保存的账号。
    private String username;

    // 当前对象保存的密码。
    private String password;

    // 调用者传入账号，保存到当前对象，无返回值。
    public void setUsername(String username) {
        this.username = username;
    }

    // 调用者无需传参，直接读取当前对象保存的账号。
    public String getUsername() {
        return this.username;
    }

    // 调用者传入密码，保存到当前对象，无返回值。
    public void setPassword(String password) {
        this.password = password;
    }

    // 调用者无需传参，返回本次请求里的密码供业务层处理。
    public String getPassword() {
        return this.password;
    }
}
```

### 为什么 `this.username = username;` 两边都叫 username？

当你调用 `userLoginDTO.setUsername("xiaoming")` 时，实际发生了下面这件事。

```text
this.username     =     username
当前对象的字段      ←     方法收到的参数 "xiaoming"
```

- `this` 指这次调用方法的那个对象，也就是这里的 `userLoginDTO`。
- 左边的 `this.username` 是这个对象里负责保存账号的字段。
- 右边的 `username` 是括号里 `String username` 声明的参数，这次拿到的是 `"xiaoming"`。
- `=` 表示赋值，把右边的值交给左边保存。

### 为什么一个写 void，另一个写 String？

| 代码 | 需要传什么 | 调用后拿到什么 |
| --- | --- | --- |
| `public void setUsername(String username)` | 要保存的账号 | `void` 表示没有返回值。它完成的是写入动作。 |
| `public String getUsername()` | 空括号表示不需要传参数 | `String` 表示返回一个字符串。`return this.username;` 把保存的值交给调用者。 |

两个方法的 `public` 都表示其他类可以调用它们。Lombok 帮你省掉的正是这类写法反复出现的方法。

## 4. 什么时候引入了 Lombok？在哪里？

还记得 S01 写的两份 `pom.xml` 吗？你当时已经给这个模块声明了 Lombok。

| 顺序 | 打开哪个文件 | 这一处做了什么 |
| --- | --- | --- |
| ① 约定版本 | [手写项目根 pom.xml](../../../../学习仿照cqwm项目/pom.xml) | `<lombok>1.18.30</lombok>` 保存版本号，`dependencyManagement` 用 `${lombok}` 统一指定版本。 |
| ② 引入依赖 | [手写项目 sky-pojo/pom.xml](../../../../学习仿照cqwm项目/sky-pojo/pom.xml) | 在 `dependencies` 里声明 `org.projectlombok:lombok`，这个模块就能用它。 |
| ③ 在代码里使用 | [UserLoginDTO.java](../../../../学习仿照cqwm项目/sky-pojo/src/main/java/com/sky/dto/UserLoginDTO.java) | 用 `import` 引入注解名，再写 `@Getter` 和 `@Setter`。 |

Maven 解析依赖时优先使用可用的本地缓存，需要时才下载。你这台电脑已经有这份 JAR。

```text
C:\Users\v_vweiychen\.m2\repository\org\projectlombok\lombok\1.18.30\lombok-1.18.30.jar
```

想回忆为什么子模块能省掉版本号，见 [S01 · Lombok 版本怎么传给子模块](../../../S01_基础后端/md/答疑/01_第27至41行_Lombok版本怎么传给子模块.md)。

## 5. 为什么打开 Java 文件，看不到生成的方法？

在这个项目使用的 JDK 17 环境里，Lombok 在 Java 编译过程中通过注解处理器工作。正常启用时，生成的方法会进入编译结果 `UserLoginDTO.class`，你手写的 `UserLoginDTO.java` 仍然保留简短的注解写法。[Lombok 官方的编译过程说明](https://projectlombok.org/contributing/lombok-execution-path)

现在只学代码，看到 `@Getter` 就可以在脑子里补上 `getUsername()` 和 `getPassword()`。你不需要先运行项目。

## 6. 放回注册登录流程，谁在调用这些方法？

```text
客户端发送 JSON，里面有 username 和 password
    ↓
Spring MVC 让 Jackson 把数据填进 UserLoginDTO
    ↓  可以用 setUsername(...) 和 setPassword(...) 写入
UserLoginDTO 保存这次输入的两个值
    ↓  业务层用 getUsername() 和 getPassword() 读取
UserServiceImpl 处理注册或登录
```

后面第 08 课的 [UserServiceImpl.java](../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) 里已经有这两行。

```java
// 先读取账号，再去掉首尾普通空格。
String username = userLoginDTO.getUsername().trim();

// 先读取本次输入的密码，再由密码编码器生成摘要。
String passwordHash = passwordEncoder.encode(userLoginDTO.getPassword());
```

把第二行从里往外读。`getPassword()` 只负责取值，`passwordEncoder.encode(...)` 负责生成密码摘要。Lombok 在这里帮你生成的是取值方法。

**[回到第 01 课](../从零开始/01_手写练习逐行精讲_UserLoginDTO.java.md) · [下一课 · User.java 如何表示一条账号记录](../从零开始/02_手写练习逐行精讲_User.java.md)**
