# 第 01 课 · 手写项目的 pom.xml，逐行读懂这 42 行

[学习目录](../../../00_学习目录.md) · [打开手写版 pom.xml](../../../../学习仿照cqwm项目/pom.xml) · [对照 CQWM 原文件](../../../../../../cwy_java_cqwm/pom.xml)

**这次只读这一份文件。** 在 IDEA 左侧依次展开 `AI_Skills → 学习仿照cqwm项目 → pom.xml`。你刚才启动后端用的是另一份完成版，两份文件同名，内容有区别。

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\pom.xml
```

你刚才点绿色三角形时，Java 从 `SkyApplication.main` 开始执行。现在打开的 `pom.xml` 在更早的时候就派上了用场。IDEA 导入 Maven 工程时会读取它，Maven 据此知道工程叫什么、应当一起构建哪些模块、要用哪些版本的库。

POM 是 **Project Object Model** 的缩写，中文叫“项目对象模型”。可以把它理解成 Maven 对一个工程的描述。文件名末尾的 `.xml` 说明这份描述采用 XML 语法。

| 对照行号 | 先带着这个问题读 |
| --- | --- |
| 1–7 | 尖括号、引号和第一行的 `1.0` 各表示什么？ |
| 8–14 | 我们从哪个工程继承配置？ |
| 15–21 | 为什么 IDEA 显示 `cwy_kehuduan [sky-take-out]`？ |
| 22–26 | 已经写了 `sky-common`，为什么还没有子模块？ |
| 27–31 | 为什么单独写一行 `1.18.30`？ |
| 32–42 | `${lombok}` 从哪取值？最后四个结束标签分别关掉什么？ |

> 下文左边的数字和竖线用于对照 IDEA 行号。竖线右边是文件原文。遇到相同的标签，先往上找包住它的那一层，弄清它在描述谁。

## 第 1～7 行　Maven 怎样读懂这份 XML？

想把每个符号拆开读，可以先看[第 01 课答疑 · pom.xml 前六行逐个符号讲解](../答疑/01_pom.xml前六行逐个符号讲解.md)。里面有去掉行号的原文，也解释了 `xmlns`、`xsi` 和第 4 行的两个地址。

```text
 1 │<?xml version="1.0" encoding="UTF-8"?>
 2 │<project xmlns="http://maven.apache.org/POM/4.0.0"
 3 │         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
 4 │         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
 5 │    <!-- 当前 POM 使用的模型版本。 -->
 6 │    <modelVersion>4.0.0</modelVersion>
 7 │
```

**第 1 行　声明文件格式和文字编码**

读这一行时，从左到右分成三部分。

| 原文 | 怎样理解 |
| --- | --- |
| `<?xml` 和 `?>` | 两端合起来标出 XML 声明的范围。声明到这一行就结束了。 |
| `version="1.0"` | 读取工具按 XML 1.0 的语法理解这份文件。这个数字讲的是 XML。 |
| `encoding="UTF-8"` | 读取工具按 UTF-8 编码把文件里的字节读成文字。第 5 行的中文注释也用这套编码保存。 |

这里的等号把名称和取值连起来。比如 `encoding` 是名称，英文双引号里的 `UTF-8` 是值。这一行的编码只针对这份 XML 文件。

**第 2 行　用 `<project` 开始描述整个工程**

`project` 是“项目”。它是这份 XML 最外层的元素，里面会放父工程、自己的名字、子模块列表和依赖配置。和它配对的是最后一行的 `</project>`。

`xmlns` 用来声明默认命名空间。可以这样读这部分：“下面的 `project`、`parent` 等标签，采用 Maven POM 这套词汇。” 引号里的网址形式的字符串用来标识这套词汇。这里没有指定项目要访问的服务器。

仔细看行尾，只有一个双引号。这个开始标签还没写完，接着读第 3、4 行。

**第 3 行　给下一行准备一个短名字 `xsi`**

把 `xmlns:xsi` 拆成 `xmlns`、冒号和 `xsi`。这行给右边那串很长的 XML Schema 实例命名空间取了一个短前缀 `xsi`。第 4 行开头的 `xsi:` 就是在使用这个前缀。

这行与上一行的 `xmlns` 对齐，因为它们都在给同一个 `project` 开始标签补充信息。写在标签内部、形如 `名称="值"` 的内容叫**属性**。

**第 4 行　给编辑器一个查找 XML 结构说明的提示**

`schemaLocation` 可以读成“结构说明文件的位置”。引号里有两个部分，中间用空格分开。

- 前半段 `http://maven.apache.org/POM/4.0.0` 和第 2 行一致，表示这份说明对应哪一套标签。
- 后半段 `http://maven.apache.org/xsd/maven-4.0.0.xsd` 指向 XSD 文件。XSD 描述哪些标签可以出现、能放在哪一层，编辑器可以据此提供提示。

最右边的 `>` 才结束第 2 行开始的那个**开始标签**。把第 2～4 行放在一起看，只有一个 `project`，接下来才是它里面的内容。

**第 5 行　认识第一条中文注释**

`<!--` 是注释的开头，`-->` 是注释的结尾。中间的文字给人看，Maven 不会把它当作项目配置。记住这两个符号，读到第 24 行时会用到。

**第 6 行　指定 Maven 项目模型版本**

这是文件里第一个在一行内写完整的普通元素。以后看到同样的写法，都可以按这三段读。

| 开始标签 | 中间的值 | 结束标签 |
| --- | --- | --- |
| `<modelVersion>` | `4.0.0` | `</modelVersion>` |
| 接下来要说模型版本 | 版本取 4.0.0 | 模型版本写完了，斜杠表示结束 |

`modelVersion` 中的 `model` 指 Maven 用来描述工程的数据模型。这里沿用 CQWM 的 `4.0.0`。你在 IDEA 选了 JDK 17，这一行依然写 `4.0.0`。它也不能用来判断电脑安装的 Maven 程序版本。

**第 7 行　空行**

这里把“文件格式”与下方的“父工程信息”隔开。去掉这行不改变项目含义。真正决定层级的是标签如何包在一起，缩进和空行帮助人看清层级。

## 第 8～14 行　这份工程从谁那里继承配置？

想知道 `spring-boot-starter-parent` 的每一段是什么意思，或想在电脑上找到对应文件，可以看[第 8～13 行答疑 · Spring Boot 是什么时候下载的？](../答疑/01_逐行读懂parent_SpringBoot什么时候下载到哪里.md)

```text
 8 │    <!-- 从 Spring Boot 父工程继承依赖和构建插件的版本配置。 -->
 9 │    <parent>
10 │        <artifactId>spring-boot-starter-parent</artifactId>
11 │        <groupId>org.springframework.boot</groupId>
12 │        <version>2.7.3</version>
13 │    </parent>
14 │
```

**第 8 行　注释里的“继承”具体指什么？**

父工程可以提前写好一些公共配置，当前工程可以沿用。这里有两个容易混淆的词。

- **依赖**是项目要用的库。例如 `sky-server` 用 `spring-boot-starter-web` 接收网页请求。
- **构建插件**是 Maven 在构建过程中调用的工具。例如 `spring-boot-maven-plugin` 可以把应用和依赖打进可执行的 JAR 文件。

这两项都能在 [CQWM 的 sky-server/pom.xml](../../../../../../cwy_java_cqwm/sky-server/pom.xml) 中找到。父工程提供版本等配置，具体模块再声明自己要用哪些库或插件。

**第 9 行　打开 `<parent>`**

`parent` 意思是“父工程”。从这一行到第 13 行，Maven 在读同一个问题的答案：“当前这份 POM 要从哪一份 POM 继承配置？”

下面三行都比第 9 行多缩进了一层。所以接下来的名称、组名和版本都描述这个父工程。

**第 10 行　父工程叫什么？**

`artifactId` 用来标识某个组里的一个具体项目或构件。这里的完整名字是 `spring-boot-starter-parent`。末尾的 `parent` 也提示你，这份 POM 专门给其他工程继承。

这个名字由 Spring Boot 项目定义。它和后面第 17 行的 `sky-take-out` 描述的是两个不同的工程。

**第 11 行　去哪个组里找它？**

`groupId` 是组标识，值为 `org.springframework.boot`。同一组下面可以有很多个项目，例如上面的父工程和 `spring-boot-starter-web`。第 11 行指定组，第 10 行指定组里的哪一个项目。

**第 12 行　选这个父工程的哪一个版本？**

`2.7.3` 是 CQWM 选用的 Spring Boot 父工程版本。把第 11、10、12 行按 Maven 常用的“组名、构件名、版本号”顺序连起来，就得到一组**坐标**。

```text
org.springframework.boot:spring-boot-starter-parent:2.7.3
```

坐标就是 Maven 用来标明“具体是哪一个、哪一版”的一组值。冒号只是把三项写在一行时的分隔符，原文件里仍然按三个标签写。你刚才在完成版启动日志里看到的 `Spring Boot (v2.7.3)`，和这里选用的版本一致。

**第 13 行　用 `</parent>` 结束父工程信息**

从这里开始，已经离开第 9 行的 `parent`，回到了最外层的 `project`。如果你只想知道第 16 行的 `com.sky` 到底属于谁，先找到这个结束标签。

**第 14 行　空行**

上面讲“我继承谁”，下面讲“我自己是谁”。把两组配置隔开，下次抄子模块的父工程坐标时就容易找对位置。

## 第 15～21 行　这份手写工程自己叫什么？

想对照子模块看这六行怎么用，可以先读[第 15～20 行答疑 · 三个子模块怎么认出父工程？](../答疑/01_第15至20行_三个子模块怎么认出父工程.md)

```text
15 │    <!-- 三个子模块通过组名、项目名和版本号找到这份父 POM。 -->
16 │    <groupId>com.sky</groupId>
17 │    <artifactId>sky-take-out</artifactId>
18 │    <!-- 根工程负责组织模块，自己不生成业务 JAR。 -->
19 │    <packaging>pom</packaging>
20 │    <version>1.0-SNAPSHOT</version>
21 │
```

**第 15 行　刚才还在找父工程，怎么自己又成了父工程？**

先选一个观察位置。站在 `sky-take-out` 的位置向上看，它继承 Spring Boot 的配置。等以后写到 `sky-common`，站在 `sky-common` 的位置向上看，它要继承的就是我们现在读的 `sky-take-out`。

```text
spring-boot-starter-parent          第 9～13 行选中的父工程
└── sky-take-out                    正在读的这份手写 POM
    ├── sky-common                  公共代码
    ├── sky-pojo                    数据对象
    └── sky-server                  启动类、接口和业务代码
```

这张图展示 CQWM 的继承关系。手写目录目前只有根 `pom.xml`，下面三个模块是接下来要学的内容。第 15 行的注释描述的是它们将来怎样引用这份 POM。

**第 16 行　当前工程属于 `com.sky` 这个组**

这一行直接写在 `project` 里面。第 11 行说 Spring Boot 父工程属于 `org.springframework.boot`，这一行说我们自己的工程属于 `com.sky`。

你在启动类里也见过 `package com.sky`。CQWM 两处采用相同的拼写。POM 里的 `groupId` 参与标识 Maven 构件，Java 文件里的 `package` 用来组织类。Maven 不会根据这个 `groupId` 自动创建 Java 包。

**第 17 行　当前工程的构件名是 `sky-take-out`**

打开完成版时，你在 IDEA 左边看到过 `cwy_kehuduan [sky-take-out]`。这两个名字各有来源。

| 在哪里看到 | 名字从哪里来 |
| --- | --- |
| 完成版目录 `cwy_kehuduan` | 硬盘上的文件夹名 |
| 手写练习目录 `学习仿照cqwm项目` | 另一份工程所在的文件夹名 |
| Maven 窗口里的 `sky-take-out` | 两份根 POM 都沿用了 CQWM 的 `artifactId` |

所以要区分正在读哪一份 `pom.xml`，看它所在的目录最直接。第 17 行保持 CQWM 原名，后面子模块的 `parent` 也要用这个名字。

**第 18 行　“自己不生成业务 JAR”是什么意思？**

JAR 是把 Java 编译得到的类和资源等文件放在一起的一种文件格式。你刚才运行的 `SkyApplication.java` 位于完成版的 `sky-server` 模块。根工程负责组织模块、提供共同配置，生成后端应用包的工作放在服务模块里。

**第 19 行　用 `packaging` 指定根工程的打包类型**

`packaging` 的值是小写的 `pom`，表明当前工程以 POM 本身作为主要产物。Maven 用这种类型来组织多个子模块。普通 Maven 项目省略 `packaging` 时默认采用 `jar`，这里需要明确写出 `pom`。

注意区分文件名和打包类型。根工程和子模块都有名叫 `pom.xml` 的文件。它们各自的打包类型可以不同。具体要一起构建哪些模块，由第 23～25 行列出。

**第 20 行　自己的工程版本是 `1.0-SNAPSHOT`**

`1.0` 是这份工程选定的版本号，`SNAPSHOT` 表示这个版本仍在开发中，同一个版本名下的内容还可能更新。连字符 `-` 也是版本字符串的一部分。

现在把第 16、17、20 行合起来，就有了下一课要用的坐标。第 19 行的打包类型单独说明工程的用途，不写进下面这三个字段。

| 下一课在 `sky-common/pom.xml` 的 `parent` 里写什么 | 从当前文件哪一行取 | 取到的值 |
| --- | --- | --- |
| `groupId` | 第 16 行 | `com.sky` |
| `artifactId` | 第 17 行 | `sky-take-out` |
| `version` | 第 20 行 | `1.0-SNAPSHOT` |

你可以在 [CQWM 的 sky-common/pom.xml](../../../../../../cwy_java_cqwm/sky-common/pom.xml) 第 5～9 行看到这三个值。子模块这样写，就能继承根工程后面为 Lombok 约定的版本。

**第 21 行　空行**

当前工程的身份已经写完。下面换一个问题，Maven 从这个目录出发，还要读哪些子工程？

## 第 22～26 行　已经出现了 sky-common，为什么模块列表还是空的？

```text
22 │    <!-- 每完成一个子模块的 pom.xml，就在下面登记它的目录名。 -->
23 │    <modules>
24 │        <!-- 第一次练习在这里添加 sky-common。 -->
25 │    </modules>
26 │
```

**第 22 行　先理解“登记目录名”**

Maven 读取这份根 POM 时，以它所在的 `学习仿照cqwm项目` 文件夹为起点。以后在模块清单里填 `sky-common`，就表示进入它下面的 `sky-common` 文件夹，读取里面的 `pom.xml`。

只写目录名就够了。以后把工程换到另一块硬盘，只要根目录与模块之间的相对位置没变，Maven 仍然能按原来的写法找到模块。

**第 23 行　用复数 `<modules>` 打开整个模块清单**

`module` 是一个模块，`modules` 是多个模块组成的清单。外层的复数标签只划出清单的范围。里面每一对单数的 `<module>` 和 `</module>` 才登记一项。

**第 24 行　这行已经出现了 `sky-common`，还差什么？**

看这一行最左边的 `<!--` 和最右边的 `-->`。中间整句话都属于注释，包括 `sky-common` 这个单词。Maven 读取模块清单时会跳过这句话。

| 对照位置 | 原文 | Maven 能读到的模块 |
| --- | --- | --- |
| 手写版第 24 行 | `<!-- 第一次练习在这里添加 sky-common。 -->` | 这一行没有登记模块 |
| CQWM 根 POM 第 16 行 | `<module>sky-common</module>` | 登记了 `sky-common` |

下一课写好子模块的 `pom.xml` 后，才会用第二种写法替换这句注释。到那时，这一行对应的文件就是下面这个路径。

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-common\pom.xml
```

再看一次两个方向。根工程通过 `modules` 找到要一起构建的**目录**，子工程通过 `parent` 指定要继承的**工程坐标**。只把目录加进清单，不会自动建立继承关系。

**第 25 行　用 `</modules>` 结束整个清单**

它和第 23 行配对。两行之间只有一条注释，所以这份手写 POM 目前登记了 **0 个子模块**。你之前看到的三个模块属于[完成版根 POM](../../../../../pom.xml)。

**第 26 行　空行**

这里把“哪些子工程一起构建”和“大家共用的版本号”分开。从第 27 行开始，注意力转到 Lombok。

## 第 27～31 行　给 Lombok 的版本号取个名字

想把这段配置和启动类里的 `log` 连起来看，可以读[第 27～41 行答疑 · Lombok 的版本怎么传给子模块？](../答疑/01_第27至41行_Lombok版本怎么传给子模块.md)

```text
27 │    <!-- 和 CQWM 一样，集中保存 Lombok 版本号。 -->
28 │    <properties>
29 │        <lombok>1.18.30</lombok>
30 │    </properties>
31 │
```

**第 27 行　先想想在哪里见过 Lombok**

打开完成版的 [SkyApplication.java](../../../../../sky-server/src/main/java/com/sky/SkyApplication.java)。类上方有 `@Slf4j`，方法里却可以直接用 `log.info("server started")`。这个类里并没有手写一个名叫 `log` 的字段。编译时，Lombok 处理 `@Slf4j`，帮这个类生成了日志字段。

这就是这份入门 POM 先讲 Lombok 的原因。你已经见过它帮忙生成的字段在何处被使用。现在要看 Maven 怎样知道这个库该选哪一版。

**第 28 行　打开 `<properties>`，准备保存可重复使用的值**

`properties` 表示一组项目属性。在里面可以给一个值起名字，后面的配置通过名字取值。CQWM 的根 POM 在这里还保存了 MyBatis 等库的版本，手写版目前只保留 Lombok 这一项。

**第 29 行　把 `1.18.30` 存到名叫 `lombok` 的属性里**

| 原文 | 这一段做了什么 |
| --- | --- |
| `<lombok>` | 定义属性名 `lombok`。这个名字由项目作者选定，沿用 CQWM 根 POM 第 22 行的写法。 |
| `1.18.30` | 属性的值。把它整体当成一段版本文字来读，三个数字之间的点也在值里面。 |
| `</lombok>` | 这个属性的值到这里结束。 |

第 6 行的 `modelVersion` 是 Maven 规定的字段名，这里的 `lombok` 是项目在 `properties` 里定义的名字。Maven 知道它代表哪个版本，是因为第 38 行明确引用了这个名字。

**第 30 行　用 `</properties>` 结束属性列表**

这行和第 28 行配对。它表示定义属性的区域到这里结束。已经保存的值仍然可以在下面读取，所以第 38 行能使用第 29 行的内容。

**第 31 行　空行**

上面保存了一个值，下面要把这个值用在某一项具体依赖上。到目前为止，只读第 29 行还看不出这个库的完整 Maven 坐标。

## 第 32～42 行　把版本号和具体的库对应起来

如果想知道为什么子模块还要写 `dependencies`，可以看[父工程和三个子模块的 Lombok 配置对照](../答疑/01_第27至41行_Lombok版本怎么传给子模块.md)。

```text
32 │    <!-- 这里只约定版本。子模块在自己的 dependencies 中声明使用 Lombok。 -->
33 │    <dependencyManagement>
34 │        <dependencies>
35 │            <dependency>
36 │                <groupId>org.projectlombok</groupId>
37 │                <artifactId>lombok</artifactId>
38 │                <version>${lombok}</version>
39 │            </dependency>
40 │        </dependencies>
41 │    </dependencyManagement>
42 │</project>
```

**第 32 行　读懂“约定版本”和“声明使用”这两件事**

可以把父子两个文件里的话连起来读。

- 根 POM 先说：“如果某个子模块需要 `org.projectlombok` 组里的 `lombok`，这里提供的版本是 `1.18.30`。”
- 继承它的 [sky-server/pom.xml](../../../../../../cwy_java_cqwm/sky-server/pom.xml) 在自己的直接依赖列表里说：“我需要 `org.projectlombok` 组里的 `lombok`。” 这里省略了版本，Maven 就能采用上面的约定。

如果一个模块没有声明这个依赖，也没有通过其他途径引入它，根 POM 中的这段管理配置不会单独把 Lombok 加到该模块中。

**第 33 行　打开 `<dependencyManagement>`**

把单词拆成 `dependency`（依赖）和 `Management`（管理）。这里集中管理依赖的配置。本文件只给 Lombok 约定了版本。后面看到 `dependencies` 时，别忘了它外面还有这一层。

**第 34 行　打开 `<dependencies>`，准备列出管理的所有依赖**

`dependencies` 是 `dependency` 的复数。这个标签可以放多条记录。手写版只写一条，CQWM 原文件里还有多条，每条各自用一对 `dependency` 标签包住。

同一个标签放在不同位置，表达的意思不同。按从外到内的顺序读下面两条路径。

| 标签所在的位置 | 用途 |
| --- | --- |
| `project → dependencyManagement → dependencies` | 当前这份根 POM 约定依赖的版本等信息 |
| `project → dependencies` | 具体模块声明自己直接使用哪些依赖 |

**第 35 行　打开单数的 `<dependency>`，开始描述一个库**

在这个开始标签和第 39 行之间，三行内容共同描述同一个库。可以按顺序问三个问题：“在哪个组？组里哪个库？用哪个版本？”

**第 36 行　这个库属于哪个组？**

`org.projectlombok` 是 Lombok 的组名。这里是本文件第三次出现 `groupId`。往上看，最近包住它的标签是 `dependency`，所以这次写的是被引用的库所属的组。

**第 37 行　组里具体选哪个库？**

`artifactId` 的值为 `lombok`。与上一行合起来，Maven 就知道这条记录管理的对象是 `org.projectlombok:lombok`。

这里和第 29 行恰好都写了 `lombok`，但位置不同。第 29 行的 `lombok` 写在尖括号里，用作属性名。第 37 行的 `lombok` 写在两个标签之间，是库的实际构件名。第 38 行取值时找的是第 29 行。

**第 38 行　把 `${lombok}` 换成它代表的版本号**

这行最值得慢慢读。先看外面的 `<version>`，它要填写的是上一行那个库的版本。再看里面的美元符号和花括号，它们合起来表示“按名字读取 Maven 属性”。

| 阅读顺序 | 看到什么 | 读出来的结果 |
| --- | --- | --- |
| ① 到第 38 行 | `${lombok}` | 要取的属性名是 `lombok` |
| ② 回看第 29 行 | `<lombok>1.18.30</lombok>` | 取到文字 `1.18.30` |
| ③ 带回第 38 行 | `<version>${lombok}</version>` | 对这份 POM 来说，含义等同于 `<version>1.18.30</version>` |

Maven 在理解配置时会得到这个值，磁盘上的第 38 行仍然保留 `${lombok}`。这样，凡是引用这个属性的位置都能跟着第 29 行统一取值。

把第 36～38 行连起来，就得到第三组坐标 **`org.projectlombok:lombok:1.18.30`**。这也解释了为什么模块里可以只写前两项。

**第 39 行　`</dependency>` 结束这一条 Lombok 记录**

它和第 35 行配对。第 36～38 行的组名、构件名和版本现在都归入同一条记录。观察 CQWM 原文件，下一种库会另起一组 `<dependency>`，和这一组并列。

**第 40 行　`</dependencies>` 结束整个依赖列表**

它和第 34 行配对。对比上一行，结尾从单数 `y` 变成复数 `ies`。上一行关掉一项，这一行关掉装着所有项的列表。

**第 41 行　`</dependencyManagement>` 结束依赖管理区域**

它和第 33 行配对。到这一行，列表及其外面的管理范围都结束了。再往外只剩最外层的 `project`。

**第 42 行　`</project>` 结束整份工程描述**

它和第 2～4 行合写的开始标签配对。最后四行之所以逐行向左缩进，是因为要先结束最里面的元素，再依次结束外面的元素。

```text
第  2～4 行  project                ↔ 第 42 行
第 33 行        dependencyManagement  ↔ 第 41 行
第 34 行            dependencies      ↔ 第 40 行
第 35 行                dependency    ↔ 第 39 行
```

## 合起来读一遍　同样的三个标签，分别在说谁？

只要记住**先找外层标签，再读里面的值**，就能分清这份文件里重复出现的 `groupId`、`artifactId` 和 `version`。

| 包住这三项的元素 | 组名 | 构件名 | 版本 | 连起来怎么说 |
| --- | --- | --- | --- | --- |
| `parent`，第 9～13 行 | `org.springframework.boot` | `spring-boot-starter-parent` | `2.7.3` | 我从这份父 POM 继承配置。 |
| `project`，第 16、17、20 行 | `com.sky` | `sky-take-out` | `1.0-SNAPSHOT` | 这是我自己，子模块以后会用这组值来继承我。 |
| `dependency`，第 35～39 行 | `org.projectlombok` | `lombok` | `1.18.30` | 这是我给子模块约定好版本的库。 |

回到你已经见过的那句 `server started`。第 29 行保存 Lombok 版本，第 38 行把它用在依赖管理中。完成版的 [sky-server 模块](../sky-server/pom.xml.md) 声明使用 Lombok，编译时 `@Slf4j` 让 Lombok 生成 `log` 字段。[启动类](../sky-server/src/main/java/com/sky/SkyApplication.java.md) 里的 `SpringApplication.run(...)` 返回后，才由 `log.info("server started")` 打印那句话。

**下一课读哪里？** 打开[第 02 课手写版 · 亲手建第一个子模块 sky-common](02_手写练习逐行精讲_sky-common.pom.xml.md)。先看子模块的 `parent`，它用的就是本课第 16、17、20 行的三个值。再回头看第 24 行，就能分清哪里写工程坐标，哪里写模块目录。
