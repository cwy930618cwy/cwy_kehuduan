# 第 05 课 · 浏览器应该访问哪个端口？

**手写练习请看[第 05 课手写版 · 逐行写 application.yml](05_手写练习逐行精讲_application.yml.md)。**

[学习目录](../../../00_学习目录.md) · [操作首页](../00_新建基础后端.md) · [文件说明](../sky-server/src/main/resources/application.yml.md) · [CQWM 原文件](../../../../../../cwy_java_cqwm/sky-server/src/main/resources/application.yml)

**本课文件**　[`cwy_kehuduan/sky-server/src/main/resources/application.yml`](../../../../../sky-server/src/main/resources/application.yml) 供对照。手写位置为 `AI_Skills/学习仿照cqwm项目/sky-server/src/main/resources/application.yml`。

浏览器访问 `http://localhost:8080/` 时，`localhost` 表示这台电脑，`8080` 是浏览器要连接的端口。这一课只需要从原项目配置文件开头取出 `server.port`。

## 在 IDEA 里怎么建

1. 在 **Project** 视图右键 **sky-server → New → Directory**，依次建好 `src`、`main`、`resources`。如果 IDEA 已经列出 `src/main/resources`，可以直接选中它。已有目录就展开，避免重复创建。
2. 右键 **resources → New → File**，输入 `application.yml`。
3. 用空格缩进。把 `port` 放在 `server` 的下一层。

## 这一步的完整文件

```yaml
# 内嵌服务器的配置。
server:
  # 沿用 CQWM 的 HTTP 端口，前面有两个空格。
  port: 8080
```

## 这两行是怎么读的

`server` 是一组服务器设置，`port` 是这组设置下的一个值。两级连起来就叫 `server.port`。`8080` 来自 CQWM 的同名文件。Spring Boot 启动时读取这份配置，内嵌 Tomcat 按它监听端口。

**只写上面这部分就够了。** 原文件后面还选择了 `dev` 环境，并从其他位置引用数据库等参数。当前没有这些业务依赖，也不用新建 `application-dev.yml`。

## 做一次能证明配置生效的小实验

第 06 课运行成功后再回来做。单看 `8080` 难以判断配置有没有被读取，因为 Tomcat 在这个示例中默认也会使用它。

1. 点红色停止按钮，把练习项目里的 `8080` 暂时改为一个空闲端口，例如 `8081`。这里只改自己的文件。
2. 重新运行 `SkyApplication`，在控制台找到 `Tomcat started` 那一行，检查端口是否变为 `8081`。浏览器也改为访问 `http://localhost:8081/`。
3. 停止应用，把配置改回 `8080`，再运行一次。此时日志也应回到 `8080`。

如果端口始终不变，先检查文件是否在 `sky-server/src/main/resources/` 中，然后检查 `port` 前是否有两个空格，以及运行参数里有无指定其他端口。

[← 第 04 课](04_后端怎么用上其他模块_sky-server.pom.xml.md) · [第 06 课 · 点击运行后谁启动后端？ →](06_点击运行后谁启动后端_SkyApplication.java.md)
