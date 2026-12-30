# 第 06 课 · 手写 SkyApplication.java，后端从哪一行开始启动？

[学习目录](../../../00_学习目录.md) · [上节课 · application.yml](05_手写练习逐行精讲_application.yml.md) · [CQWM 原文件](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/SkyApplication.java) · [S01 完成版](../../../../../sky-server/src/main/java/com/sky/SkyApplication.java)

**这节课只新建一个 Java 文件。** 第 04 课给服务模块引入了 Spring Boot 和内嵌的 Tomcat，第 05 课写了端口 `8080`。这一课把两者接起来。Java 从 `main` 进入程序，方法里的 `SpringApplication.run(...)` 负责启动 Spring Boot 应用。

## 第一步　在 IDEA 里建类

在左侧项目窗口展开 **AI_Skills → 学习仿照cqwm项目 → sky-server → src → main**。上节课建的 `resources` 就在这里。

1. 右键 **main → 新建 → 目录**，输入 `java`。它和 `resources` 是同一级。
2. 右键 **java → 新建 → 包（Package）**，输入 `com.sky`。IDEA 可能把它显示成一项，磁盘上对应 `com` 和 `sky` 两层目录。
3. 右键 **com.sky → 新建 → Java 类（Java Class）**，选择 **类（Class）**，输入 `SkyApplication`。IDEA 会补上 `.java`。

如果菜单里只有「目录」和「文件」，也可以在 `java` 下依次建 `com`、`sky` 两层目录，再在 `sky` 下新建文件 `SkyApplication.java`。

```text
学习仿照cqwm项目/
└── sky-server/
    ├── pom.xml                       第 04 课
    └── src/main/
        ├── java/
        │   └── com/sky/
        │       └── SkyApplication.java  本课新建
        └── resources/
            └── application.yml          第 05 课
```

完整路径如下。

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\SkyApplication.java
```

## 第二步　写完整的启动类

IDEA 如果已经生成 `package com.sky;` 和空类，沿用生成的内容即可。**`import` 全部放在包名下方，五个注解放在类名上方，`main` 写在类的大括号里面。** 同一个包名和类声明各写一次。

下方代码按 CQWM 的包名、导入、注解和调用顺序编写，加上中文注释共 44 行。后文行号以这段代码为准。

```java
// 声明启动类所在的包，目录对应 java/com/sky。
package com.sky;

// 引入 Lombok 的日志注解。
import lombok.extern.slf4j.Slf4j;
// 引入提供 run 方法的 Spring Boot 启动类。
import org.springframework.boot.SpringApplication;
// 引入标记主配置类的注解。
import org.springframework.boot.autoconfigure.SpringBootApplication;
// 引入缓存支持注解。
import org.springframework.cache.annotation.EnableCaching;
// 引入定时任务支持注解。
import org.springframework.scheduling.annotation.EnableScheduling;
// 引入事务管理支持注解。
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * sky-server 的启动入口，Java 启动器调用这个类的 main 方法。
 */
// 让 Spring Boot 读取配置、启用自动配置并扫描组件。
@SpringBootApplication
// 让 Spring 支持用注解管理事务。
@EnableTransactionManagement
// 编译时让 Lombok 为当前类生成日志字段 log。
@Slf4j
// 让 Spring 支持缓存注解。
@EnableCaching
// 让 Spring 支持定时任务注解。
@EnableScheduling
public class SkyApplication {

    /**
     * Java 启动器调用此方法，启动后端并在启动成功后记录日志。
     *
     * @param args 启动器传入的命令行参数，未提供额外参数时是空数组。
     * 方法无返回值。启动过程中未处理的异常会向调用方传播。
     */
    public static void main(String[] args) {
        // 以当前类作为主要配置来源，把启动参数交给 Spring Boot。
        SpringApplication.run(SkyApplication.class, args);
        // 上一行正常返回后，输出启动提示。
        log.info("server started");
    }
}
```

> CQWM 原文件的提示是 `server started`。本机完成版目前写的是 `server started1`。本课沿用 CQWM 原文。引号里的内容只决定日志显示什么，不决定服务器是否启动。

## 第三步　逐段读懂这 44 行

### 第 1～3 行　`package com.sky;`

第 1 行以 `//` 开头，表示单行注释。第 2 行的 `package` 声明这个类属于哪个包。`com.sky` 和文件夹 `com/sky` 对应，末尾的英文分号表示这条声明结束。第 3 行留空，把包声明与下面的导入分开。

为什么把入口放在 `com.sky`？CQWM 的控制器放在 `com.sky.controller`，服务实现放在 `com.sky.service.impl`。按这个项目的默认扫描方式，Spring Boot 从启动类所在的包开始找组件，这些子包都在范围内。

### 第 4～16 行　六条 import 分别给谁用？

`import` 让下方代码可以使用类或注解的短名字。例如第 7 行写过 `import org.springframework.boot.SpringApplication;`，第 40 行就可以直接写 `SpringApplication.run(...)`。第 04 课用 Maven 准备好了库，这里告诉编译器要使用库里的哪个类型。

| 导入行 | 导入的短名字 | 下文用在哪里 |
| --- | --- | --- |
| 5 | `Slf4j` | 第 25 行，生成日志字段。 |
| 7 | `SpringApplication` | 第 40 行，调用 `run` 方法。 |
| 9 | `SpringBootApplication` | 第 21 行，标记主配置类。 |
| 11 | `EnableCaching` | 第 27 行，开启缓存注解支持。 |
| 13 | `EnableScheduling` | 第 29 行，开启定时任务注解支持。 |
| 15 | `EnableTransactionManagement` | 第 23 行，开启事务注解支持。 |

每条导入前面都有一行中文说明。第 16 行空出来，下面开始写自己的类。

### 第 17～30 行　类名上面为什么有五个 @？

第 17～19 行是类的文档注释。`/**` 开始，`*/` 结束。第 20～29 行是五组中文说明和注解。**注解是写给编译工具或框架读取的标记。** 在这里，Lombok 处理 `@Slf4j`，Spring 负责识别其他四个注解。

| 行号和注解 | 起什么作用 | 在 CQWM 中怎么用 |
| --- | --- | --- |
| 21 · `@SpringBootApplication` | 把当前类作为 Spring Boot 应用的配置入口，启用自动配置和组件扫描。 | 结合 Web 依赖准备内嵌服务器，扫描 `com.sky` 及其子包中的组件。 |
| 23 · `@EnableTransactionManagement` | 开启注解驱动的事务管理，让相关数据库操作可以作为一个整体处理。 | [DishServiceImpl.saveWithFlavor](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/impl/DishServiceImpl.java) 用 `@Transactional` 把保存菜品和保存口味放在同一个事务里。 |
| 25 · `@Slf4j` | 编译时让 Lombok 生成名为 `log` 的日志字段。 | 第 42 行通过它打印启动提示。 |
| 27 · `@EnableCaching` | 让 Spring 识别缓存注解，允许符合条件的方法复用缓存中的结果。 | [SetmealController.list](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/user/SetmealController.java) 用 `@Cacheable` 按分类缓存套餐列表。 |
| 29 · `@EnableScheduling` | 让 Spring 能按计划调用标有 `@Scheduled` 的方法。 | [OrderTask.processTimeoutOrder](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/task/OrderTask.java) 定时处理支付超时的订单。 |

本课只写启动类。表里的菜品、套餐和订单代码是参考工程中的使用场景，不需要在这一步添加。开启定时任务支持也不会凭空产生一个订单任务。

第 30 行 `public class SkyApplication {` 声明一个公开的类。`class` 表示“类”，`SkyApplication` 是类名，要和文件名 `SkyApplication.java` 一致。左大括号打开类的范围，第 44 行的右大括号将它关闭。

### 第 31～38 行　把 main 的每个单词拆开

第 31 行留空。第 32～37 行是方法的文档注释。注释里的 `@param args` 用于说明参数，和写在类上方的五个注解用途不同。第 38 行是 Java 17 启动器要找的方法声明。

```text
public static void main(String[] args) {
```

| 写法 | 在这里怎么读 |
| --- | --- |
| `public` | 公开的方法，允许从类的外部调用。 |
| `static` | 方法属于这个类。调用入口时无需先创建一个 `SkyApplication` 对象。 |
| `void` | 这个方法不向调用方返回一个值。 |
| `main` | [Java 17 启动器](https://docs.oracle.com/en/java/javase/17/docs/specs/man/java.html)进入这个程序时调用的方法名。 |
| `( )` | 括号里面声明方法接收的参数。 |
| `String[]` | 字符串数组。`String` 表示一段文字，`[]` 表示可以按顺序存放多段文字。 |
| `args` | 这个数组在方法中的名字。没有额外启动参数时，数组长度为 0。 |
| `{` | 方法体开始。第 43 行的 `}` 结束这个方法。 |

### 第 39～40 行　真正启动 Spring Boot 的是哪一句？

`SpringApplication.run(SkyApplication.class, args);`

先看点号左边，再看括号里面。

| 片段 | 含义 |
| --- | --- |
| `SpringApplication` | Spring Boot 提供的类，第 7 行导入。 |
| `.run(...)` | 调用这个类提供的启动方法。 |
| `SkyApplication.class` | 第一个参数。把我们第 30 行定义的类交给 Spring Boot，说明从哪个类读取主要配置。 |
| `,` | 把两个参数隔开。 |
| `args` | 第二个参数。把第 38 行收到的启动参数继续传下去。 |

**最容易看错的是两个类名。** `SkyApplication` 是我们写的类。`SpringApplication` 是框架提供的类。我们在自己的 `main` 方法里调用框架的 `run` 方法，又把自己的类作为第一个参数传进去。

在这个 Web 项目中，Spring Boot 会读取上一课的 `application.yml`，根据已有依赖准备应用需要的对象，启动内嵌 Tomcat。`server.port` 的值为 `8080`，所以在没有其他设置覆盖它时，Tomcat 就监听这个端口。

[Spring Boot 2.7.3 的 run 方法](https://docs.spring.io/spring-boot/docs/2.7.3/api/org/springframework/boot/SpringApplication.html)会返回应用上下文，也就是 Spring 管理应用对象的容器。这里没有用变量接收它。第 38 行的 `void` 描述的是 `main`，两个方法可以有不同的返回类型。

### 第 41～44 行　谁打印了 server started？

第 41 行是注释。第 42 行的 `log.info("server started");` 分成三部分读。

- `log` 是第 25 行的 `@Slf4j` 让 Lombok 生成的日志字段。
- `info` 是记录普通提示信息的方法。
- `"server started"` 是我们写的字符串，表示“服务已启动”。

只有上一句 `run(...)` 正常返回，程序才会继续到这一行。如果启动时抛出的异常直接离开 `main`，这句提示就不会执行。第 43 行关闭方法，第 44 行关闭整个类。

**为什么 main 执行完了，后端还能继续接收请求？** `run(...)` 正常返回表示启动过程已经完成。内嵌服务器启动后有自己的工作线程，`main` 方法执行到末尾时，服务器仍可继续工作。

## 把前六课连起来

```text
根 pom.xml             组织三个模块，提供公共配置
    ├── sky-common     放共用的返回格式和工具
    ├── sky-pojo       放接收、保存和返回数据的类
    └── sky-server
        ├── pom.xml               引入前两个模块、Spring Boot 和 Web 依赖
        ├── application.yml       约定 HTTP 端口 8080
        └── SkyApplication.java   从 main 调用 SpringApplication.run(...)
```

这是 S01 基础后端的最后一个手写文件。到这里，你已经能把“工程依赖从哪里来、服务用哪个端口、由哪句 Java 代码启动”连成一个完整过程。接下来学习[本地账号密码注册登录](../../../S02_注册登录/md/00_账号密码注册登录.md)。

**[下一课 · 在 sky-pojo 里写 UserLoginDTO，接收账号和密码](../../../S02_注册登录/md/从零开始/01_手写练习逐行精讲_UserLoginDTO.java.md)**

[回到学习目录](../../../00_学习目录.md)
