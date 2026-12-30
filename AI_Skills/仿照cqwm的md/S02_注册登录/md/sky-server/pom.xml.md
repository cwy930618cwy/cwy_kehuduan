# pom.xml · 密码处理工具从哪里来？

[第 05 课 · 写法和逐行讲解](../从零开始/05_手写练习逐行精讲_sky-server.pom.xml.md) · [S02 操作首页](../00_账号密码注册登录.md)

## 文件位置与原项目对照

[完成版](../../../../../sky-server/pom.xml) 与 [CQWM 原文件](../../../../../../cwy_java_cqwm/sky-server/pom.xml) 共用相对路径 `sky-server/pom.xml`。

这个 POM 与 CQWM 的服务模块同路径。本课给本地账号增加密码编码器，未引入微信、整套安全登录页面或新的数据库依赖。

## 谁使用它

IDEA 或 Maven 导入 `sky-server` 时解析这条依赖。业务实现直接使用其中的密码编码器。

[UserServiceImpl.java](../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java.md)

## 值从哪里来

坐标为 `org.springframework.security:spring-security-crypto:5.5.8`，使用本机已有版本。省略 `scope` 时取默认值 `compile`。其他依赖沿用 S01。

## 在 IDEA 里从哪里读

在完成版窗口按两次 Shift，搜索 `pom.xml`，选择 `sky-server` 下的文件。在 `spring-boot-starter-web` 和 Lombok 之间找到新增的 `dependency`。再到 `UserServiceImpl` 查看同一库的导入。

下面是 S02 在 Web 依赖后追加的部分。

```xml
        <!-- 本地账号注册和登录用密码编码器，使用本机 Maven 仓库已有的版本。 -->
        <dependency>
            <groupId>org.springframework.security</groupId>
            <artifactId>spring-security-crypto</artifactId>
            <version>5.5.8</version>
        </dependency>
```
