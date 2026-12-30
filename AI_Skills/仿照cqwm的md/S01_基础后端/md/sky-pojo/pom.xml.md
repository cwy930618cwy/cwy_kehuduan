# sky-pojo/pom.xml · 数据模型模块

[第 03 课 · 为什么单独放数据对象？](../从零开始/03_为什么单独放数据对象_sky-pojo.pom.xml.md) · [S01 操作首页](../00_新建基础后端.md)

[开发项目文件](../../../../../sky-pojo/pom.xml) 与 [CQWM 原文件](../../../../../../cwy_java_cqwm/sky-pojo/pom.xml) 共用相对路径 `sky-pojo/pom.xml`。

## 谁使用它

Maven 从根 POM 的模块列表找到 `sky-pojo`。服务模块依赖它，用这里的 DTO 接收请求，用实体表示记录，用 VO 组织返回数据。

## 怎样检查

在本模块 POM 搜索 `artifactId`。父工程名为 `sky-take-out`，当前模块名为 `sky-pojo`，名字不同。`lombok` 从父 POM 取得版本。再去服务模块核对第二个内部依赖，其完整坐标为 `com.sky:sky-pojo:1.0-SNAPSHOT`。

## 对照阅读

[pom.xml](../pom.xml.md) · [sky-server/pom.xml](../sky-server/pom.xml.md)
