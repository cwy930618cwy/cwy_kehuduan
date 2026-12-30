# 第 01 课答疑 · 逐行读懂 parent，Spring Boot 什么时候下载、放在哪里、有什么用？

[打开手写版 pom.xml](../../../../学习仿照cqwm项目/pom.xml) · [回到第 01 课](../从零开始/01_手写练习逐行精讲_pom.xml.md) · [学习目录](../../../00_学习目录.md)

**这六行告诉 Maven，当前工程要继承 Spring Boot 提供的哪一份配置。** 其中没有安装命令。你电脑上的 Maven 仓库早在 **2026 年 3 月 3 日** 就有 Spring Boot 2.7.3 的文件记录。

先把这两样东西分开，你就能看懂下面的代码。

| 你看到的名字 | 它是什么 | 什么时候用到 |
| --- | --- | --- |
| `spring-boot-starter-parent-2.7.3.pom` | 一份用 XML 写成的父工程配置 | Maven 读取项目时，从中取得依赖和构建插件的配置。 |
| `spring-boot-2.7.3.jar` | 包含编译好的 Java 类的库 | 你运行后端时，里面的 `SpringApplication` 类参与启动程序。 |

## 一、把手写版第 8～13 行逐行读一遍

打开 `AI_Skills\学习仿照cqwm项目\pom.xml`。以下是文件原文，旁边没有课件行号，方便对照。它对应[参考工程根 POM](../../../../../../cwy_java_cqwm/pom.xml)的第 6～10 行，手写版多了一行中文说明。

```xml
    <!-- 从 Spring Boot 父工程继承依赖和构建插件的版本配置。 -->
    <parent>
        <artifactId>spring-boot-starter-parent</artifactId>
        <groupId>org.springframework.boot</groupId>
        <version>2.7.3</version>
    </parent>
```

### 第 8 行　`<!-- 从 Spring Boot 父工程继承依赖和构建插件的版本配置。 -->`

`<!--` 和 `-->` 围起来的是注释。这句话写给人看。先把里面的四个词拆开。

| 词 | 在这个项目里具体指什么 |
| --- | --- |
| 父工程 | 别人已经写好、供其他工程沿用配置的一份 POM。这里指 `spring-boot-starter-parent`。 |
| 继承 | Maven 读取我们的 POM 时，也去读它的父 POM，按规则把配置合起来。原来的文件仍各自保留。 |
| 依赖 | 写代码或运行程序要用的库。比如服务模块用 `spring-boot-starter-web` 引入处理网页请求需要的一组库。 |
| 构建插件 | Maven 在构建项目时调用的工具。比如 `spring-boot-maven-plugin` 可以把应用和依赖整理成可执行的 JAR。 |

**为什么要继承？** 看[完成版 sky-server/pom.xml](../../../../../sky-server/pom.xml) 第 35～40 行，Web 依赖只写了组名、构件名和使用范围，省略了版本。它能选到 `2.7.3`，是因为上层已经管理了这个依赖的版本。

记住“约定版本”和“选用功能”的区别。父工程可以提前约定 Web 依赖的版本。等 `sky-server` 在自己的 `dependencies` 中声明要用 Web，Maven 才会按这条声明把相应的库引进来。**只有眼前的六行，还不能启动 Web 服务。**

### 第 9 行　`<parent>`

`parent` 是“父级”的意思。尖括号把它标成开始标签。读到这里，可以在心里问一句：“我这份工程要继承谁的配置？”

接下来三行共同回答这个问题。它们向右缩进一层，都是 `parent` 的内容。这是 Maven 配置之间的继承关系，和 Java 类里的 `extends` 分属两个层面。

### 第 10 行　`<artifactId>spring-boot-starter-parent</artifactId>`

`artifact` 在 Maven 里常译为“构件”，可以是一份 POM，也可以是一个 JAR。`Id` 表示标识。`artifactId` 用来指出“这个组里，我要找的具体是哪一项”。

中间的 `spring-boot-starter-parent` 是**一个完整名字**。你问的 `spring-boot-` 就是这个名字的前半段。把单词拆开可以帮助记忆，Maven 查找文件时使用整个名字。

| 片段 | 怎么理解 |
| --- | --- |
| `spring` | Spring 是 Java 开发框架，可以帮应用创建和管理对象、把需要一起工作的对象连接起来。 |
| `boot` | 在计算机里有“引导、启动”的意思。Spring Boot 基于 Spring，提供默认配置，让应用更容易启动。 |
| `-` | 名字中的连字符，方便把几个英文单词连成一个名字。在 `spring-boot-` 之后还可以接不同的名称。 |
| `starter` | 有“入门、起步”的意思。Spring Boot 常用这个词给一组配好的依赖命名，例如 `spring-boot-starter-web`。 |
| `parent` | 这里完整名字以 `parent` 结尾，发布的是给项目继承的父 POM。 |

**为什么 `parent` 出现了两次？** 第 9 行的 `<parent>` 是 Maven 规定的标签，告诉它“我要指定父工程”。第 10 行名字末尾的 `-parent` 是 Spring Boot 给这份文件取的名字的一部分。决定继承关系的是外面的标签。

同一个项目前缀还会出现在其他文件名里。遇到 `spring-boot-` 时，继续往后读，就能分辨它是父配置、Web 依赖还是打包插件。[Spring Boot 2.7.3 的起步依赖说明](https://docs.spring.io/spring-boot/docs/2.7.3/reference/html/using.html)列出了这些常见名称。

### 第 11 行　`<groupId>org.springframework.boot</groupId>`

`group` 是“组”。同一个组里可以发布多个构件。第 10 行说“我要找 `spring-boot-starter-parent`”，这一行再补上“到 `org.springframework.boot` 这个组里找”。

Maven 在本地仓库中按组名分目录，每个点号都对应一层目录分隔符。这是你等会儿能在电脑里找到文件的关键。

```text
POM 中的组名     org.springframework.boot
仓库中的目录     org\springframework\boot
```

第 10、11 行放在一起看。知道构件名以后，还要知道去哪个组找。这里的组名由 Spring Boot 项目提供，原样保留。我们自己工程的组名 `com.sky` 要等到第 16 行才出现。

### 第 12 行　`<version>2.7.3</version>`

同一个构件可以有多个版本。`2.7.3` 指定我们要继承的父 POM 版本，这个值沿用了 CQWM 根 POM 第 9 行。你在 IDEA 里选的 `kona-17` 决定使用哪个 JDK，两处数字表示不同的东西。

现在信息全了。Maven 常把三个值按“组名、构件名、版本号”排列，用冒号隔开，叫作一组**坐标**。所以虽然文件先写第 10 行，再写第 11 行，念坐标时通常先读第 11 行。

```text
第 11 行 groupId       org.springframework.boot
第 10 行 artifactId    spring-boot-starter-parent
第 12 行 version       2.7.3

合起来   org.springframework.boot:spring-boot-starter-parent:2.7.3
```

### 第 13 行　`</parent>`

`/` 表示结束。它与第 9 行的 `<parent>` 配对，告诉 Maven“父工程的信息到这里已经写完”。往下读到第 16、17、20 行时，包住这些字段的是 `project`，因此它们开始描述自己的工程。

| 读到的三项 | 在描述谁？ |
| --- | --- |
| 第 11、10、12 行 · `org.springframework.boot:spring-boot-starter-parent:2.7.3` | 我们要继承的父 POM。 |
| 第 16、17、20 行 · `com.sky:sky-take-out:1.0-SNAPSHOT` | 我们正在手写的根工程，以后 `sky-server` 又会继承它。 |

## 二、Spring Boot 什么时候装的？为什么我没点过安装？

**这个项目通过 Maven 使用 Spring Boot。** 你只需要在 POM 中写明要继承的配置和需要的库。IDEA 导入或刷新 Maven 工程、Maven 构建项目时，都可能需要这些文件。通常本地已有对应版本就能复用，缺少时才需要从配置的远程仓库获取。

你没有单独运行 Spring Boot 安装程序也很正常。可选的 Spring Boot 命令行工具有自己的安装方式，我们这个项目走的是 [Spring Boot 2.7.3 官方文档中的 Maven 用法](https://docs.spring.io/spring-boot/docs/2.7.3/reference/html/getting-started.html)。

### 这台电脑上能查到什么时间？

下面是本机 Maven 仓库里的文件记录，按北京时间列出。日期都是 **2026 年 3 月 3 日**。

| 时间 | 本地文件 | 文件的用途 |
| --- | --- | --- |
| 20:26:52 | `spring-boot-starter-parent-2.7.3.pom` | 第 9～13 行选中的父配置。 |
| 20:26:52 | `spring-boot-dependencies-2.7.3.pom` | 上面那份父配置又继承了它，里面列着许多库和插件的版本。 |
| 20:27:00 | `spring-boot-2.7.3.jar` | 包含启动程序用到的 `SpringApplication` 类。 |
| 20:27:00 | `spring-boot-autoconfigure-2.7.3.jar` | 包含 `@SpringBootApplication` 注解及自动配置相关的类。 |
| 20:27:48 | `spring-boot-starter-web-2.7.3.jar` | 对应服务模块声明的 Web 起步依赖，具体引入哪些库由配套的 POM 描述。 |
| 20:27:52 | `spring-boot-maven-plugin-2.7.3.jar` | Maven 构建时可以使用的 Spring Boot 插件。 |

这些时间来自本机文件的创建时间和同目录下的 `_remote.repositories` 记录，仓库标识为 `central`。它们早于本次练习。这些记录没有写明当时打开的是哪个工程、谁点了什么按钮，也不能证明那就是这台电脑第一次使用 Spring Boot 的时间。

**为什么不同项目能共用它？** 这个 Maven 本地仓库存放在你的 Windows 用户目录下。使用同一仓库的项目如果需要相同版本，就可以复用已经保存的文件。[Maven 的仓库说明](https://maven.apache.org/guides/introduction/introduction-to-repositories.html)介绍了本地仓库和远程仓库各自的用途。

## 三、在电脑的哪个位置？怎样从这三行找到文件？

按 **Win + E** 打开文件资源管理器，按 **Ctrl + L** 选中地址栏。粘贴下面这行，按回车就能看到本机的 Spring Boot 相关目录。

```text
%USERPROFILE%\.m2\repository\org\springframework\boot
```

`%USERPROFILE%` 表示当前 Windows 用户的个人文件夹。`.m2\repository` 是这台电脑使用的 Maven 本地仓库。即使你的 Java 项目在 E 盘，共用的库也可以放在 C 盘的用户目录下。

### 找第 10 行选中的父 POM

继续进入 `spring-boot-starter-parent → 2.7.3`。把第 10～12 行的值依次放进路径，结果如下。

```text
.m2\repository\
└── org\springframework\boot\          第 11 行的 groupId，点号换成目录分隔符
    └── spring-boot-starter-parent\    第 10 行的 artifactId
        └── 2.7.3\                     第 12 行的 version
            └── spring-boot-starter-parent-2.7.3.pom
```

最后这个文件就是 Maven 读取的父 POM。它在仓库里沿用“构件名-版本号.pom”的命名方式。可以用 IDEA 的 **文件 → 打开** 或记事本阅读它。它的内容也是 XML，无需修改仓库中的文件。

### 找真正包含启动代码的 JAR

从上面的 `boot` 目录进入 `spring-boot → 2.7.3`。里面有另一个文件。

```text
%USERPROFILE%\.m2\repository\org\springframework\boot\spring-boot\2.7.3\spring-boot-2.7.3.jar
```

JAR 是装着 Java 类和资源的归档文件。本机这个 JAR 中的文件  `org/springframework/boot/SpringApplication.class` 正好对应完成版 [SkyApplication.java](../../../../../sky-server/src/main/java/com/sky/SkyApplication.java) 第 7 行导入的 `org.springframework.boot.SpringApplication`。这就把你写的 Java 类名和磁盘上的实际文件连起来了。

## 四、这几份 Spring Boot 文件到底帮项目干了什么？

### 先看构建时，为什么有些版本可以省略

下面的箭头都读作“继承右边那份 POM 的配置”。前两份是我们工程里的文件，后两份放在 Maven 本地仓库里。

```text
sky-server  →  sky-take-out  →  spring-boot-starter-parent  →  spring-boot-dependencies
  服务模块        根工程                2.7.3                          2.7.3
```

沿着这个关系读，可以在本机的 2.7.3 文件里找到两个具体答案。

| 完成版 `sky-server/pom.xml` 写了什么？ | 省略掉的配置从哪里来？ |
| --- | --- |
| 第 38 行选用 `spring-boot-starter-web`，没有单独填版本 | `spring-boot-dependencies-2.7.3.pom` 第 2030～2031 行为它约定了 `2.7.3`。 |
| 第 63 行声明 `spring-boot-maven-plugin` | `spring-boot-dependencies-2.7.3.pom` 第 2855～2856 行管理插件版本。`spring-boot-starter-parent-2.7.3.pom` 第 162～167 行配置了 `repackage`，让插件在打包时把应用和所需库整理成可执行 JAR。 |

这就是第 8 行注释中“继承依赖和构建插件的版本配置”在真实文件里的意思。[Spring Boot 2.7.3 的 Maven 插件文档](https://docs.spring.io/spring-boot/docs/2.7.3/maven-plugin/reference/htmlsingle/)里有父 POM 和打包配置的说明。

### 再看运行时，为什么点击绿色三角形就能启动后端

回忆你已经启动过的完成版。这里面有两个动作发生在不同时间。

1. **准备库。** [服务模块的 POM](../../../../../sky-server/pom.xml) 第 33 行声明了基础起步依赖，第 38 行又声明了 Web 起步依赖。Maven 根据这些依赖及其各自的 POM 找到核心库、自动配置库、Spring MVC 和内嵌 Tomcat 等文件。IDEA 由此知道运行时可以到哪里找这些类。
2. **执行代码。** [启动类](../../../../../sky-server/src/main/java/com/sky/SkyApplication.java) 第 21 行的 `@SpringBootApplication` 开启了自动配置。Java 进入 `main` 后，第 40 行调用下面这个方法。

```java
// 启动当前应用。第一个参数告诉 Spring Boot 从哪个类开始，第二个参数传入启动时收到的命令行参数。
SpringApplication.run(SkyApplication.class, args);
```

运行到这里，Spring Boot 会结合已引入的库和配置来创建应用需要的对象。这个工程引入了 Web 功能和内嵌 Tomcat，因此会启动 Web 服务器。[application.yml](../../../../../sky-server/src/main/resources/application.yml) 配置了 `8080` 端口，所以你之前才会看到 `Tomcat started on port(s): 8080`。

**如果手写版现在只有根 POM，为什么还不能像完成版一样运行？** 这六行已经选好了父配置，但手写版第 24 行还是注释。等写到 `sky-server`，再由它声明 Web 依赖、提供 Java 启动类，才会有上面这段能实际执行的程序。

[接着读第 15～20 行 · 三个子模块怎么认出父工程？](01_第15至20行_三个子模块怎么认出父工程.md) · [回顾 XML、POM 和 Maven 的区别](01_XML和POM是什么_这个Java项目为什么用Maven.md)
