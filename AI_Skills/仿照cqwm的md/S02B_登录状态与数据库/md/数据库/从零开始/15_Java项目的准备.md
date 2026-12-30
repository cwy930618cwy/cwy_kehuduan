# 15　准备 JDK 17 和 S02B 项目，分清两种驱动

[从零建库目录](00_从一台空白电脑开始.md) · [上一课](14_在IDEA双击看表.md)

**这部分选学。** 前面已经能从空白电脑建库看表，接下来用你已有的 S02B 后端，亲手指定它连哪个库。这里需要一份项目源码。只安装 MySQL 不会生成 Java 项目。

## 第一步　打开正确的项目

- **在你现在的电脑**，IDEA 打开 `E:\kehuduan\cwy_kehuduan`。用最外层含 `sky-common`、`sky-pojo`、`sky-server` 和根 `pom.xml` 的完成版。
- **在全新电脑**，先把这个项目的根 pom.xml 和三个模块的源码、资源及模块 pom 复制到同一个目录，再由 IDEA 打开项目根目录。无需复制 `target`、`.idea`、旧的数据库文件、账号密码或启动脚本。若从来没有这份项目源码，先回到[项目学习目录](../../../../00_学习目录.md)。
- 第 06 课在 `mysql-study` 建的 IDEA 连接可能只属于那个窗口。保留它看表即可。Java 会自己连接 MySQL。如果要在项目窗口也看表，按第 13 课再添加一条数据源，不必再次建库。

## 第二步　指定 JDK 17

1. 按 **Ctrl + Alt + Shift + S** 打开项目结构。也可以点 **文件 → 项目结构**。
2. 左边点 **项目设置 → 项目**，找项目 SDK。
3. 已有 `kona-17` 就选它。全新电脑在下拉菜单里选 **下载 JDK**，版本选 **17**，可用供应商中选择一个 JDK 17，例如 Temurin。
4. 下载好后回到 **项目** 页，确认项目 SDK 显示刚才的 17，点 **应用 → 确定**。仅在“平台设置 → SDK”里登记路径，还需要在“项目”页选择它。

可参考 [JetBrains 配置与下载 JDK](https://www.jetbrains.com/help/idea/sdk.html)。

## 第三步　让 IDEA 识别 Maven 依赖

在项目根目录找到 [pom.xml](../../../../../../pom.xml)。如果右侧 Maven 面板还没有项目，右击它选择 **添加为 Maven 项目** 或 **加载 Maven 项目**。使用 IDEA 自带的 Maven，在 Maven 面板点重新加载，等待依赖解析完成。新电脑第一次通常需要联网。

打开 [sky-server/pom.xml](../../../../../../sky-server/pom.xml)，搜下面这两个名字。完成版里已经有了，不要重复添加。

| 搜什么 | 用在哪 |
| --- | --- |
| `mysql-connector-java` | Java 后端通过 JDBC 访问 MySQL 时使用 |
| `mybatis-spring-boot-starter` | 把 Mapper 方法与 XML 查询对起来 |

如果你在手写阶段想知道这两段怎么写，见[手写第 01 课](../../从零开始/01_手写练习逐行精讲_sky-server.pom.xml_引入MyBatis.md)和[第 02 课](../../从零开始/02_手写练习逐行精讲_sky-server.pom.xml_引入MySQL驱动.md)。

### 为什么在 IDEA 点过连接成功，Java 还要配置？

```text
IDEA 的数据库工具 ── 使用数据源窗口里填的账号和驱动 ──┐
                                                   ├→ 127.0.0.1:3306/cwy_mysql
Java 后端         ── 使用 Spring 的配置和 Maven 驱动 ─┘
```

它们各自建立连接。下节给 Java 写一份自己的配置，避免它继续读取旧演示的连接地址。

---

**[下一步 · 写一份只连新库的 Spring Boot 配置](16_写Java连接配置.md)**
