# 第 04 课 · 后端怎么用上其他模块？

**手写练习请看[第 04 课手写版 · 分五段写 sky-server/pom.xml](04_手写练习逐行精讲_sky-server.pom.xml.md)。**

[学习目录](../../../00_学习目录.md) · [操作首页](../00_新建基础后端.md) · [文件说明](../sky-server/pom.xml.md) · [CQWM 原文件](../../../../../../cwy_java_cqwm/sky-server/pom.xml)

**本课文件**　[`cwy_kehuduan/sky-server/pom.xml`](../../../../../sky-server/pom.xml) 供对照。手写位置为 `AI_Skills/学习仿照cqwm项目/sky-server/pom.xml`。

现在根 POM 里有 `sky-common` 和 `sky-pojo`。这一课加入 `sky-server`。除了让 Maven 知道三个模块要一起构建，还要回答 **谁要使用谁的代码？** 这个关系写在使用方的 `dependencies` 里。

```text
sky-take-out      根 POM 列出三个模块

sky-server ──依赖──→ sky-common    使用公共结果和工具
           └─依赖──→ sky-pojo      使用请求、实体和返回对象
```

## 在 IDEA 里怎么建

右键练习根目录，选 **New → Directory**，输入 `sky-server`。再右键 **sky-server → New → File**，输入 `pom.xml`。先写完前两个 `dependency`，对照上两课的模块名，再写第三方库和打包插件。

## 这一步的完整文件

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <!-- 从上一级目录的 pom.xml 继承本项目的配置。 -->
    <parent>
        <artifactId>sky-take-out</artifactId>
        <groupId>com.sky</groupId>
        <version>1.0-SNAPSHOT</version>
    </parent>
    <modelVersion>4.0.0</modelVersion>

    <!-- 负责启动并接收 HTTP 请求的服务模块。 -->
    <artifactId>sky-server</artifactId>

    <dependencies>
        <!-- 引用本项目的公共模块。 -->
        <dependency>
            <groupId>com.sky</groupId>
            <artifactId>sky-common</artifactId>
            <version>1.0-SNAPSHOT</version>
        </dependency>
        <!-- 引用本项目的数据模型模块。 -->
        <dependency>
            <groupId>com.sky</groupId>
            <artifactId>sky-pojo</artifactId>
            <version>1.0-SNAPSHOT</version>
        </dependency>

        <!-- Spring Boot 的基础启动支持。 -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter</artifactId>
        </dependency>
        <!-- 引入 Spring MVC 和内嵌的 Tomcat，让程序能接收 HTTP 请求。 -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
            <scope>compile</scope>
        </dependency>
        <!-- 编译时根据启动类的 @Slf4j 生成日志字段。 -->
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
        </dependency>
        <!-- 沿用原工程的 Redis 依赖，它也间接带入事务注解所需的 spring-tx。 -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-redis</artifactId>
        </dependency>
        <!-- 保留原工程的缓存支持。 -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-cache</artifactId>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <!-- 打包时把启动类和依赖一起放进可执行的 JAR。 -->
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>
```

## 哪一段让程序可以接收请求

找到 `spring-boot-starter-web`。它会带上 Web 框架和内嵌的 Tomcat。后面运行 Java 的 `main` 方法时，Spring Boot 会启动 Tomcat，监听下一课配置的端口。你不用另外下载和部署 Tomcat。

| 读到这里 | 现在记住什么 |
| --- | --- |
| `parent` | 和另外两个模块一样，继承根 POM 的配置 |
| 前两个 `dependency` | 明确引用 `sky-common` 和 `sky-pojo`，三项坐标要和相应模块一致 |
| `spring-boot-starter`、`spring-boot-starter-web` | 提供启动、日志与 HTTP 请求处理能力 |
| `lombok` | 第 06 课的 `@Slf4j` 需要它生成 `log` 字段 |
| `spring-boot-starter-data-redis`、`spring-boot-starter-cache` | 保留原工程使用的依赖。这里的 Redis 依赖间接带入 `spring-tx`，第 06 课的事务注解来自这个库 |
| `spring-boot-maven-plugin` | 以后打包可执行 JAR 时用到。今天直接从 IDEA 运行启动类 |

**先别把 CQWM 的整个 `dependencies` 段搬过来。** 原工程还引入了 MyBatis、数据库连接池等组件。本阶段没有数据源配置，先用上面的范围把 Web 服务跑通。

## 把第三个模块加入构建

保存子 POM，打开[练习根 POM](../../../../学习仿照cqwm项目/pom.xml)，在 `<module>sky-pojo</module>` 下方加一行 `<module>sky-server</module>`。现在可以和[第 01 课的完整示例](01_父工程怎么找到三个模块_pom.xml.md)核对了。

1. 保存全部文件。右键**根目录**的 `pom.xml`，如果菜单有 **Add as Maven Project（添加为 Maven 项目）**，点它。已经有 Maven 工具窗口时，直接继续下一步。
2. 点 **View → Tool Windows → Maven**，点击刷新或同步按钮。如果列表为空，点 **+** 选择 `E:\客户端开发\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\pom.xml`。
3. 展开 `sky-take-out`，确认能找到 `sky-common`、`sky-pojo` 和 `sky-server`。首次解析可能需要等待依赖下载完成。
4. 在 Maven 窗口展开根工程的 **Lifecycle → validate**，双击 `validate`。看到四个项目均为 `SUCCESS`，说明 Maven 可以读懂四份 POM。这个动作还没有启动服务。
5. 若终端里输入 `mvn` 提示找不到命令，先用上述 Maven 窗口即可。在 **Settings → Build, Execution, Deployment → Build Tools → Maven** 可检查 Maven home path，选择 IDEA 自带的 **Bundled (Maven 3)**。

**动手检查**　根 POM 的 `modules` 用来找到目录，服务模块的 `dependencies` 用来引用别的代码。把这两个位置各指一遍，再去下一课。

[← 第 03 课](03_为什么单独放数据对象_sky-pojo.pom.xml.md) · [第 05 课 · 浏览器应该访问哪个端口？ →](05_浏览器应该访问哪个端口_application.yml.md)
