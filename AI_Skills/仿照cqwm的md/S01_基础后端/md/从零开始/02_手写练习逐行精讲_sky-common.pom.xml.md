# 第 02 课 · 亲手建第一个子模块 sky-common

[学习目录](../../../00_学习目录.md) · [上一课 · 根 POM](01_手写练习逐行精讲_pom.xml.md) · [本阶段完成版](../../../../../sky-common/pom.xml) · [CQWM 原文件](../../../../../../cwy_java_cqwm/sky-common/pom.xml)

**今天只动两处。** 先在手写目录里新建 `sky-common/pom.xml`，再回到[手写根 pom.xml](../../../../学习仿照cqwm项目/pom.xml)，把 `<modules>` 中间那句提示换成第一条模块记录。

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\
├── pom.xml               ② 上节课学过的父工程，稍后只改模块清单
└── sky-common\           ① 这次在手写目录下新建
    └── pom.xml              先写这一份子模块配置
```

## 为什么第一个模块叫 sky-common？

先看[三个模块分别做什么、为什么分开写](../答疑/02_sky-common、sky-pojo和sky-server分别做什么_为什么分开写.md)，跟着一次员工登录请求读懂它们怎样配合。

`common` 是“公共的”。在 CQWM 里，查询店铺营业状态要返回一个数字，员工登录要返回员工信息。虽然数据不同，这两个接口都需要告诉前端请求是否成功。

| 原项目的代码 | 成功时传入什么 |
| --- | --- |
| [用户端 ShopController](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/user/ShopController.java) 中的 `Result.success(status)` | 店铺营业状态 |
| [管理端 EmployeeController](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/EmployeeController.java) 中的 `Result.success(employeeLoginVO)` | 员工登录结果 |

两处调用的是同一份 [Result.java](../../../../../../cwy_java_cqwm/sky-common/src/main/java/com/sky/result/Result.java)。它在 `sky-common` 里，用 `code` 表示成功或失败，`msg` 保存错误信息，`data` 装具体数据。这种不同接口都要用的代码，集中放一份就够了。

这节课只给公共模块写 Maven 配置。`Result.java` 和接口都留到后面的业务课。

## 第一步　在 IDEA 里建子模块的文件

1. 按 **Alt + 1** 打开左侧「项目」窗口。如果你还开着完成版，展开 `AI_Skills`，选中里面的 **学习仿照cqwm项目**。如果单独打开了手写工程，就选包含上节课那份 `pom.xml` 的根目录。
2. 右键 **学习仿照cqwm项目 → 新建 → 目录**，输入 `sky-common`。这个文件夹与手写根 `pom.xml` 平级。
3. 右键刚建的 **sky-common → 新建 → 文件**，输入 `pom.xml`。接下来的四段按顺序写进这一个新文件。

> 完成版已经有 `E:\kehuduan\cwy_kehuduan\sky-common`。这次的目录在 `AI_Skills\学习仿照cqwm项目` 里面，两份分开放。

## 第二步　从上往下写 sky-common/pom.xml

下方行号对应[本阶段完成版的 23 行](../../../../../sky-common/pom.xml)。分段之间可以留空行。第一次手写这一课，最值得注意的是同一个文件里出现了三次 `artifactId`，每次说的对象都不同。

### 第 1～4 行　开始描述新模块

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
```

第 1 行说明 XML 版本和字符编码。第 2～4 行合起来是 `project` 的开始标签。每个 Maven 模块有自己完整的项目描述，所以开头和上节课一样。最外层的 `</project>` 留到最后写一次。

### 第 5～10 行　告诉 sky-common 要继承谁

```xml
    <!-- 从上一级目录的 pom.xml 继承本项目的配置。 -->
    <parent>
        <artifactId>sky-take-out</artifactId>
        <groupId>com.sky</groupId>
        <version>1.0-SNAPSHOT</version>
    </parent>
```

第 5 行说明父文件在上一级目录。第 6 行打开 `parent`，第 10 行关闭它。中间三个值都能从你刚学过的手写根 POM 里取到。

| 子文件行号 | 要填的内容 | 从根文件哪一行取 |
| --- | --- | --- |
| 第 7 行 `artifactId` | `sky-take-out` | 第 17 行，父工程自己叫什么 |
| 第 8 行 `groupId` | `com.sky` | 第 16 行，父工程属于哪一组 |
| 第 9 行 `version` | `1.0-SNAPSHOT` | 第 20 行，父工程是哪一版 |

**为什么这里填 `sky-take-out`？** 你正在写 `sky-common` 的文件，站在它的位置往上看，上一层是我们自己的根工程。根工程再往上才是 Spring Boot。这条继承关系让 `sky-common` 能沿用上一课写好的 Lombok 版本。

```text
sky-common  →  sky-take-out  →  spring-boot-starter-parent
我自己          我的直接父工程      根工程继承的上一级配置
```

### 第 11～15 行　说清楚这个模块自己叫什么

```xml
    <modelVersion>4.0.0</modelVersion>

    <!-- 公共模块。以后在这里放统一返回结果、常量和工具类。 -->
    <artifactId>sky-common</artifactId>

```

第 11 行指定 POM 模型版本。第 12、15 行是分段的空行。第 13 行注释说明公共模块准备存放什么。第 14 行已经写在 `</parent>` 外面，因此这次的 `artifactId` 指当前模块自己，填 `sky-common`。

它自己的组名和版本沿用父工程的 `com.sky` 和 `1.0-SNAPSHOT`。模块的完整坐标就成了 **`com.sky:sky-common:1.0-SNAPSHOT`**。第 04 课的服务模块会用这组值引用公共模块。

### 第 16～23 行　把上节课约定好的 Lombok 用起来

```xml
    <dependencies>
        <!-- 沿用 CQWM 的 Lombok 依赖，版本由父工程指定。 -->
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
        </dependency>
    </dependencies>
</project>
```

| 子文件行号 | 这一行在做什么？ |
| --- | --- |
| 16 | `dependencies` 直接放在 `project` 下，开始列出这个模块需要的库。 |
| 17 | 注释说明下面为什么可以省略版本号。 |
| 18 | `dependency` 开始描述一个库。 |
| 19 | `org.projectlombok` 指明发布这个库的组。 |
| 20 | `lombok` 指明组里的具体构件。这是本文件第三个 `artifactId`。 |
| 21 | `</dependency>` 结束这一条 Lombok 声明。 |
| 22 | `</dependencies>` 结束当前模块的直接依赖列表。 |
| 23 | `</project>` 与第 2～4 行的开始标签配对，子文件到这里写完。 |

**为什么没有 `<version>`？** 子模块声明需要 `org.projectlombok:lombok`，Maven 会沿用根 POM 第 36～38 行为这个库约定的版本。第 38 行的 `${lombok}` 取自第 29 行，所以最后用的是 `1.18.30`。[回看上一课的版本取值过程](../答疑/01_第27至41行_Lombok版本怎么传给子模块.md)。

CQWM 原文件还列出了其他库。本阶段先按完成版引入 Lombok，后续写到相应的公共类时再讲其他依赖。

## 第三步　回到上节课的根 pom.xml，登记目录

现在切回[手写根 pom.xml](../../../../学习仿照cqwm项目/pom.xml)，找到第 23～25 行。保留现有的 `<modules>` 和 `</modules>`，把中间那句 `<!-- 第一次练习在这里添加 sky-common。 -->` 换成 `<module>sky-common</module>`。改完这块就是下面的样子。

```xml
    <!-- 每完成一个子模块的 pom.xml，就在下面登记它的目录名。 -->
    <modules>
        <module>sky-common</module>
    </modules>
```

`modules` 是整个清单，`module` 是其中一项。这里的 `sky-common` 表示从根文件所在目录出发，进入同名子目录读取它的 `pom.xml`。所以这里直接填目录名，三个坐标已经写在子文件的 `parent` 里了。

**把这两个方向连起来读一遍。**

```text
从根工程看    sky-take-out  ── modules ──→  sky-common     一起构建谁？
从子模块看    sky-common    ── parent  ──→  sky-take-out   继承谁的配置？
```

下一课继续[第 03 课手写版 · 添加第二个子模块 sky-pojo](03_手写练习逐行精讲_sky-pojo.pom.xml.md)。
