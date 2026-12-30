# sky-server 为什么多了两个依赖？

[回到小明登录案例](../00_先跑通一次登录.md) · [查看完成版源码](../../../../../sky-server/pom.xml)

对应项目中的 `sky-server/pom.xml`。[CQWM 同路径原文件](../../../../../../cwy_java_cqwm/sky-server/pom.xml)

打开完成版的 `sky-server/pom.xml`，按 `Ctrl + F` 查 `mybatis`。Maven 构建时解析依赖，后端启动时使用这些库。

| 依赖 | 在本例中做什么 |
| --- | --- |
| `mybatis-spring-boot-starter:2.2.0` | 把 Spring 与 MyBatis 连起来，支持 Mapper、XML 映射和数据源 |
| `mysql-connector-java` | JDBC 驱动负责与 MySQL 通信。版本跟随 Spring Boot 父工程，本机解析为 8.0.30 |

驱动的 `runtime` 表示运行时需要它。业务源码调用的是 Mapper 接口，不需要直接导入 MySQL 驱动类。

在 IDEA 里重新加载根工程的 Maven 项目，才能让编辑器识别 `@Mapper` 等类型。本机数据库由小皮启动，完成版通过 [xiaopi.yml](../数据库/小皮从零开始/08_让Java连接小皮.md) 选中 `cwy_mysql`。

**顺着代码看**　[application.yml](../sky-server/src/main/resources/application.yml.md) → [UserMapper.java](../sky-server/src/main/java/com/sky/mapper/UserMapper.java.md)
