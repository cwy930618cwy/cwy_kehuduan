# S03 · pom.xml 怎样参与用户管理？

[完成版入口](00_用户管理.md) · [打开项目源码](../../../../pom.xml) · [手写目录](从零开始/00_手写练习目录.md)

`pom.xml`

根工程统一管理 PageHelper 启动器的版本。Maven 构建模块时读取此文件。

## 对照 CQWM

[pom.xml](../../../../../cwy_java_cqwm/pom.xml)

CQWM 根 POM 的 pagehelper 属性值为 1.3.0。这里沿用同样的 property 和 dependencyManagement。

## 从哪里进入

在 IDEA 中使用「导航 → 文件」，按上面的模块路径打开 `pom.xml`。从 properties 找版本，沿着版本占位符找到 dependency，再到 sky-server 里看实际引用。

**关联文件**　[pom.xml](sky-server/pom.xml.md) → [application.yml](sky-server/src/main/resources/application.yml.md)

## 按代码顺序读

### [01　单独记住分页插件的版本](从零开始/01_手写练习逐行精讲_pom.xml_单独记住分页插件的版本.md)

假设有 23 个用户，每页只看 10 个。CQWM 用 PageHelper 算出每页对应哪些记录。先把依赖版本放在和参考项目相同的位置。

- 第 32 行　注释提醒我们版本取自 CQWM 的父 POM。这里只是说明文字。
- 第 33 行　pagehelper 是属性名，1.3.0 是启动器版本。以后读到 ${pagehelper}，Maven 就代入这个值。

现在只记下了一个版本号。和 S01 的 lombok 属性一样，它还没有把任何类加进 Java。

### [02　在父工程登记 PageHelper](从零开始/02_手写练习逐行精讲_pom.xml_在父工程登记 PageHelper.md)

子模块怎样只写名字、不重复填写版本？先由父工程把这三个坐标绑在一起。

- 第 44～45 行　dependency 开始声明一个被管理的依赖，与 Lombok 的 dependency 平级。
- 第 46～47 行　groupId 指发布组织，artifactId 精确到分页启动器。
- 第 48～49 行　version 引用上一课的属性，结束标签只关这一个依赖。

这段放在 dependencyManagement 里。下一课的子模块按相同的 groupId 和 artifactId 找到它。
