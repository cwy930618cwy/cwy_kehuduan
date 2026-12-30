# 第 04 课 · 手写 sky-server，后端怎么用上前两个模块？

[学习目录](../../../00_学习目录.md) · [上节课 · sky-pojo](03_手写练习逐行精讲_sky-pojo.pom.xml.md) · [S01 完成版](../../../../../sky-server/pom.xml) · [CQWM 原文件](../../../../../../cwy_java_cqwm/sky-server/pom.xml)

**这一课先写 `sky-server/pom.xml`，再回到手写根 `pom.xml` 登记三个模块。** 最重要的是分清两个位置。根文件的 `modules` 列出哪些目录一起构建，服务模块的 `dependencies` 列出它要使用哪些代码。

回想员工登录时的 `Result<EmployeeLoginVO>`。外面的 `Result` 来自公共模块，里面的 `EmployeeLoginVO` 来自数据模型模块。要同时用这两个类，负责处理登录请求的服务模块就要引用它们所在的模块。

```text
sky-server ──→ sky-common    以后使用 Result 等公共类
           └─→ sky-pojo      以后使用 EmployeeLoginVO 等数据类
```

## 第一步　在手写目录里建第三个模块

在 IDEA 左侧按 **Alt + 1** 打开项目窗口，找到 `AI_Skills → 学习仿照cqwm项目`。

1. 右键 **学习仿照cqwm项目 → 新建 → 目录**，输入 `sky-server`。
2. 右键新建的 **sky-server → 新建 → 文件**，输入 `pom.xml`。

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\
├── pom.xml               最后回到这里，补全 modules
├── sky-common\
│   └── pom.xml           保留上节课的内容
├── sky-pojo\
│   └── pom.xml           保留上节课的内容
└── sky-server\
    └── pom.xml           这次先写这一份
```

## 第二步　分五段写 sky-server/pom.xml

下面五段按顺序写在**同一个新文件**里，行号对应 [S01 完成版的 67 行](../../../../../sky-server/pom.xml)。第 16 行只打开一次 `<dependencies>`，一直写到第 56 行再关闭。每组 `<dependency>` 表示清单里的一项。

### 第一段 · 第 1～15 行　父工程是谁？我自己叫什么？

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
```

- **第 1～4 行**和前两个模块一样，声明 XML 格式，打开 `project`。
- **第 5～10 行**指定直接父工程。三个子模块都继承 `com.sky:sky-take-out:1.0-SNAPSHOT`，所以 `parent` 里面的三个值都保持不变。
- **第 11 行**指定 Maven 的项目模型版本 `4.0.0`。
- **第 13～14 行**写当前模块的职责和名称。这里已经在 `</parent>` 外面，因此填 `sky-server`。它沿用父工程的组名和版本，完整坐标是 `com.sky:sky-server:1.0-SNAPSHOT`。

### 第二段 · 第 16～29 行　引入自己写的两个模块

```xml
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
```

**这是本课最重要的一段。** 第 16 行的 `dependencies` 直接放在 `project` 下面。它表示“当前服务模块需要下面这些依赖”。先写第一项，第二项只需要换成另一个模块的构件名。

| 读哪个字段 | 第 17～22 行 | 第 23～28 行 | 值从哪里来 |
| --- | --- | --- | --- |
| `groupId` | `com.sky` | `com.sky` | 两个模块都沿用根工程的组名。 |
| `artifactId` | `sky-common` | `sky-pojo` | 各自 POM 中写在 `</parent>` 后面的模块名。 |
| `version` | `1.0-SNAPSHOT` | `1.0-SNAPSHOT` | 两个模块都沿用根工程的版本。 |

**为什么模块自己可以省略版本，这里引用它时又写了一次？** 模块自己的 `version` 可以从 `parent` 继承。这里的 `dependency → version` 回答的是“我要使用对方的哪一个版本”。本项目没有在根 POM 的 `dependencyManagement` 里为这两个本地模块约定依赖版本，所以 CQWM 在引用处明确写出了它们。

第 28 行的 `</dependency>` 只结束对 `sky-pojo` 的引用。外层清单留着，接下来再加五项。

### 第三段 · 第 30～40 行　让服务具备启动和处理 HTTP 请求的能力

```xml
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
```

**第 30～34 行。** `spring-boot-starter` 带来 Spring Boot 的基础库、自动配置和日志支持。第 06 课启动类要用的 `SpringApplication` 就在其引入的核心库中。

**第 35～40 行。** `spring-boot-starter-web` 引入 Spring MVC 和内嵌 Tomcat。Tomcat 负责接收浏览器发来的 HTTP 请求，Spring MVC 负责把请求交给匹配的控制器方法。以后写 `GET /user/shop/status` 时就会用到它们。

| 第 39 行的写法 | 怎么理解 |
| --- | --- |
| `scope` | 依赖的使用范围。 |
| `compile` | 这个库在编译时可用，运行时也可用。它是 Maven 的默认依赖范围，这里沿用 CQWM 显式写出的形式。 |

Web 起步依赖本身也会引入基础起步依赖。CQWM 的服务模块显式列出了两项，这里保留原来的写法。同一份库不会因此启动两次。

### 第四段 · 第 41～57 行　引入 Lombok、Redis 和缓存支持

```xml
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
```

| 行号 | 哪一项 | 对应第 06 课的什么内容 |
| --- | --- | --- |
| 41～45 | `lombok` | 编译时处理 `@Slf4j`，让启动类能使用 `log.info(...)`。版本 `1.18.30` 由根工程管理。 |
| 46～50 | `spring-boot-starter-data-redis` | 提供访问 Redis 的支持。它也经由 `spring-data-redis` 引入 `spring-tx`，启动类的 `@EnableTransactionManagement` 来自这个库。 |
| 51～55 | `spring-boot-starter-cache` | 提供 Spring Boot 的缓存支持，配合启动类里的 `@EnableCaching`。 |
| 56 | `</dependencies>` | 到这里，两个本地模块和五个外部依赖全部写完。 |

**现在要启动 Redis 吗？** 这一阶段没有读写 Redis 的业务代码。本课只写依赖声明，后面讲店铺营业状态时才会用到 Redis 里的数据。

**为什么这一段和上一段没有写 `<version>`？** Spring Boot 的起步依赖由继承来的 Spring Boot 2.7.3 配置管理版本。Lombok 则由我们自己的根 POM 指定版本。可以回看[第 01 课的 Lombok 版本讲解](../答疑/01_第27至41行_Lombok版本怎么传给子模块.md)。

### 第五段 · 第 58～67 行　写 Maven 打包插件，结束整个文件

```xml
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

- **第 58～59 行**打开构建配置 `build` 和插件清单 `plugins`。`build` 和前面的 `dependencies` 并列，都直接放在 `project` 里面。
- **第 60～64 行**选择一个构建插件。`spring-boot-maven-plugin` 可以把应用类和所需的库放进可执行 JAR。它在这里承担的是打包工作，所以写进 `plugin`。
- **第 65～67 行**依次结束插件清单、构建配置和项目描述。子模块的文件到这里写完。

原始 CQWM 服务模块还用到了数据库、分页、文件处理等库。本课按 S01 完成版保留上述依赖，后面用到其他功能时再引入相应配置。

## 第三步　回到根 pom.xml，一次登记三个模块

切回[手写根 pom.xml](../../../../学习仿照cqwm项目/pom.xml)，找到 `<modules>` 和 `</modules>`。如果中间仍是“第一次练习在这里添加 sky-common”的提示注释，把这句注释替换成下面三条 `module` 记录。已有的记录保留一份，只补缺少的项。

```xml
    <!-- Maven 从这里进入三个子目录，分别读取各自的 pom.xml。 -->
    <modules>
        <module>sky-common</module>
        <module>sky-pojo</module>
        <module>sky-server</module>
    </modules>
```

最后把三个位置连起来读。它们会反复出现相同的名字，但用途各不相同。

| 位置 | 这句话怎么读？ |
| --- | --- |
| 根 POM 的 `<module>sky-server</module>` | 把 `sky-server` 这个目录里的模块放进本次构建。 |
| 服务模块的 `<parent>` | 我从 `sky-take-out` 继承公共配置。 |
| 服务模块中的两条本地 `<dependency>` | 我需要使用 `sky-common` 和 `sky-pojo` 的代码。 |

本课写到这里就够了。下一课在 `sky-server/src/main/resources/application.yml` 中写服务端口，讲清楚之前浏览器访问的 `8080` 从哪里来。

[第 05 课手写版 · application.yml 里的 8080 从哪里来？](05_手写练习逐行精讲_application.yml.md)
