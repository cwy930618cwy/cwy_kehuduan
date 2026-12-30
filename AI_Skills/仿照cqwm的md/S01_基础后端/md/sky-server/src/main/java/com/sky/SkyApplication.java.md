# sky-server/src/main/java/com/sky/SkyApplication.java · 后端启动入口

[第 06 课 · 点击运行后谁启动后端？](../../../../../../从零开始/06_点击运行后谁启动后端_SkyApplication.java.md) · [S01 操作首页](../../../../../../00_新建基础后端.md)

[开发项目文件](../../../../../../../../../../sky-server/src/main/java/com/sky/SkyApplication.java) 与 [CQWM 原文件](../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/SkyApplication.java) 共用相对路径 `sky-server/src/main/java/com/sky/SkyApplication.java`。

## 谁调用谁

| 位置 | 输入 | 作用和结果 |
| --- | --- | --- |
| `main` | Java 启动器提供的 `String[] args` | 运行入口，无输出参数，返回类型为 `void` |
| `SpringApplication.run` | 当前类的 `Class` 对象和 `args` | 建立应用上下文，读取配置并启动服务器。返回上下文，本例不保存 |
| `log.info` | 源码中的字符串 `"server started"` | 把启动确认写入日志，无返回值。`log` 由 Lombok 生成 |

## 怎样检查

在 `SpringApplication.run` 和 `log.info` 两行左侧各点一个断点，右键 `main` 选择 **Debug**。第一次暂停可查看 `args`，按 **F9** 继续。能停在第二个断点说明启动调用已返回。再按 **F9** 才会打印 `server started`。调试完点击断点取消。

## 对照阅读

[sky-server/pom.xml](../../../../../../sky-server/pom.xml.md) · [sky-server/src/main/resources/application.yml](../../../../../../sky-server/src/main/resources/application.yml.md)
