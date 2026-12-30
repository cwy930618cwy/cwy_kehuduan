# 第 01 课答疑 · XML 和 POM 是什么？这个 Java 项目为什么用 Maven？

[学习目录](../../../00_学习目录.md) · [手写版 pom.xml](../../../../学习仿照cqwm项目/pom.xml) · [前六行逐个符号讲解](01_pom.xml前六行逐个符号讲解.md)

**写 Java 可以不用 Maven。** 你安装的 JDK 17 已经带了编译和运行 Java 程序的工具。这个后端还用到了 Spring Boot、Tomcat、Lombok 和项目自己的三个模块。我们把“需要哪些库、各用什么版本、几个模块怎样一起构建”写进 Maven 的配置文件，换一台电脑也能按同一份说明准备项目。

先把刚才做过的三件事连起来看。

| 你在 IDEA 里的操作 | 这一步解决的问题 |
| --- | --- |
| 选择 `kona-17` | 给开发环境指定用哪套 Java 工具。 |
| 打开根目录的 `pom.xml` | 让 IDEA 根据 Maven 的项目描述，识别模块、依赖和版本。 |
| 点击 `SkyApplication` 旁的绿色三角形 | 启动 Java 程序，进入 `main` 方法，由 Spring Boot 启动后端。 |

接下来先看你在手写文件中遇到的那串网址，再回到刚才已经启动过的工程。两份文件都叫 `pom.xml`，下面会标明每个例子来自哪一份。

## 一、maven.apache.org 是什么？文件开头为什么会有网址？

[手写版 pom.xml](../../../../学习仿照cqwm项目/pom.xml) 第 2 行里有这样一段。

```text
xmlns="http://maven.apache.org/POM/4.0.0"
```

先把引号里的内容按位置拆开。

```text
http://            这是网址常见的开头，http 是协议名
maven.apache.org   域名
/POM/              路径中的一段
4.0.0              POM 模型的版本标识
```

**域名**是方便人记住的网络名称。比如你在浏览器中打开 [Apache Maven 官网](https://maven.apache.org/)，地址栏里就会出现 `maven.apache.org`。它从右往左可以读成三部分。

| 片段 | 放在这里是什么意思？ |
| --- | --- |
| `.org` | 域名最右边的一层，叫顶级域名。 |
| `apache.org` | Apache 软件基金会使用的域名。Apache 旗下有许多软件项目。 |
| `maven.apache.org` | 给 Maven 项目使用的子域名。官网在这里放 Maven 的介绍、使用指南和下载信息。 |

### 在浏览器里和在 xmlns 里，这串文字各干什么？

**在浏览器里**，你输入官网地址，浏览器会去请求网页。

**在 `xmlns` 里**，XML 读取工具把引号内的完整字符串当作一个名字。它标明这里的 `project`、`modelVersion` 等元素属于 Maven POM 这套命名规则。这个用来区分名字所属范围的标识叫**命名空间**。

为什么需要区分？`project` 只是一个常见的英文单词，别的软件也能用它表示自己的项目。给这个名字加上所属范围，工具才能区分不同格式里的同名元素。第 2 行用 `xmlns` 一次说明默认范围，后面的元素就可以直接写 `modelVersion`、`parent` 等短名字。[W3C 的 XML 命名空间规范](https://www.w3.org/TR/xml-names/#defaulting)说明了这种写法。

**看到 `http://`，程序就要联网吗？** 只识别这个命名空间时无需请求网页。你也不用把它改成 `localhost:8080`。下面这三个地方的用途完全不同。

| 看到的位置 | 它解决什么问题？ |
| --- | --- |
| 手写版第 2 行的 `xmlns` | 这些 XML 元素属于哪一套名字？ |
| 手写版第 4 行最后那个以 `.xsd` 结尾的地址 | 编辑器可以去哪里找 POM 的结构规则？ |
| 之前访问的 `http://localhost:8080/` | 浏览器去哪里访问你在本机启动的后端？ |

## 二、XML 文件是什么？为什么 pom.xml 能给人看，也能给程序读？

XML 是 **Extensible Markup Language**，中文叫**可扩展标记语言**。XML 文件是用标签组织信息的文本文件。你可以用记事本看里面的字，程序也可以按标签名和上下层关系把信息取出来。

### 用你文件里出现的三个版本号来理解

假如只给你看三行数字，你很难知道它们分别说的是谁。

```text
4.0.0
2.7.3
1.0-SNAPSHOT
```

现在把原文件里的标签和位置放回来。

| 手写版位置 | 原文 | 读出来的意思 |
| --- | --- | --- |
| 第 6 行，直接在 `project` 里面 | `<modelVersion>4.0.0</modelVersion>` | 工程描述采用 POM 模型 4.0.0。 |
| 第 12 行，在 `parent` 里面 | `<version>2.7.3</version>` | 选用的 Spring Boot 父工程版本为 2.7.3。 |
| 第 20 行，回到 `project` 里面 | `<version>1.0-SNAPSHOT</version>` | 当前工程 `sky-take-out` 的版本为 1.0-SNAPSHOT。 |

最值得看的是后两行。标签都叫 `version`，为什么 Maven 能分得清？因为 XML 保留了**谁包含谁**的关系。把手写版中间暂时用不到的内容略去，就能看出层次。

```text
project  当前项目
├── modelVersion       4.0.0
├── parent             当前项目要继承的父工程
│   └── version        2.7.3           属于 parent
└── version            1.0-SNAPSHOT    属于 project
```

原文件第 13 行的 `</parent>` 结束了父工程那一层，所以第 20 行的版本归外面的 `project`。缩进帮人看清层次，真正划分层次的是配对的开始标签和结束标签。

### “可扩展”是说可以随便写标签吗？

XML 规定标签怎么写、开头和结尾怎样配对、一个元素如何包含另一个元素。**由使用这份文件的软件决定具体标签有什么含义。** 例如 `<modelVersion>` 这个名称由 Maven 的 POM 格式规定。自己把它改成中文，哪怕左右标签仍然配对，Maven 也认不出原来那个字段了。

这就是 [XML 的语法规则](https://www.w3.org/TR/xml/)和 [Maven 的 POM 字段定义](https://maven.apache.org/ref/3.9.9/maven-model/maven.html)分工的地方。前者让程序能读出结构，后者让 Maven 知道这些值该用来做什么。

## 三、/POM/ 是什么？它和硬盘上的 pom.xml 有什么关系？

**`POM` 是 Project Object Model 的缩写，中文叫“项目对象模型”。** 把三个单词放回我们这个工程里，就容易理解了。

| 单词 | 怎样理解 | 在项目中能找到的例子 |
| --- | --- | --- |
| Project（项目） | 要描述的是哪个项目？ | 根工程叫 `sky-take-out`。 |
| Object（对象） | 把这个项目当成一个整体来看，它有哪些信息？ | 有组名 `com.sky`、版本 `1.0-SNAPSHOT`，还有模块清单。 |
| Model（模型） | 按一套约定把这些信息组织起来，工具就知道去哪里取。 | `artifactId` 放构件名，`modules` 放子模块清单，`dependencies` 放依赖。 |

### 同样的 POM，三个位置分别怎么读？

1. **`/POM/`** 出现在 `http://maven.apache.org/POM/4.0.0` 里。两边的 `/` 用来分隔路径，`POM` 是其中一段。整串标识指向 Maven POM 4.0.0 这一套名字。这里不用在 E 盘创建叫 `POM` 的文件夹。
2. **`pom.xml`** 是硬盘上实际存在的文件。前面的 `pom` 说明文件描述的是 Maven 项目，后面的 `.xml` 说明这些内容采用 XML 格式书写。Maven 读取它，得到项目的各项信息。
3. **`<packaging>pom</packaging>`** 在手写版第 19 行。这里小写的 `pom` 表示根工程的打包类型。它负责组织模块、提供可继承的配置，应用代码放在 `sky-server`。

还有一个常见疑问。第 2 行的路径里已经写了 `4.0.0`，为什么第 6 行还得写？因为前一个属于命名空间的完整名称，后一个才是 Maven 直接读取的 `modelVersion` 字段。它们各有用途，跟你选的 JDK 17 分开看。[Maven 对最小 POM 的说明](https://maven.apache.org/guides/introduction/introduction-to-the-pom.html)里也可以看到这两处写法。

## 四、只有 JDK，可以写 Java 吗？

**可以。** 假如只有一个 Java 文件，里面只用到 JDK 自带的类，那么 JDK 17 就能完成编译和运行。

```text
你写的 .java 源文件
        ↓  JDK 中的 javac 编译器把源码编译成字节码
编译后的 .class 文件
        ↓  JDK 中的 java 启动器启动 Java 虚拟机
程序从 main 方法开始运行
```

这条路里没有 Maven。即使有第三方库，也可以自己把库准备好，再告诉编译器和运行环境到哪里找。[JDK 17 的 javac 文档](https://docs.oracle.com/en/java/javase/17/docs/specs/man/javac.html)里就有指定类查找路径的选项。

### 那为什么装好 JDK 17 还不够运行这个后端？

看完成版 [SkyApplication.java](../../../../../sky-server/src/main/java/com/sky/SkyApplication.java) 的第 7 行和第 40 行。这里只摘出两句，中间的内容省略了。

```java
// 第 7 行。后面写短名字 SpringApplication 时，编译器就知道指的是哪个类。
import org.springframework.boot.SpringApplication;

// 第 40 行。在 main 方法里调用这个类的 run 方法，启动 Spring Boot 应用。
SpringApplication.run(SkyApplication.class, args);
```

`SpringApplication` 是 Spring Boot 提供的类。JDK 17 自带的标准库里没有它。**`import` 告诉编译器你要用哪个类，写下这句话不会把这个类下载到电脑上。**

所以还得回答三个实际问题。

1. 哪个库里有这个类？这个工程选用哪个版本？
2. 这个库还要用到其他库吗？它们又在哪里？
3. 怎样让编译器和运行时的 Java 虚拟机都能找到各自需要的类？

我们把项目要用到的其他模块或库叫**依赖**。很多 Java 库把编译好的类和资源打包成 `.jar` 文件。编译器或运行环境用来查找类的一组目录和 JAR 文件，叫**类路径**。你之前在 IDEA 启动日志第一行看到的那一长串 `.jar` 路径，就和这件事有关。

[Apache Maven](https://maven.apache.org/what-is-maven.html) 是一个项目构建工具。**构建**就是把源代码、资源和所需的库准备好，按步骤完成编译、打包等工作。Maven 读取 POM，确定依赖和版本，组织这些步骤。IDEA 也能根据导入的 Maven 配置准备编译和运行要用的类路径。

## 五、我们的后端用 Maven 具体省了哪些事？

下面用你已经启动过的**完成版**举例。对应文件是 [根 pom.xml](../../../../../pom.xml) 和 [sky-server/pom.xml](../../../../../sky-server/pom.xml)。[手写版](../../../../学习仿照cqwm项目/pom.xml)第 24 行目前还是一条注释，三份子模块文件后面会逐个学到。

### 1. 写了 Web 依赖，为什么启动日志里会有 Tomcat？

下面是完成版 `sky-server/pom.xml` 第 35～40 行的配置，补上了逐项说明。

```xml
<!-- 服务模块要用 Spring Boot 提供的 Web 功能。 -->
<dependency>
    <!-- 这个库属于 Spring Boot 这一组。 -->
    <groupId>org.springframework.boot</groupId>
    <!-- 选用 Spring Boot 的 Web 起步依赖。 -->
    <artifactId>spring-boot-starter-web</artifactId>
    <!-- 这个依赖在编译和运行时都可用。 -->
    <scope>compile</scope>
</dependency>
```

这几行写了 `spring-boot-starter-web`。你没有在这里单独写 `tomcat-embed-core`，启动时却看到了 `Apache Tomcat/9.0.65`。原因藏在这些库**各自的 POM** 里。

下面按本机 Maven 仓库里 Spring Boot 2.7.3 的依赖记录，只画出通向 Tomcat 的这一条路径。每向下一层，都表示上一项又用到了下一项。

```text
sky-server
└── spring-boot-starter-web       2.7.3   我们的服务模块直接声明
    └── spring-boot-starter-tomcat  2.7.3   Web 起步依赖声明
        └── tomcat-embed-core       9.0.65  内嵌 Tomcat 的核心库
```

这叫**传递依赖**。Maven 顺着依赖关系读取其他库的 POM，确定还需要哪些库。你就不用逐个猜 Tomcat 需要哪些 JAR，也不用另外给这个工程装一套独立的 Tomcat。[Maven 依赖机制说明](https://maven.apache.org/guides/introduction/introduction-to-dependency-mechanism.html)介绍了这个过程。

**这些库从哪里来？** Maven 会在本地仓库查找，需要时再向配置的远程仓库获取。你这台电脑把这些库保存在 `%USERPROFILE%\.m2\repository` 下面，其中 `%USERPROFILE%` 表示 Windows 当前用户的主目录。真正获取依赖时用的是[仓库配置](https://maven.apache.org/guides/introduction/introduction-to-repositories.html)，第 2 行的 `http://maven.apache.org/POM/4.0.0` 用于标识命名空间。

### 2. 为什么有些依赖没写版本，Maven 也知道用哪一版？

| 要用的库 | 哪个文件说“我要用它”？ | 版本从哪里来？ |
| --- | --- | --- |
| `spring-boot-starter-web` | 完成版 `sky-server/pom.xml` 第 35～40 行 | 根 POM 继承了 `spring-boot-starter-parent` 2.7.3，它带来的版本管理为这个库提供了 2.7.3。 |
| `lombok` | 完成版 `sky-server/pom.xml` 第 41～45 行 | 完成版根 POM 第 31 行保存 `1.18.30`，第 40 行用 `${lombok}` 引用它。 |

回到**手写版**，Lombok 的同一组配置在第 29 和 38 行。手写版的模块清单目前只有一行注释，完成版有三条模块记录，所以两份文件后面的行号相差两行。父工程先统一约定版本，需要这个库的子模块再声明使用它。将来同一个库被几个模块使用，大家就可以沿用同一处设置。

### 3. 为什么打开一份根 pom.xml，IDEA 就能列出三个模块？

完成版根 POM 的 `<modules>` 把三个目录列出来，每个模块又有自己的 `pom.xml`。这些文件分头回答三个问题。

| 完成版里写在哪里 | 回答什么问题？ | 当前项目里的答案 |
| --- | --- | --- |
| 根 POM 第 23～27 行的 `modules` | 哪些模块一起构建？ | `sky-common`、`sky-pojo`、`sky-server`。 |
| `sky-server/pom.xml` 第 6～10 行的 `parent` | 服务模块继承谁的公共配置？ | `com.sky` 这一组里的 `sky-take-out`，版本为 `1.0-SNAPSHOT`。 |
| `sky-server/pom.xml` 第 17～28 行的两条 `dependency` | 谁要使用谁的代码？ | `sky-server` 要用 `sky-common` 和 `sky-pojo`。 |

**放在同一个目录下，服务模块就能直接使用另外两个模块吗？** 仅仅把三个文件夹放在一起，Maven 还不知道谁需要谁。根 POM 把它们组织到一起，服务模块的依赖声明再告诉 Maven，构建整个工程时要先准备好前两个模块，才能构建依赖它们的 `sky-server`。[Maven 的多模块说明](https://maven.apache.org/guides/mini/guide-multiple-modules.html)介绍了这个顺序怎样确定。

### 4. 我一直点 IDEA 的绿色三角形，Maven 在什么时候起作用？

- **打开项目时**，IDEA 的 Maven 支持会读取 POM，了解模块、依赖和需要的版本。
- **在 IDEA 点运行时**，IDEA 可以使用导入的项目信息安排编译，启动你选好的 JDK 中的 Java 运行环境，执行 `SkyApplication.main`。这一步无需你每次手动输入 Maven 命令。
- **需要打包时**，完成版 `sky-server/pom.xml` 第 58～66 行配置的 `spring-boot-maven-plugin` 可以在 Maven 打包过程中把启动类和运行依赖放入可执行 JAR。平常直接在 IDEA 里运行 `main`，不必先生成这个包。

最后再看一次你看到的 `Tomcat started on port(s): 8080`。这一句里就能分清三件事。

| 你想问什么？ | 去哪里找答案？ |
| --- | --- |
| Tomcat 的代码怎么来到这个项目里？ | [服务模块的 Maven 依赖](../sky-server/pom.xml.md)引入了 Web 起步依赖，再通过它引入 Tomcat。 |
| 谁让 Tomcat 真正启动？ | [SkyApplication.java](../sky-server/src/main/java/com/sky/SkyApplication.java.md) 的 `main` 调用 `SpringApplication.run`，由 Spring Boot 启动内嵌服务器。 |
| 为什么监听 8080？ | [application.yml](../sky-server/src/main/resources/application.yml.md) 的 `server.port` 写了 `8080`。 |

**把这些名字连起来看**

XML 是书写信息的格式，POM 是对这个工程的描述，`pom.xml` 把描述保存在磁盘上，Maven 按照描述组织构建。真正运行时，由 Java 虚拟机执行编译好的程序。

[回到第 01 课 · 手写版 pom.xml 逐行精讲](../从零开始/01_手写练习逐行精讲_pom.xml.md)
