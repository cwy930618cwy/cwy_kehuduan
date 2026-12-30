# S02 · 01　先认识 Lombok。它是什么、里面有什么、为什么要用？

[回到 S02 首页](../00_账号密码注册登录.md) · [打开手写的 UserLoginDTO.java](../../../../学习仿照cqwm项目/sky-pojo/src/main/java/com/sky/dto/UserLoginDTO.java)

**Lombok 是别人用 Java 写好、供其他 Java 项目使用的一套代码。** 这种可以拿来复用的代码叫“库”。Lombok 有个特别实用的功能，能在 Java 编译时，根据你写的字段和注解，自动补上有固定写法的代码。

拿你正在写的账号举例。你决定字段叫 `username`，类型是 `String`。你还想让别的类能读取这个账号，于是加了 `@Getter`。Lombok 读到这几条信息，就能写出下面这个方法。

```java
// 读取当前对象保存的账号，返回一个字符串。
public String getUsername() {
    return this.username;
}
```

**这个方法名是谁想出来的？** 你写了 `username`，Lombok 按照规则把首字母变成大写，再在前面加上 `get`。返回类型 `String` 也取自你写的字段。这就是“自动生成”的意思。

## 一、Lombok 在电脑上长什么样？

在你电脑上，它是一个叫 `lombok-1.18.30.jar` 的文件。JAR 是 Java 用来打包文件的格式，可以把许多编译好的类和配置文件放在一起。

```text
C:\Users\v_vweiychen\.m2\repository\org\projectlombok\lombok\1.18.30\lombok-1.18.30.jar
```

你在不同地方看到的几个名字，分别对应引入、使用和生成代码的过程。

| 在哪里看到 | 你看到的内容 | 它在做什么 |
| --- | --- | --- |
| [根 pom.xml](../../../../学习仿照cqwm项目/pom.xml) | `1.18.30` | 父工程约定用哪个版本。 |
| [sky-pojo/pom.xml](../../../../学习仿照cqwm项目/sky-pojo/pom.xml) | `org.projectlombok` 和 `lombok` | 告诉 Maven，这个模块需要用 Lombok。Maven 负责找到对应的 JAR。 |
| [UserLoginDTO.java](../../../../学习仿照cqwm项目/sky-pojo/src/main/java/com/sky/dto/UserLoginDTO.java) | `import lombok.Getter;` | 告诉 Java，下面写的 `Getter` 指的是 `lombok` 包里的那个注解。 |
| 同一个类的上方 | `@Getter` | 在这个类上使用注解，告诉 Lombok 给字段生成读取方法。 |
| [UserServiceImpl.java](../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) | `userLoginDTO.getUsername()` | 业务代码调用已经生成的方法，拿到这次请求输入的账号。 |

这里的 `import` 只负责让你在当前文件里用短名字。即使写了 `import lombok.Getter;`，如果没有在类或字段上使用 `@Getter`，这一行也不会生成方法。

## 二、这个 JAR 里面到底装了什么？

我打开了本机的 `lombok-1.18.30.jar`。先看和当前课程直接相关的三类文件。

| 作用 | JAR 里实际存在的文件 | 用你这节课来理解 |
| --- | --- | --- |
| 定义可用的注解 | `lombok/Getter.class`、`lombok/Setter.class` | 定义了你能写在类上方的 `@Getter` 和 `@Setter`。 |
| 告诉编译器从哪里开始 | `META-INF/services/javax.annotation.processing.Processor` | 里面记录了处理器的入口。处理器就是编译期间负责读取和处理注解的程序。 |
| 实现生成代码的规则 | `HandleGetter.SCL.lombok`、`HandleSetter.SCL.lombok` | 这些处理程序读取你定义的字段，按规则生成对应的读写方法。 |

**Lombok 的 JAR 里会提前放好你项目的 `getUsername()` 吗？**

它带来的是一套生成方法的规则。具体要生成什么，取决于你写的类。同一个 `@Getter` 遇到不同字段，就会生成不同方法。

| 你在类里声明的字段 | Lombok 根据字段生成的读取方法 | 返回什么 |
| --- | --- | --- |
| `String username` | `String getUsername()` | 当前对象的账号 |
| `String password` | `String getPassword()` | 当前对象的密码 |
| `Integer code` | `Integer getCode()` | 当前对象的业务结果码 |

前两行来自 `UserLoginDTO`。第三行来自 `Result`，它用的 `@Data` 也包含生成读取方法的功能。

> 想看完整内部路径，可以在这个版本的 JAR 里找 `SCL.lombok/lombok/javac/handlers/`。学习业务代码时只需用注解，处理器由编译工具加载。详见 [Lombok 官方的编译过程说明](https://projectlombok.org/contributing/lombok-execution-path)。

## 三、自动生成的代码最后去了哪里？

用我们完成版里的同一个类对照着看。

### 你写的源码　UserLoginDTO.java

```java
// 这个类放在接收请求数据的包里。
package com.sky.dto;

// 引入生成读取方法的注解。
import lombok.Getter;
// 引入生成写入方法的注解。
import lombok.Setter;

// 为账号和密码生成读取方法。
@Getter
// 为账号和密码生成写入方法。
@Setter
public class UserLoginDTO {

    // 用户输入的账号。
    private String username;

    // 用户本次输入的密码。
    private String password;
}
```

### 编译好的文件　UserLoginDTO.class

`.java` 是人写的源代码，`.class` 是编译后供 Java 虚拟机使用的文件。编译时，Lombok 会把方法补到编译器正在处理的类里，磁盘上的 `.java` 文件仍保留上面的简短写法。

我用 JDK 自带的 `javap` 读取了完成版已有的 `sky-pojo/target/classes/com/sky/dto/UserLoginDTO.class`。它能列出编译后的类有哪些方法。下面是实际读到的结果，中文注释是为了方便你认出每一行。这里只展示方法名称和参数等信息，不用复制到源码里。

```text
// 完整类名包括包名和类名。
public class com.sky.dto.UserLoginDTO {
  // ① 创建空对象时使用的默认构造方法。
  public com.sky.dto.UserLoginDTO();
  // ② 读取账号。
  public java.lang.String getUsername();
  // ③ 读取密码。
  public java.lang.String getPassword();
  // ④ 写入账号，调用时传入一个字符串。
  public void setUsername(java.lang.String);
  // ⑤ 写入密码，调用时传入一个字符串。
  public void setPassword(java.lang.String);
}
```

- **①** 这个类没有声明构造方法，Java 编译器为它提供了默认的无参构造方法。
- **②、③** 来自 `@Getter`。括号里没有参数，调用时直接读取。
- **④、⑤** 来自 `@Setter`。括号里的 `java.lang.String` 就是平时写的 `String`，表示调用时要传入一个字符串。

这样就能解释为什么在 `.java` 里找不到 `getUsername()` 的方法体，后面的业务层却能调用它。想看这四个方法展开后怎么写，可以接着读[手写版与 Lombok 版逐行对照](01_Lombok是什么_Getter和Setter帮我写了什么.md)。

## 四、为什么这个项目要用它？不用行不行？

**可以不用。** 只要自己把调用方需要的方法写出来，Java 一样能完成注册和登录。这个项目使用 Lombok 有两个很具体的好处。

### 好处一　同一种写法不用反复写

假设每个字段都需要一个读取方法和一个写入方法。

| 类里有多少个字段 | 全部手写需要几个方法 | 用 Lombok 需要写几个类级注解 |
| --- | --- | --- |
| 2 个 | 4 个 | 2 个 |
| 5 个 | 10 个 | 2 个 |
| 10 个 | 20 个 | 2 个 |

当一个类的主要任务是保存一组数据时，打开文件就能先看到它有哪些字段。比如你能很快看出 `UserLoginDTO` 接收账号和密码，`UserLoginVO` 只返回账号。

### 好处二　改字段时减少重复修改

假设以后要给某个表单加一个 `String nickname` 字段。在这个类已有 `@Getter` 和 `@Setter` 的情况下，Lombok 会一起生成 `getNickname()` 和 `setNickname(...)`。你可以把注意力放在更重要的问题上，例如哪些接口允许填写昵称、哪些地方需要展示昵称。

这些业务决定仍由你来写。以当前项目为例，`getPassword()` 只负责取出输入值。是否允许注册、怎样保存密码、登录时怎样比对，都写在业务代码里。

## 五、除了 Getter 和 Setter，它还能干什么？

你从 S01 到 S02 已经接触到下面这些用法。先认识它们在项目中的位置即可。

| 注解 | 能帮你写什么 | 本项目中的例子 |
| --- | --- | --- |
| [`@Getter`](https://projectlombok.org/features/GetterSetter) | 生成读取字段的方法。 | [UserLoginDTO](../../../../../sky-pojo/src/main/java/com/sky/dto/UserLoginDTO.java) 的 `getUsername()`。 |
| [`@Setter`](https://projectlombok.org/features/GetterSetter) | 生成给字段赋值的方法。 | 同一个类的 `setUsername(...)`。 |
| [`@AllArgsConstructor`](https://projectlombok.org/features/constructor) | 生成接收各字段值的构造方法，创建对象时就能填入数据。 | [User](../../../../../sky-pojo/src/main/java/com/sky/entity/User.java) 可以写成 `new User(username, passwordHash)`。 |
| [`@Data`](https://projectlombok.org/features/Data) | 组合生成读写、比较、转成字符串等常用方法。 | [Result](../../../../../sky-common/src/main/java/com/sky/result/Result.java) 用它处理 `code`、`msg`、`data`。 |
| [`@Slf4j`](https://projectlombok.org/features/log) | 给类生成名为 `log` 的日志字段。 | S01 的 [SkyApplication](../../../../../sky-server/src/main/java/com/sky/SkyApplication.java) 里，你已经用过 `log.info(...)`。 |

### 既然 @Data 功能更多，登录类为什么只写两个注解？

登录请求里有 `password`。`@Data` 还会生成 `toString()`，这个方法默认会把普通字段放进对象的文字描述中。如果以后把整个对象写进日志，就可能连密码也一起写进去。这个类只需要读写，选 `@Getter` 和 `@Setter` 就够了。参见 [Lombok 对 toString 默认行为的说明](https://projectlombok.org/features/ToString)。

### 用 Lombok 要付出什么代价？

有些方法在源码里找不到，读代码时需要认识注解。编译环境也需要能够加载 Lombok。如果某个字段在写入时要执行特殊处理，你还可以自己写那个方法，把具体规则清楚地留在代码里。

## 六、用你这节课的例子记住它

```text
你写的字段       private String username;
你选择的功能     @Getter
Lombok 提供      生成读取方法的规则
编译后得到       public String getUsername()
业务代码调用     userLoginDTO.getUsername()
本次得到的值     "xiaoming"（假设用户输入了这个账号）
```

**字段由你定义，重复的方法由 Lombok 生成，账号的具体值来自用户的输入。**

[读四个方法的手写版](01_Lombok是什么_Getter和Setter帮我写了什么.md) · [回到 UserLoginDTO 第 01 课](../从零开始/01_手写练习逐行精讲_UserLoginDTO.java.md)
