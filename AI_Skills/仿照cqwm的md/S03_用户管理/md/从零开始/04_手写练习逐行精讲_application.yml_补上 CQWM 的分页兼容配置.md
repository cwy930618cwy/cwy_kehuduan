# S03 · 04　补上 CQWM 的分页兼容配置

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/resources/application.yml) · [完成版源码](../../../../../sky-server/src/main/resources/application.yml) · [文件说明](../sky-server/src/main/resources/application.yml.md)

**给 MyBatis 接入分页**　S02B 可以正常启动，新加分页启动器却可能报 PageHelperAutoConfiguration 依赖成环。CQWM 的 application.yml 第 8 行已有同一配置。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\application.yml
```

1. 展开 `sky-server → src → main → resources`，双击 `application.yml`。
2. 打开手写 sky-server 的 resources/application.yml。找到已有的顶格 spring:，在它下面插入，和 datasource、sql 或 config 平级。

## 这次只写这一段

```yaml
  main:
    # 沿用 CQWM 配置，兼容 PageHelper 1.3.0 自动配置中的循环依赖。
    allow-circular-references: true
```

## 逐行读懂

表中行号对照上方链接里的完成版 `application.yml` 第 18～20 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 18 | main 是 Spring Boot 启动阶段读取的设置。缩进两个空格。 |
| 19 | 这里记录依赖版本，方便以后升级时回头看。 |
| 20 | 缩进四个空格。这个开关让 Spring 尝试处理可解析的循环依赖，作用于整个应用，不仅是 PageHelper。 |

**把它放进这次操作里看**　本课保持与参考工程相同的 Spring Boot 2.7.3 和分页启动器 1.3.0。保留原有 8081、数据源、会话和 SQL 初始化设置。不要另写第二个 spring。

**对照出处**　[application.yml](../../../../../../cwy_java_cqwm/sky-server/src/main/resources/application.yml)

---

[上一课 · 让运行后端的模块用上分页](03_手写练习逐行精讲_sky-server.pom.xml_让运行后端的模块用上分页.md) · **[下一课 · 把总条数和本页记录装在一起](05_手写练习逐行精讲_PageResult.java_把总条数和本页记录装在一起.md)**
