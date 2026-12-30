# 第 01 课 · 父工程怎么找到三个模块？

[学习目录](../../../00_学习目录.md) · [操作首页](../00_新建基础后端.md) · [文件说明](../pom.xml.md) · [CQWM 原文件](../../../../../../cwy_java_cqwm/pom.xml)

**本课文件**　[`cwy_kehuduan/pom.xml`](../../../../../pom.xml) 是完成版。请在[练习根 pom.xml](../../../../学习仿照cqwm项目/pom.xml)里动手。

**今天只添加一个公共模块 `sky-common`。** 先看父工程现在能找到几个模块，再去[第 02 课](02_公共代码放在哪里_sky-common.pom.xml.md)亲手添加第一个。两个窗口都可能显示 `sky-take-out`，要看文件所在目录来区分。

## 1. 先看到一个项目

1. 在 IDEA 里点 **File → Open**，选 `E:\客户端开发\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\pom.xml`。按提示选 **Open as Project → New Window**。若完成版已打开，保留它的窗口供对照。
2. 按 **Alt + 1**，左侧视图选 **Project**。确认这份 `pom.xml` 所在的文件夹叫 `学习仿照cqwm项目`。初始状态只有这份 POM，IDEA 可能另建隐藏配置目录。
3. 点 **View → Tool Windows → Maven**，展开 **sky-take-out → Lifecycle**，双击 **validate**。如果没有 Maven 工具窗口，右键练习根 `pom.xml`，选 **Add as Maven Project**，等待导入完成。
4. 观察运行窗口。第一次只会看到 `Building sky-take-out 1.0-SNAPSHOT`，结尾是 `BUILD SUCCESS`。这一步检查 Maven 能否读取项目定义，暂时不会启动后端。

## 2. 为什么 Maven 只看到一个项目

Maven 负责管理依赖、编译和打包，它从 `pom.xml` 读取工程信息。按 **Ctrl + F** 搜索 `<modules>`，你会看到下面这三行。

```xml
<modules>
    <!-- 第一次练习在这里添加 sky-common。 -->
</modules>
```

`modules` 是一起构建的目录清单。现在中间只有一条注释，所以只有根工程参与。就算你在旁边新建 `sky-common` 文件夹，Maven 也不会自动把它加入清单。

## 3. 先认清两个方向

| 在哪里写 | 解决什么问题 | 第一次要填什么 |
| --- | --- | --- |
| 根 `pom.xml` 的 `modules` | 构建时要去哪个目录找子工程？ | `sky-common`，相对于这份根 POM 的目录名 |
| `sky-common/pom.xml` 的 `parent` | 这个模块继承哪一份构建配置？ | `com.sky`、`sky-take-out`、`1.0-SNAPSHOT` |

根 POM 自己也有一个 `parent`，它指向 Spring Boot。子模块要继承本项目的 `sky-take-out`，所以要找根 POM 里 **`</parent>` 下面**的三项坐标。

**现在去[第 02 课 · 添加 sky-common](02_公共代码放在哪里_sky-common.pom.xml.md)。** 先建子文件，再回到这里把注释换成一行 `module`。成功后，运行窗口会从一个项目变成两个。

## 三个模块都加完以后，父 POM 长什么样

下面是第 04 课结束后的完整对照。第一次只添加 `sky-common`，其余两个目录在各自课程中建立后再登记。

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <!-- 当前 POM 使用的模型版本。 -->
    <modelVersion>4.0.0</modelVersion>

    <!-- 从 Spring Boot 父工程继承依赖和构建插件的版本配置。 -->
    <parent>
        <artifactId>spring-boot-starter-parent</artifactId>
        <groupId>org.springframework.boot</groupId>
        <version>2.7.3</version>
    </parent>

    <!-- 三个子模块通过组名、项目名和版本号找到这份父 POM。 -->
    <groupId>com.sky</groupId>
    <artifactId>sky-take-out</artifactId>
    <!-- 根工程负责组织模块，自己不生成业务 JAR。 -->
    <packaging>pom</packaging>
    <version>1.0-SNAPSHOT</version>

    <!-- Maven 从当前目录出发，依次查找三个子目录中的 pom.xml。 -->
    <modules>
        <module>sky-common</module>
        <module>sky-pojo</module>
        <module>sky-server</module>
    </modules>

    <!-- 和 CQWM 一样，集中保存 Lombok 版本号。 -->
    <properties>
        <lombok>1.18.30</lombok>
    </properties>

    <!-- 这里只约定版本。子模块在自己的 dependencies 中声明使用 Lombok。 -->
    <dependencyManagement>
        <dependencies>
            <dependency>
                <groupId>org.projectlombok</groupId>
                <artifactId>lombok</artifactId>
                <version>${lombok}</version>
            </dependency>
        </dependencies>
    </dependencyManagement>
</project>
```

## 把第一个模块读一遍

读到 `<module>sky-common</module>`，从当前 `pom.xml` 所在目录向下找，就得到 `学习仿照cqwm项目/sky-common/pom.xml`。后两个模块同理。

| 看到的名字 | 它回答什么 |
| --- | --- |
| `学习仿照cqwm项目` | 硬盘上在哪个工程目录里练习？ |
| `com.sky`、`sky-take-out`、`1.0-SNAPSHOT` | Maven 用哪三个值标识这份父工程？子模块要原样写进自己的 `parent` |
| `spring-boot-starter-parent`、`2.7.3` | 这份父工程又从哪里继承 Spring Boot 的版本配置？ |
| `4.0.0` | 这份 XML 使用的 Maven 项目模型版本，和 Spring Boot 的版本分开看 |

## 版本写一次，为什么下一课还要写依赖

`<properties>` 给 `lombok` 这个名字赋值 `1.18.30`。`dependencyManagement` 通过 `${lombok}` 读取它，约定各模块使用的版本。某个模块要真正使用 Lombok，还要在自己的 `dependencies` 中声明。

原 POM 还约定了数据库、分页和支付等库的版本。这一步只抄当前用到的 Lombok 管理项，保留原工程的写法。

**动手检查**　如果还没有练习就看见了三个模块，核对打开的路径。完成版和手写项目各自有一份根 POM。

[← 学习目录](../../../00_学习目录.md) · [第 02 课 · 添加 sky-common →](02_公共代码放在哪里_sky-common.pom.xml.md)
