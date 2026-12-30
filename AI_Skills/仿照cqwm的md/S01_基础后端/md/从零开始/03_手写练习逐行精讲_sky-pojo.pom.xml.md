# 第 03 课 · 手写第二个子模块 sky-pojo

[学习目录](../../../00_学习目录.md) · [上一课 · sky-common](02_手写练习逐行精讲_sky-common.pom.xml.md) · [本阶段完成版](../../../../../sky-pojo/pom.xml) · [CQWM 原文件](../../../../../../cwy_java_cqwm/sky-pojo/pom.xml)

**这节课给根工程加一个与 `sky-common` 平级的数据模型模块 `sky-pojo`。** 先把上节课的 `sky-common` 登记到根工程，再写 `sky-pojo`。

## 先收尾　把 sky-common 登记到根工程

在 IDEA 里打开[手写根 pom.xml](../../../../学习仿照cqwm项目/pom.xml)。它位于 `AI_Skills\学习仿照cqwm项目` 下面，与 `sky-common` 文件夹平级。

找到第 23～25 行。如果第 24 行还是 `<!-- 第一次练习在这里添加 sky-common。 -->`，就把这整行替换为 `<module>sky-common</module>`。已经登记过的模块只保留一条。

```xml
    <!-- 由根工程列出一起构建的模块。 -->
    <modules>
        <module>sky-common</module>
    </modules>
```

在根 POM 中，`<module>` 里面填的是**相对目录名**。Maven 读到 `sky-common`，就会从根文件所在目录进入 `sky-common`，读取里面的 `pom.xml`。写在 `<!-- -->` 里面的文字只是提示，不会登记模块。

## 第一步　在 sky-common 旁边新建 sky-pojo

右键 **学习仿照cqwm项目 → 新建 → 目录**，输入 `sky-pojo`。然后右键 **sky-pojo → 新建 → 文件**，输入 `pom.xml`。

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\
├── pom.xml               根工程，管理模块清单和 Lombok 版本
├── sky-common\
│   └── pom.xml           上节课写的文件，保留原样
└── sky-pojo\
    └── pom.xml           这节课写在这里
```

为什么要平级？两个模块都直接继承 `sky-take-out`。从各自文件夹往上一级，都能找到同一份根 `pom.xml`。

### 这个模块将来放什么？

POJO 是 Plain Old Java Object 的缩写。这个项目用 `sky-pojo` 集中放描述数据的 Java 类。用员工登录来理解，同一个人在三个环节需要的字段不同。

| 环节 | CQWM 中的类 | 装什么数据 |
| --- | --- | --- |
| 前端提交登录信息 | [EmployeeLoginDTO](../../../../../../cwy_java_cqwm/sky-pojo/src/main/java/com/sky/dto/EmployeeLoginDTO.java) | 用户名、密码 |
| 后端查询员工记录 | [Employee](../../../../../../cwy_java_cqwm/sky-pojo/src/main/java/com/sky/entity/Employee.java) | 员工编号、姓名、账号状态等 |
| 后端返回登录结果 | [EmployeeLoginVO](../../../../../../cwy_java_cqwm/sky-pojo/src/main/java/com/sky/vo/EmployeeLoginVO.java) | 员工编号、用户名、姓名、登录令牌 |

上节课的 `sky-common` 以后负责提供通用的返回格式 `Result`，这节课的 `sky-pojo` 负责定义具体返回的字段 `EmployeeLoginVO`。后面 `sky-server` 才会把它们组合成 `Result<EmployeeLoginVO>`。今天只写 POM，暂时不用创建这些 Java 类。

## 第二步　写 sky-pojo/pom.xml

打开刚新建的文件。下面四段从上到下写进同一份文件。行号对应[本阶段完成版的 sky-pojo/pom.xml](../../../../../sky-pojo/pom.xml)。

### 第 1～4 行　沿用 XML 文件头

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
```

第 1 行声明 XML 版本和编码。第 2～4 行共同打开 `project`。每个模块都需要一份完整的项目描述，因此和上一课的开头相同。

### 第 5～10 行　父工程仍然是 sky-take-out

```xml
    <!-- 从上一级目录的 pom.xml 继承本项目的配置。 -->
    <parent>
        <artifactId>sky-take-out</artifactId>
        <groupId>com.sky</groupId>
        <version>1.0-SNAPSHOT</version>
    </parent>
```

`<parent>` 和 `</parent>` 之间填的是父工程的三个值。两个子模块共用这三项。

- 第 7 行 `sky-take-out` 来自手写根 POM 第 17 行。
- 第 8 行 `com.sky` 来自根 POM 第 16 行。
- 第 9 行 `1.0-SNAPSHOT` 来自根 POM 第 20 行。

### 第 11～15 行　这次要换的是模块自己的名字

```xml
    <modelVersion>4.0.0</modelVersion>

    <!-- 数据模型模块。以后在这里放请求对象、实体和返回对象。 -->
    <artifactId>sky-pojo</artifactId>
```

第 11 行沿用 POM 模型版本 `4.0.0`。第 13 行用中文记录模块用途。**第 14 行的 `artifactId` 在 `</parent>` 外面，它才是当前模块的名字。** 组名和版本从上一级继承，所以这个新模块的完整坐标是 `com.sky:sky-pojo:1.0-SNAPSHOT`。

### 第 16～23 行　声明 Lombok，再结束整个文件

```xml
    <dependencies>
        <!-- 以后给数据类生成常用方法，版本从父工程继承。 -->
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
        </dependency>
    </dependencies>
</project>
```

第 16 行开始声明本模块使用的库。第 18～21 行表示要使用 `org.projectlombok:lombok`。版本沿用根工程约定的 `1.18.30`。第 22 行关掉依赖列表，第 23 行结束整个 `project`。

之前在启动类里见过 `@Slf4j`，它能帮你生成日志字段。这里以后会用到 Lombok 的另一个注解 `@Data`。例如 CQWM 的 `EmployeeLoginDTO` 用它为 `username` 等字段生成读取和设置值的方法。本阶段先保留 Lombok，CQWM 原文件中另外的 Jackson 和 Knife4j 依赖留到用到它们时再讲。

### 同一个文件里三个 artifactId，究竟改哪一个？

| 标签位置 | 上节课 sky-common | 这节课 sky-pojo | 原因 |
| --- | --- | --- | --- |
| `parent` 里面 | `sky-take-out` | `sky-take-out` | 两个模块继承同一个父工程。 |
| `project` 直接包含 | `sky-common` | **`sky-pojo`** | 两个模块要有各自的名字。 |
| `dependency` 里面 | `lombok` | `lombok` | 两个模块用同一个库。 |

## 第三步　回到根 pom.xml，给 sky-pojo 加一行

切回[手写根 pom.xml](../../../../学习仿照cqwm项目/pom.xml)。在 `<module>sky-common</module>` 下面、`</modules>` 上面，加入 `<module>sky-pojo</module>`。保留原来那对 `<modules>` 标签。

```xml
    <!-- 公共模块和数据模型模块一起参与构建。 -->
    <modules>
        <module>sky-common</module>
        <module>sky-pojo</module>
    </modules>
```

**两个模块一起构建，是否就能直接用对方的类？** 只列进 `modules` 不会自动建立代码依赖。当前这两个模块分别继承根工程，各自声明 Lombok。下一课轮到 `sky-server` 在自己的 `dependencies` 中引用它们。

[第 04 课手写版 · 后端怎么用上其他模块？](04_手写练习逐行精讲_sky-server.pom.xml.md)
