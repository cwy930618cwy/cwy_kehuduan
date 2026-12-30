# 第 06 课 · 点击运行后谁启动后端？

**手写练习请看[第 06 课手写版 · 逐行读懂 SkyApplication.java](06_手写练习逐行精讲_SkyApplication.java.md)。**

[学习目录](../../../00_学习目录.md) · [操作首页](../00_新建基础后端.md) · [文件说明](../sky-server/src/main/java/com/sky/SkyApplication.java.md) · [CQWM 原文件](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/SkyApplication.java)

**本课文件**　[`cwy_kehuduan/sky-server/src/main/java/com/sky/SkyApplication.java`](../../../../../sky-server/src/main/java/com/sky/SkyApplication.java) 供对照。手写位置为 `AI_Skills/学习仿照cqwm项目/sky-server/src/main/java/com/sky/SkyApplication.java`。

前面五份文件已经告诉 Maven 如何构建工程，也告诉服务器应该用哪个端口。现在补上 Java 真正执行的入口。

**先看方法里的两行。** `SpringApplication.run(...)` 负责启动应用。等它成功返回，才执行 `log.info("server started")`。这就是为什么我们要在控制台找第二行的提示。

## 在 IDEA 里怎么建

1. 展开 **sky-server → src → main**，在 `main` 下面新建 `java` 目录。它和上节课的 `resources` 平级。
2. 右键 **java → New → Package**，输入 `com.sky`。磁盘上对应 `com/sky` 两层文件夹。
3. 右键 **com.sky → New → Java Class**，输入 `SkyApplication`，选择 **Class**。IDEA 会自动补上 `.java`。
4. 确认文件位于 `sky-server/src/main/java/com/sky/SkyApplication.java`。如果 IDEA 已生成包名和空类，把文件内容补成下方的样子，`package` 和类声明各保留一份。

如果没有 **New → Package**，在 Maven 窗口刷新根工程，并确认 `src/main/java` 是源码目录。必要时右键 `java → Mark Directory as → Sources Root`。

## 这一步的完整文件

```java
// 保持 CQWM 的包名，后面的控制器和服务也放在这个包的下级包中。
package com.sky;

// 由 Lombok 在编译时生成日志字段 log。
import lombok.extern.slf4j.Slf4j;
// 提供启动 Spring Boot 应用的 run 方法。
import org.springframework.boot.SpringApplication;
// 声明启动配置，并从启动类所在包开始扫描组件。
import org.springframework.boot.autoconfigure.SpringBootApplication;
// 提供开启缓存注解支持的开关。
import org.springframework.cache.annotation.EnableCaching;
// 提供开启定时任务的开关。
import org.springframework.scheduling.annotation.EnableScheduling;
// 提供开启注解方式的事务管理的开关。
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * sky-server 的启动类。Java 启动器调用下面的 main 方法。
 */
// 启用自动配置和组件扫描。
@SpringBootApplication
// 开启注解方式的事务管理。
@EnableTransactionManagement
// 让 Lombok 为当前类生成 log 字段。
@Slf4j
// 让 Spring 识别缓存注解。
@EnableCaching
// 让 Spring 识别定时任务注解。
@EnableScheduling
public class SkyApplication {

    /**
     * Java 启动器调用此入口，启动应用并在启动成功后记录日志。
     *
     * @param args 由启动器传入的命令行参数，没有额外参数时是空数组。
     * 无输出参数，返回类型为 void。启动失败时异常向外传播。
     */
    public static void main(String[] args) {
        // 传入启动类和命令行参数。方法返回应用上下文，这里无需保存。
        SpringApplication.run(SkyApplication.class, args);
        // run 成功返回后，用生成的 log 输出原工程的启动提示。
        log.info("server started");
    }
}
```

## 点击运行后发生了什么

| 顺序 | 代码 | 谁提供数据，执行后得到什么 |
| --- | --- | --- |
| 1 | `main(String[] args)` | Java 启动器传入参数数组。直接点击运行时，通常没有额外参数。`void` 表示方法不返回值 |
| 2 | `SkyApplication.class` | 告诉 Spring Boot 从这个类读取配置。后续组件放在 `com.sky` 和它的子包中 |
| 3 | `SpringApplication.run(SkyApplication.class, args)` | Spring Boot 创建应用上下文、读取配置并启动内嵌服务器。返回的上下文在此处无需另存 |
| 4 | `log.info("server started")` | Lombok 根据 `@Slf4j` 生成 `log`。这条日志来自你刚才写的最后一行 |

原启动类还启用了事务、缓存和定时任务注解。这些开关让框架能识别以后写的相应方法。现在没有业务方法，不会因为写了开关就自动发起一次数据库查询。

## 真正跑一次

本机测试使用 TencentKona 17.0.18。如果启动时报 `Unable to establish loopback connection` 并出现 `UnixDomainSockets.connect0`，打开[本机启动答疑](../答疑/06_看到404是不是启动失败了.md)，按步骤给这次运行加上临时 JVM 参数。

1. 在 `main` 方法左边点绿色三角，选择 **Run 'SkyApplication.main()'**。如果弹出运行设置，JDK 选择 **17**，类路径使用 **sky-server**，主类是 `com.sky.SkyApplication`。
2. 在下方 **Run** 窗口等待启动完成。忽略时间和进程号，找下面三个片段。第二个片段来自 Spring Boot，最后一个来自你的代码。

```text
Tomcat started on port(s): 8080 (http)
Started SkyApplication
server started
```

3. 先别关程序。在浏览器访问 [http://localhost:8080/](http://localhost:8080/)。打开 **F12 → Network（网络）**，刷新，选中路径 `/` 的请求，看状态码 **404**。还没有处理首页的代码，所以这个结果符合预期。
4. 回到 IDEA，点运行窗口的红色方块停止应用。想试试改端口的效果，可以回到[第 05 课](05_浏览器应该访问哪个端口_application.yml.md)做小实验。

**本阶段完成的标志**　你能从根 POM 找到三个子模块，能从 `sky-server` 启动程序，能在控制台找到监听端口，也能解释为什么浏览器收到 404。

[← 第 05 课](05_浏览器应该访问哪个端口_application.yml.md) · [答疑 · 看到 404 是不是启动失败了？](../答疑/06_看到404是不是启动失败了.md)
