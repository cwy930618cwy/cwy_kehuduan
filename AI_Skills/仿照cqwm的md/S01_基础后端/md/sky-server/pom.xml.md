# sky-server/pom.xml · 后端依赖与打包

本页记录 S01 的依赖。完成版在 S02 追加了密码处理库，见 [S02 第 05 课](../../../S02_注册登录/md/从零开始/05_手写练习逐行精讲_sky-server.pom.xml.md)。

[第 04 课 · 后端怎么用上其他模块？](../从零开始/04_后端怎么用上其他模块_sky-server.pom.xml.md) · [S01 操作首页](../00_新建基础后端.md)

[开发项目文件](../../../../../sky-server/pom.xml) 与 [CQWM 原文件](../../../../../../cwy_java_cqwm/sky-server/pom.xml) 共用相对路径 `sky-server/pom.xml`。

## 谁使用它

IDEA 导入 Maven 时根据本文件准备 `sky-server` 的编译和运行类路径。`sky-common`、`sky-pojo` 的坐标分别来自另外两个子模块。Web 启动器带入内嵌 Tomcat，Lombok 生成日志字段。`spring-boot-maven-plugin` 在打包时处理可执行 JAR。

## 怎样检查

在 Maven 窗口展开 `sky-server → Dependencies`，对照两个本地模块的版本 `1.0-SNAPSHOT`，以及 Web 启动器的版本 `2.7.3`。若第 06 课的事务注解无法导入，沿着 `spring-boot-starter-data-redis → spring-data-redis → spring-tx` 检查依赖是否已解析。

## 对照阅读

[pom.xml](../pom.xml.md) · [sky-common/pom.xml](../sky-common/pom.xml.md) · [sky-pojo/pom.xml](../sky-pojo/pom.xml.md) · [sky-server/src/main/resources/application.yml](../sky-server/src/main/resources/application.yml.md) · [sky-server/src/main/java/com/sky/SkyApplication.java](../sky-server/src/main/java/com/sky/SkyApplication.java.md)
