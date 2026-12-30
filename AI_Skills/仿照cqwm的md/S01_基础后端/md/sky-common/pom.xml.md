# sky-common/pom.xml · 公共代码模块

[第 02 课 · 公共代码放在哪里？](../从零开始/02_公共代码放在哪里_sky-common.pom.xml.md) · [S01 操作首页](../00_新建基础后端.md)

[开发项目文件](../../../../../sky-common/pom.xml) 与 [CQWM 原文件](../../../../../../cwy_java_cqwm/sky-common/pom.xml) 共用相对路径 `sky-common/pom.xml`。

## 谁使用它

Maven 通过根 POM 的 `<module>sky-common</module>` 找到本文件。服务模块在 `dependencies` 中引用它，后续就能用这里的 `Result` 等公共类。当前模块没有启动类。

## 怎样检查

找到 `parent` 后面单独的 `artifactId`，应该是 `sky-common`。组名 `com.sky` 和版本 `1.0-SNAPSHOT` 从父工程继承。再打开服务模块 POM 的第一个依赖，三个值应完全吻合。当前没有公共类时，这个模块仍能参与构建。

## 对照阅读

[pom.xml](../pom.xml.md) · [sky-server/pom.xml](../sky-server/pom.xml.md)
