# S03 · 02　在父工程登记 PageHelper

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/pom.xml) · [完成版源码](../../../../../pom.xml) · [文件说明](../pom.xml.md)

**给 MyBatis 接入分页**　子模块怎样只写名字、不重复填写版本？先由父工程把这三个坐标绑在一起。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\pom.xml
```

1. 展开 `AI_Skills → 学习仿照cqwm项目`，双击 `pom.xml`。
2. 仍在根 pom.xml。搜 dependencyManagement，在现有 Lombok 那个 `</dependency>` 后、`</dependencies>` 前插入下面完整的一组。

## 这次只写这一段

```xml
            <!-- 管理分页版本，由 sky-server 引入。 -->
            <dependency>
                <groupId>com.github.pagehelper</groupId>
                <artifactId>pagehelper-spring-boot-starter</artifactId>
                <version>${pagehelper}</version>
            </dependency>
```

## 逐行读懂

表中行号对照上方链接里的完成版 `pom.xml` 第 44～49 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 44～45 | dependency 开始声明一个被管理的依赖，与 Lombok 的 dependency 平级。 |
| 46～47 | groupId 指发布组织，artifactId 精确到分页启动器。 |
| 48～49 | version 引用上一课的属性，结束标签只关这一个依赖。 |

**把它放进这次操作里看**　这段放在 dependencyManagement 里。下一课的子模块按相同的 groupId 和 artifactId 找到它。

**对照出处**　[pom.xml](../../../../../../cwy_java_cqwm/pom.xml)

---

[上一课 · 单独记住分页插件的版本](01_手写练习逐行精讲_pom.xml_单独记住分页插件的版本.md) · **[下一课 · 让运行后端的模块用上分页](03_手写练习逐行精讲_sky-server.pom.xml_让运行后端的模块用上分页.md)**
