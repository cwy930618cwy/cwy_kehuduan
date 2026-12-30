# 用 IDEA 启动 cwy_kehuduan 后端

**当前完成版已接入 MySQL。** 先看 [登录案例和启动步骤](仿照cqwm的md/S02B_登录状态与数据库/md/00_先跑通一次登录.md)。下文记录 S01 阶段的基础环境。

本指南用于启动 `E:\kehuduan\cwy_kehuduan` 下的 **S01 基础后端完成版**。当前阶段只需要 IDEA 和 JDK 17，暂时不用启动 MySQL、Redis、Nginx 或前端。

**已经导入过项目？** 直接打开 [SkyApplication.java](../sky-server/src/main/java/com/sky/SkyApplication.java)，点击 `main` 左侧的绿色三角形 **▶**，选择 **Run 'SkyApplication.main()'**。

## 1. 打开根工程

1. 启动 IntelliJ IDEA，在欢迎页点击 **Open（打开）**。如果已经打开其他项目，点击 **File → Open（文件 → 打开）**。
2. 选择下面这份[根目录的 pom.xml](../pom.xml)，出现提示时选择 **Open as Project（作为项目打开）**。

   ```text
   E:\kehuduan\cwy_kehuduan\pom.xml
   ```

3. 按 **Alt + 1** 打开左侧项目窗口。根目录下能看到以下文件和目录。

   ```text
   cwy_kehuduan
   ├── AI_Skills       教学资料和手写练习
   ├── sky-common      公共模块
   ├── sky-pojo        数据对象模块
   ├── sky-server      后端服务模块，启动类在这里
   └── pom.xml         父工程配置，负责关联三个模块
   ```

> `AI_Skills\学习仿照cqwm项目\pom.xml` 属于手写练习。启动完成版时，请选上面列出的根工程文件。

## 2. 选择 JDK 17，加载 Maven 依赖

如果 SDK 列表里只有 `azul-1.8` 和 `kona-21`，请看[怎么添加并选用本机的 JDK 17](01_IDEA怎么选JDK17.md)，完成后从本节第 4 步继续。

1. 按 **Ctrl + Alt + Shift + S** 打开 **Project Structure（项目结构）**。
2. 点击 **Project → SDK**，选择 **JDK 17**。如果列表里没有，点击 **Add SDK → JDK**，选择本机这个目录。

   ```text
   E:\java\TencentKona-17.0.18\TencentKona-17.0.18.b1
   ```

   选中包含 `bin` 的这一层即可。

3. 点击 **Apply → OK**。
4. 点击 **View → Tool Windows → Maven**，等待依赖加载完成。如果三个模块没有显示，点击 Maven 窗口的刷新按钮，重新加载所有 Maven 项目。Maven 里显示的父工程名是 `sky-take-out`。

## 3. 运行 SkyApplication

在左侧项目窗口依次展开，双击打开 [SkyApplication.java](../sky-server/src/main/java/com/sky/SkyApplication.java)。

```text
sky-server
└── src
    └── main
        └── java
            └── com.sky
                └── SkyApplication.java
```

找到 `public static void main(String[] args)`，点击这一行左侧的绿色三角形 **▶**，选择 **Run 'SkyApplication.main()'**。

Java 从 `main` 方法开始执行。`SpringApplication.run(SkyApplication.class, args)` 启动 Spring Boot 和内嵌的 Tomcat，启动完成后，下一行 `log.info("server started")` 会在控制台打印提示。

## 4. 看启动结果

在 IDEA 底部的 **Run（运行）** 窗口中，看到类似下面的日志，就说明后端已启动。

```text
Tomcat started on port(s): 8080 (http)
Started SkyApplication
server started
```

保持程序运行，浏览器可以访问 [http://localhost:8080/](http://localhost:8080/)。端口 `8080` 来自 [application.yml](../sky-server/src/main/resources/application.yml)。

**当前阶段访问首页出现 404 属于正常现象。** 后端已经响应请求，但项目还没有为 `/` 配置首页或接口。如果浏览器提示“拒绝连接”，回到运行窗口查看程序是否仍在运行，以及日志里的实际端口。

要关闭后端，点击 **Run（运行）** 窗口中的红色停止按钮 **■**。

## 遇到启动问题

| 现象 | 处理方法 |
| --- | --- |
| 找不到绿色三角形，或 `SpringApplication` 标红 | 确认打开的是根工程，已选择 JDK 17，并在 Maven 窗口重新加载项目。 |
| `Port 8080 was already in use` | 查看 IDEA 中是否已经运行了一个实例。如果是，直接使用已运行的实例，或先停止它再启动。 |
| `Unable to establish loopback connection` | 参照[本机启动答疑](仿照cqwm的md/S01_基础后端/md/答疑/06_看到404是不是启动失败了.md)，在当前运行配置的 **VM options** 中添加临时参数。 |

继续学习可打开[学习目录](仿照cqwm的md/00_学习目录.md)或[第 06 课 · 启动类详解](仿照cqwm的md/S01_基础后端/md/从零开始/06_点击运行后谁启动后端_SkyApplication.java.md)。
