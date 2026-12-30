# 第 02 课 · 公共代码放在哪里？

**手写练习请看[第 02 课手写版 · 亲手建第一个子模块 sky-common](02_手写练习逐行精讲_sky-common.pom.xml.md)。** 逐段写完子模块的 POM，再回到根 POM 登记目录即可。

[学习目录](../../../00_学习目录.md) · [操作首页](../00_新建基础后端.md) · [文件说明](../sky-common/pom.xml.md) · [CQWM 原文件](../../../../../../cwy_java_cqwm/sky-common/pom.xml)

**本课文件**　[`cwy_kehuduan/sky-common/pom.xml`](../../../../../sky-common/pom.xml) 供对照。你要在 `AI_Skills/学习仿照cqwm项目/` 里新建 `sky-common/pom.xml`，再给[练习根 POM](../../../../学习仿照cqwm项目/pom.xml)添加一行。

以后员工登录和查询店铺状态都会返回结果。如果两处都需要表示“成功”和“失败”，这段公共代码放在哪儿？

看看 CQWM 的 [Result.java](../../../../../../cwy_java_cqwm/sky-common/src/main/java/com/sky/result/Result.java)。它定义了 `code`、`msg` 和 `data`。不同接口都能拿它包装结果。**这就是 `sky-common` 的一种用途。** 今天只把这个模块建出来，暂时不用写 `Result.java`。

## 1. 在练习根目录里建一个文件夹

1. 在第 01 课打开的练习窗口按 **Alt + 1**，切到 **Project** 视图。右键包含练习根 POM 的最上层目录，选 **New → Directory**，输入 `sky-common`。
2. 右键新建的 **sky-common → New → File**，输入 `pom.xml`。如果弹出添加 Maven 工程的提示，先写完文件，再从根工程刷新。
3. 核对左侧目录树。两份文件同名，位置不同。根文件保留，接下来写的是缩进最深的那一份。

```text
学习仿照cqwm项目/
├── pom.xml             已有，稍后只加一行
└── sky-common/
    └── pom.xml         刚新建，先写这一份
```

## 2. 写子模块的 pom.xml

对照下方内容分三段写。第一段从 XML 文件头写到 `</parent>`，说明自己继承谁。第二段写 `modelVersion` 和模块自己的 `artifactId`。第三段写 `dependencies`，最后用 `</project>` 收尾。按 **Ctrl + S** 保存。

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

    <!-- 公共模块。以后在这里放统一返回结果、常量和工具类。 -->
    <artifactId>sky-common</artifactId>

    <dependencies>
        <!-- 沿用 CQWM 的 Lombok 依赖，版本由父工程指定。 -->
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
        </dependency>
    </dependencies>
</project>
```

## 3. 回到根 pom.xml，只加一行

打开[练习根 POM](../../../../学习仿照cqwm项目/pom.xml)，按 **Ctrl + F** 搜索 `<modules>`。把中间那条提示注释替换为 `<module>sky-common</module>`。外面的 `<modules>` 和 `</modules>` 各保留一份。

```xml
<modules>
    <module>sky-common</module>
</modules>
```

从根文件所在的位置往下走，Maven 现在会去读 `sky-common/pom.xml`。如果这里写成 `sky-pojo`，它会去找另一个还没建的目录。

## 4. 亲眼确认添加成功

按 **Ctrl + S**。在 **Maven** 窗口点刷新，展开**根工程**的 **sky-take-out → Lifecycle**，双击 **validate**。对照第 01 课的结果，这次应多出 `Building sky-common`。

```text
Building sky-take-out 1.0-SNAPSHOT  [1/2]
Building sky-common 1.0-SNAPSHOT    [2/2]
BUILD SUCCESS
```

| 看到的现象 | 先查这里 |
| --- | --- |
| 仍然只有 `sky-take-out` | 根 POM 的 `module` 是否还写在 `<!-- -->` 注释里，是否已保存 |
| 只有 `sky-common` | 检查是否双击了子模块的 `validate`，回到根工程再执行一次 |
| 提示 `Child module ... does not exist` | 对照目录树，确保子目录名和 `module` 的内容完全一致，且目录内确有 `pom.xml` |
| 提示 `Non-resolvable parent POM` | 先看报错里的父坐标。若是 `com.sky:sky-take-out`，核对子模块 `parent` 的三项值及文件位置 |

**第一次练习到这里就完成了。** 保存这两份文件后说“下一步”，我会检查你写的父子关系，再继续添加 `sky-pojo`。

## 回头看，三个 artifactId 分别代表谁

在编辑器里依次选中子 POM 的三个 `artifactId`，看看各自的外层标签。

| 位置 | 读法 |
| --- | --- |
| `parent` 里的 `sky-take-out` | 我继承哪个项目的配置？ |
| `project` 直接包含的 `sky-common` | 我自己叫什么？ |
| `dependency` 里的 `lombok` | 我要用哪一个库？ |

子模块没有另写自己的 `groupId` 和 `version`，沿用父工程的值。于是这个模块的完整坐标就是 `com.sky:sky-common:1.0-SNAPSHOT`。第 04 课会在服务模块里用到这一组值。

**动手检查**　把这份 POM 和[根 POM](../pom.xml.md)左右分屏。左边找到根工程自己的三项坐标，右边找到 `parent` 里的三项。逐项比对，尤其留意 `sky-take-out` 中的连字符。

[← 第 01 课](01_父工程怎么找到三个模块_pom.xml.md) · [第 03 课 · 为什么单独放数据对象？ →](03_为什么单独放数据对象_sky-pojo.pom.xml.md)
