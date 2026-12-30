# pom.xml · 组织三个模块

[第 01 课 · 父工程怎么找到三个模块？](从零开始/01_父工程怎么找到三个模块_pom.xml.md) · [S01 操作首页](00_新建基础后端.md)

[开发项目文件](../../../../pom.xml) 与 [CQWM 原文件](../../../../../cwy_java_cqwm/pom.xml) 共用相对路径 `pom.xml`。

## 打开文件先找三组名字

手写练习也有[自己的根 POM](../../../学习仿照cqwm项目/pom.xml)。开始时 `modules` 里只有一条提示注释。每完成一个子模块，在这里登记它的目录名，再从练习根工程运行 `validate`。完成版中的三行 `module` 是最终对照。

1. `parent` 中的 `org.springframework.boot:spring-boot-starter-parent:2.7.3` 给整个项目提供 Spring Boot 基础配置。
2. 根项目的 `com.sky:sky-take-out:1.0-SNAPSHOT` 是三个子模块共同引用的父坐标。`packaging` 写 `pom`，这层只负责构建组织和继承。
3. `modules` 的三个值来自根目录下的三个文件夹。构建根工程时，Maven 读取这里的列表，再找各目录下的 `pom.xml`。

## 怎样检查

在 IDEA 的 Maven 窗口展开 `sky-take-out`。依次打开下面三个模块的 POM，检查各自的 `parent` 是否引用第二组坐标。再搜索 `lombok`，沿着 `dependencyManagement` 中的版本表达式找到 `properties` 下的 `1.18.30`。

## 对照阅读

[sky-common/pom.xml](sky-common/pom.xml.md) · [sky-pojo/pom.xml](sky-pojo/pom.xml.md) · [sky-server/pom.xml](sky-server/pom.xml.md)
