# 第 03 课 · 为什么单独放数据对象？

**手写练习请看[第 03 课手写版 · 一步步写 sky-pojo/pom.xml](03_手写练习逐行精讲_sky-pojo.pom.xml.md)。**

[学习目录](../../../00_学习目录.md) · [操作首页](../00_新建基础后端.md) · [文件说明](../sky-pojo/pom.xml.md) · [CQWM 原文件](../../../../../../cwy_java_cqwm/sky-pojo/pom.xml)

**本课文件**　[`cwy_kehuduan/sky-pojo/pom.xml`](../../../../../sky-pojo/pom.xml) 供对照。手写位置为 `AI_Skills/学习仿照cqwm项目/sky-pojo/pom.xml`。

员工登录时，浏览器发来的用户名该用什么接收？查到的员工记录和最后发回去的登录结果，保存的字段一样吗？

CQWM 把这些用途不同的数据类集中放在 `sky-pojo`。先看下面三个原文件的名字，**这一课只建装这些类的模块**。

| 后面会用到的文件 | 它装什么 |
| --- | --- |
| [dto/EmployeeLoginDTO.java](../../../../../../cwy_java_cqwm/sky-pojo/src/main/java/com/sky/dto/EmployeeLoginDTO.java) | 请求传入的 `username` 和 `password` |
| [entity/Employee.java](../../../../../../cwy_java_cqwm/sky-pojo/src/main/java/com/sky/entity/Employee.java) | 从数据库查到的员工记录 |
| [vo/EmployeeLoginVO.java](../../../../../../cwy_java_cqwm/sky-pojo/src/main/java/com/sky/vo/EmployeeLoginVO.java) | 登录成功后给调用方的员工信息和令牌 |

## 在 IDEA 里怎么建

1. 在练习窗口中右键根目录，选 **New → Directory**，输入 `sky-pojo`。它与 `sky-common` 平级。
2. 右键 **sky-pojo → New → File**，输入 `pom.xml`。它与上一课的文件很像。这次先试着自己写出 `parent` 和本模块的 `artifactId`，再对照下面的完整内容。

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

    <!-- 数据模型模块。以后在这里放请求对象、实体和返回对象。 -->
    <artifactId>sky-pojo</artifactId>

    <dependencies>
        <!-- 以后给数据类生成常用方法，版本从父工程继承。 -->
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
        </dependency>
    </dependencies>
</project>
```

## 把第二个模块加入构建

保存子 POM，打开[练习根 POM](../../../../学习仿照cqwm项目/pom.xml)，在 `<module>sky-common</module>` 后面新增一行 `<module>sky-pojo</module>`。保留原有的 `sky-common`。刷新 Maven，在根工程运行 **Lifecycle → validate**，确认依次出现 `sky-take-out`、`sky-common`、`sky-pojo`，最后显示 `BUILD SUCCESS`。

## 用一个返回值区分两个模块

在 CQWM 的 [EmployeeController.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/EmployeeController.java) 里搜 `Result<EmployeeLoginVO>`。从外往里读。

- 外层 `Result` 负责统一表示请求是否成功，放在 `sky-common`。
- 里面的 `EmployeeLoginVO` 负责表示员工登录成功后具体返回哪些字段，放在 `sky-pojo`。

两者由服务模块在使用时组合。你可以打开上一课的 POM 和这一份对照，两个模块各自继承同一个父工程，彼此没有声明依赖。

**动手检查**　确认当前模块自己的名字是 `sky-pojo`。如果直接复制上一课的 POM，最容易漏改这一行，结果两个模块拥有同一个坐标。

[← 第 02 课](02_公共代码放在哪里_sky-common.pom.xml.md) · [第 04 课 · 后端怎么用上其他模块？ →](04_后端怎么用上其他模块_sky-server.pom.xml.md)
