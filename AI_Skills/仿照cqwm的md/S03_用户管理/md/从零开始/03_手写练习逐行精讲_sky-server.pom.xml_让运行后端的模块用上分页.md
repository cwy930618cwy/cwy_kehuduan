# S03 · 03　让运行后端的模块用上分页

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/pom.xml) · [完成版源码](../../../../../sky-server/pom.xml) · [文件说明](../sky-server/pom.xml.md)

**给 MyBatis 接入分页**　真正调用 PageHelper.startPage 的代码放在 sky-server。这个模块必须自己声明使用分页启动器。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\pom.xml
```

1. 展开 `sky-server`，双击 `pom.xml`。
2. 切换到手写项目的 sky-server/pom.xml。搜 mybatis-spring-boot-starter，找到这一组的 `</dependency>`，在下一行、MySQL 驱动前插入。

## 这次只写这一段

```xml
        <!-- 给 MyBatis 查询加分页和总数统计。 -->
        <dependency>
            <groupId>com.github.pagehelper</groupId>
            <artifactId>pagehelper-spring-boot-starter</artifactId>
        </dependency>
```

## 逐行读懂

表中行号对照上方链接里的完成版 `pom.xml` 第 47～51 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 47～48 | 直接放进 dependencies，和 MyBatis 那组相邻。 |
| 49～50 | 两个名字与父工程完全一致。 |
| 51 | 版本已从父工程取得，这里直接结束。 |

**把它放进这次操作里看**　根 POM 管版本，sky-server 引用。原来的 MyBatis、MySQL 驱动和密码编码器都保留。

**对照出处**　[pom.xml](../../../../../../cwy_java_cqwm/sky-server/pom.xml)

---

[上一课 · 在父工程登记 PageHelper](02_手写练习逐行精讲_pom.xml_在父工程登记 PageHelper.md) · **[下一课 · 补上 CQWM 的分页兼容配置](04_手写练习逐行精讲_application.yml_补上 CQWM 的分页兼容配置.md)**
