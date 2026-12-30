# S03 · 01　单独记住分页插件的版本

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/pom.xml) · [完成版源码](../../../../../pom.xml) · [文件说明](../pom.xml.md)

**给 MyBatis 接入分页**　假设有 23 个用户，每页只看 10 个。CQWM 用 PageHelper 算出每页对应哪些记录。先把依赖版本放在和参考项目相同的位置。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\pom.xml
```

1. 展开 `AI_Skills → 学习仿照cqwm项目`，双击 `pom.xml`。
2. 打开手写项目最外层的 pom.xml。在 `<properties>` 里找到 `</lombok>`，在它下一行、`</properties>` 上方插入。

## 这次只写这一段

```xml
        <!-- 沿用 CQWM 的分页插件版本。 -->
        <pagehelper>1.3.0</pagehelper>
```

## 逐行读懂

表中行号对照上方链接里的完成版 `pom.xml` 第 32～33 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 32 | 注释提醒我们版本取自 CQWM 的父 POM。这里只是说明文字。 |
| 33 | pagehelper 是属性名，1.3.0 是启动器版本。以后读到 ${pagehelper}，Maven 就代入这个值。 |

**把它放进这次操作里看**　现在只记下了一个版本号。和 S01 的 lombok 属性一样，它还没有把任何类加进 Java。

**对照出处**　[pom.xml](../../../../../../cwy_java_cqwm/pom.xml)

---

[手写目录](00_手写练习目录.md) · **[下一课 · 在父工程登记 PageHelper](02_手写练习逐行精讲_pom.xml_在父工程登记 PageHelper.md)**
