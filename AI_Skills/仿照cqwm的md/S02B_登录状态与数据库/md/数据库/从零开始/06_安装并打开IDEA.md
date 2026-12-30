# 06　空白电脑怎样打开 IDEA 的数据库面板？

> **仅供在空白电脑独立安装 MySQL 时学习。** 你在小皮已经用 `chenweiyu` 连上了 `cwy_mysql`。本机直接读[建库笔记](../小皮从零开始/建库.md)或[下一步，配置 Java](../小皮从零开始/08_让Java连接小皮.md)，跳过本页操作。

[从零建库目录](00_从一台空白电脑开始.md) · [上一课](05_启动和停止服务.md)

如果你的屏幕和前面截图一样，右侧已经显示“数据库 → 无数据源”，可以直接去[第 07 课填写连接](07_第一次用root连接.md)。

## 全新电脑先安装 IDEA

1. 打开 [IntelliJ IDEA 官方下载页](https://www.jetbrains.com/idea/download/?section=windows)，选择 Windows x64 安装程序。
2. 在下载目录双击安装程序，按向导保留默认安装位置。看到 **Install** 后安装，完成时打开 IDEA。
3. 第一次启动按提示选择语言和个人偏好。这时只用它管理数据库，暂时不用单独给 Java 项目配 JDK。

[JetBrains 安装说明](https://www.jetbrains.com/help/idea/installation-guide.html)说明 IDEA 自带运行环境。开发 Java 项目所用的 JDK 留到第 15 课准备。

## 电脑里连项目都没有怎么办？

1. 按 **Win + E**，在“文档”下新建一个空文件夹 `mysql-study`。
2. 在 IDEA 欢迎页选择 **打开 / Open**，选中这个文件夹。若出现信任提示，确认是你自己刚创建的空目录。
3. 左上角 **≡ → 视图 → 工具窗口 → 数据库**。英文菜单是 **View → Tool Windows → Database**。
4. 找到右侧的“无数据源”和蓝色 **创建数据源…**。点它，选择单独的 **MySQL**。在之前截图里，它位于 MongoDB 和 Oracle 之间。跳过带有 Amazon Aurora 字样的选项。

如果你已经有 `cwy_kehuduan` 项目，也可以直接在这个项目里创建连接。同一个 MySQL 实例可以从不同项目访问，IDEA 的数据源列表则可能跟项目走。

## 没有数据库功能也能往下学

在 IDEA 按 **Ctrl + Alt + S → 插件 → 已安装**，查找 `Database Tools and SQL`。不同版本或授权提供的功能有差别，见 [JetBrains 的 MySQL 支持说明](https://www.jetbrains.com/help/idea/mysql.html)。

若没有可用的查询控制台，可走下一课提供的 `mysql.exe` 路线。第 08～13 课的 SQL 保持一致，不用为此先写 Java 项目。

---

**[下一步 · 在 IDEA 里用 root 第一次连上新服务器](07_第一次用root连接.md)**
