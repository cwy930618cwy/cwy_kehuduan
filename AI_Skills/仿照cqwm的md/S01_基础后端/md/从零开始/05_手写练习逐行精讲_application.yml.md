# 第 05 课 · 手写 application.yml，8080 从哪里来？

[学习目录](../../../00_学习目录.md) · [上一课 · sky-server 的依赖](04_手写练习逐行精讲_sky-server.pom.xml.md) · [S01 完成版](../../../../../sky-server/src/main/resources/application.yml) · [CQWM 原文件](../../../../../../cwy_java_cqwm/sky-server/src/main/resources/application.yml)

上节课，`sky-server/pom.xml` 里的 `spring-boot-starter-web` 把内嵌的 Tomcat 带进了项目。这节课给它指定一个 HTTP 端口。**只新建一个 `application.yml`，写四行，其中两行是中文注释。**

## 第一步　在手写项目里找对位置

在 IDEA 左侧按 **Alt + 1**，展开 `AI_Skills → 学习仿照cqwm项目 → sky-server`。这次要新建的文件位于下面这个路径。

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\application.yml
```

1. 右键 **sky-server → 新建 → 目录**，输入 `src`。
2. 右键 **src → 新建 → 目录**，输入 `main`。
3. 右键 **main → 新建 → 目录**，输入 `resources`。
4. 右键 **resources → 新建 → 文件**，输入 `application.yml`。

已有的目录直接展开，只建缺少的层级。最后的 `application.yml` 用「新建 → 文件」。

```text
学习仿照cqwm项目/
├── pom.xml
├── sky-common/
├── sky-pojo/
└── sky-server/
    ├── pom.xml                 上节课写的文件
    └── src/
        └── main/
            └── resources/
                └── application.yml    这节课写在这里
```

### 为什么要放这么多层？

| 这一段 | 你可以怎样理解 |
| --- | --- |
| `sky-server` | 负责启动后端的模块。要配置的服务器就在这个模块里。 |
| `src/main` | 存放应用本身的源代码和资源。下一课的 Java 文件也从这里往下放。 |
| `resources` | 资源目录，放运行时要读取的文件。Maven 默认会把这里的资源放进应用的构建输出。 |
| `application` | Spring Boot 默认查找的应用配置文件名。 |
| `.yml` | 表示文件用 YAML 格式书写。它用缩进表达上下层关系。 |

这两件事配合起来，程序就能找到文件。Maven 按[标准目录布局](https://maven.apache.org/guides/introduction/introduction-to-the-standard-directory-layout.html)处理资源，Spring Boot 启动时再按[默认配置文件位置](https://docs.spring.io/spring-boot/docs/2.7.3/reference/html/features.html#features.external-config.files)读取配置。这里不用再给 `pom.xml` 加一条依赖。

## 第二步　写完整的四行

在新建的 `application.yml` 里写下面这段。两行配置沿用 CQWM 同名文件的第 1、2 行，中文注释和完成版一致。

```yaml
# 内嵌服务器的配置。
server:
  # 沿用 CQWM 的 HTTP 端口，前面有两个空格。
  port: 8080
```

### 第 1 行　`# 内嵌服务器的配置。`

`#` 是 YAML 的注释标记。这一行解释下面在配置什么。还记得 POM 里用的 `<!-- 中文说明 -->` 吗？换到 YAML 里，行首写一个 `#` 就可以写说明了。

“内嵌”是说 Tomcat 作为项目的依赖随应用一起启动。以后从 `SkyApplication.main` 启动后端时，Spring Boot 会在这个 Java 进程里启动 Web 服务器。

### 第 2 行　`server:`

`server` 是“服务器”。这一行顶格写，后面跟一个英文冒号。冒号后暂时不填具体数字，因为下面要放的是一组服务器设置。

本课只写这组设置中的一项 `port`。`server` 这个名字由 Spring Boot 规定，和上一课 Maven 模块名 `sky-server` 用在不同地方。

### 第 3 行　`# 沿用 CQWM 的 HTTP 端口，前面有两个空格。`

这行也是给人看的注释。前面加两个空格，让它和下一行 `port` 对齐，方便看出它解释的是哪一项。真正决定端口的是第 4 行。

### 第 4 行　`port: 8080`

`port` 的意思是“端口”。一台电脑可以同时运行多个网络服务，端口号帮助浏览器找到要连接的服务。这里指定内嵌 Tomcat 监听 `8080` 端口。

按下面的顺序敲。中间的方括号只是用来标位置，写入文件的是空格。

```text
[空格][空格]port:[空格]8080
```

- **开头两个空格**让 `port` 比 `server` 深一层，表示它属于 `server`。本项目每层用两个空格，缩进用空格键。
- **英文冒号**把配置项的名字 `port` 和它的值 `8080` 分开。
- **冒号后一个空格**让 YAML 按“名字和值”的形式读取这一行。
- **`8080`** 是本项目沿用的端口号。它也是 [Spring Boot 2.7.3 的默认 HTTP 端口](https://docs.spring.io/spring-boot/docs/2.7.3/reference/html/application-properties.html#application-properties.server.server.port)。明确写出来，今后就知道在哪里改。

## 为什么两行合起来叫 server.port？

从外往里读，第一层叫 `server`，它下面的设置叫 `port`。Spring Boot 会把这两层组合成配置名 `server.port`，对应的值就是 `8080`。

```text
server
└── port = 8080          合起来读作 server.port，值为 8080
```

如果把 `port` 顶格写，它就变成和 `server` 平级的另一项，无法表达这里要设置的 `server.port`。这也解释了为什么这节课特别强调开头的两个空格。

## 对照你之前见过的浏览器地址

原来完成版使用过的 `http://localhost:8080/` 可以拆成四部分。

| 地址片段 | 含义 |
| --- | --- |
| `http://` | 用 HTTP 协议通信。 |
| `localhost` | 浏览器所在的这台电脑。 |
| `:8080` | 冒号后面是要连接的端口，对应本课的 `server.port`。 |
| `/` | 请求的路径。有没有首页取决于项目里是否有处理这个路径的内容。 |

**写完配置，后端会自己启动吗？** 这四行只保存设置。下节课写 `SkyApplication.java`，当里面的 `SpringApplication.run(...)` 执行时，Spring Boot 才会读取配置并启动内嵌服务器。

本阶段只写以上四行。CQWM 原项目的数据库等业务配置留到相应课程再讲。

[下一课 · 第 06 课手写版，创建 Java 启动入口](06_手写练习逐行精讲_SkyApplication.java.md)
