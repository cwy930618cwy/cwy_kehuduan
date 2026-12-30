# sky-server/src/main/resources/application.yml · 服务端口

[第 05 课 · 浏览器应该访问哪个端口？](../../../../从零开始/05_浏览器应该访问哪个端口_application.yml.md) · [S01 操作首页](../../../../00_新建基础后端.md)

[开发项目文件](../../../../../../../../sky-server/src/main/resources/application.yml) 与 [CQWM 原文件](../../../../../../../../../cwy_java_cqwm/sky-server/src/main/resources/application.yml) 共用相对路径 `sky-server/src/main/resources/application.yml`。

## 谁读取端口

`SkyApplication.main` 调用 `SpringApplication.run`。Spring Boot 在启动时读取资源目录里的 `application.yml`，将 `server` 下的 `port` 作为内嵌服务器的监听端口。`8080` 来自 CQWM 同名配置开头两行。

## 怎样检查

在 IDEA 中确认 `resources` 和 `java` 目录都位于 `src/main` 之下，配置文件直接放在 `resources` 里。运行后查看 `Tomcat started` 所在行，再按第 05 课把端口临时改为 `8081` 并重启。观察结果后恢复 `8080`。

## 对照阅读

[sky-server/pom.xml](../../../../sky-server/pom.xml.md) · [sky-server/src/main/java/com/sky/SkyApplication.java](../../../../sky-server/src/main/java/com/sky/SkyApplication.java.md)
