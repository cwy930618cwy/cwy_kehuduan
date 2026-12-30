# S03 · application.yml 怎样参与用户管理？

[完成版入口](../../../../00_用户管理.md) · [打开项目源码](../../../../../../../../sky-server/src/main/resources/application.yml) · [手写目录](../../../../从零开始/00_手写练习目录.md)

`sky-server/src/main/resources/application.yml`

启动时读取的 Spring 配置。分页插件需要的兼容项放在 spring.main 下。

## 对照 CQWM

[application.yml](../../../../../../../../../cwy_java_cqwm/sky-server/src/main/resources/application.yml)

参考工程第 8 行同样允许解析循环依赖。保持本课原有的 MySQL 连接、8081 端口和 Session 配置。

## 从哪里进入

在 IDEA 中使用「导航 → 文件」，按上面的模块路径打开 `application.yml`。Spring Boot 2.7.3 启动时，PageHelper 1.3.0 的自动配置存在自身依赖。本项与原项目保持一致，影响整个应用，并非所有 Spring 工程都需要。

**关联文件**　[pom.xml](../../../pom.xml.md) → [AdminSessionInterceptor.java](../java/com/sky/interceptor/AdminSessionInterceptor.java.md)

## 按代码顺序读

### 本机联调的管理员开关

第 17～20 行的 `cwy.admin.require-admin-id` 从 `CWY_REQUIRE_ADMIN_ID` 取值，默认是 `false`。此时登录并且账号仍存在就能管理用户。如需限定一个账号，将 `CWY_REQUIRE_ADMIN_ID` 设为 `true`，同时把 `CWY_ADMIN_USER_ID` 设为该账号的数字编号。每次更改后重启 Java。详见 [完成版入口](../../../../00_用户管理.md)。

### [04　补上 CQWM 的分页兼容配置](../../../../从零开始/04_手写练习逐行精讲_application.yml_补上 CQWM 的分页兼容配置.md)

S02B 可以正常启动，新加分页启动器却可能报 PageHelperAutoConfiguration 依赖成环。CQWM 的 application.yml 第 8 行已有同一配置。

- 第 23 行　main 是 Spring Boot 启动阶段读取的设置。缩进两个空格。
- 第 24 行　这里记录依赖版本，方便以后升级时回头看。
- 第 25 行　缩进四个空格。这个开关让 Spring 尝试处理可解析的循环依赖，作用于整个应用，不仅是 PageHelper。

本课保持与参考工程相同的 Spring Boot 2.7.3 和分页启动器 1.3.0。保留原有 8081、数据源、会话和 SQL 初始化设置。不要另写第二个 spring。
