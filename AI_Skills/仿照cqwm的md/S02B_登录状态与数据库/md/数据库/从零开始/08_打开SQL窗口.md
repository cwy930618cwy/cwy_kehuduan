# 08　打开 SQL 窗口，确认当前连接的是哪台服务器

> **仅供在空白电脑独立安装 MySQL 时学习。** 你在小皮已经用 `chenweiyu` 连上了 `cwy_mysql`。本机直接读[建库笔记](../小皮从零开始/建库.md)或[下一步，配置 Java](../小皮从零开始/08_让Java连接小皮.md)，跳过本页操作。

[从零建库目录](00_从一台空白电脑开始.md) · [上一课](07_第一次用root连接.md)

这一步要找到一个**你敲完 SQL，MySQL 真正会执行它**的窗口。用同一个窗口继续做第 09～13 课，避免换连接后忘了选库。

## 已经连上 IDEA

1. 在右边“数据库”面板中，右击刚建的 `01_本机管理员`。
2. 点 **新建 → 查询控制台 / New → Query Console**，或选中这条连接按 **F4**。
3. 中间打开 SQL 编辑区。看顶部的数据源名称，应该选中你刚才的管理员连接。这个位置和写教程的 MD 编辑区不同。
4. 输入下面这段 SQL。用鼠标选中从 SELECT 到最后英文分号的整段，按 **Ctrl + Enter**。如果弹出选择框，选择整条查询。

## 如果你走的是 mysql.exe

看到 `mysql>` 时输入相同的 SQL，写完分号后按 **Enter**。后面每一课都按这个方式逐条执行。看到 `->` 通常表示上一句还没有结束。

```sql
SELECT @@port AS port, CURRENT_USER() AS account_name, DATABASE() AS db_name;
```

| 看结果的哪一列 | 示例 | 解释 |
| --- | --- | --- |
| port | 3306 | 这条连接实际上到了哪个端口 |
| account_name | root@localhost | MySQL 实际采用的登录账号 |
| db_name | NULL | 还没有选定默认库。工具若自动选了其他库，这里会显示它的名字 |

如果端口与安装时选的值不一致，先核对当前连接。先换回 `01_本机管理员`，确认是第 03 课设置的端口后再往下做。

再另起一行，单独选中并执行下面这句。

```sql
SHOW DATABASES;
```

你可能会看到 `mysql`、`information_schema`、`performance_schema`、`sys` 等系统库。保留它们。下一课会在这份列表中增加自己取名的库。

可对照 JetBrains 的[打开控制台](https://www.jetbrains.com/help/idea/query-consoles.html)和[执行选中语句](https://www.jetbrains.com/help/idea/run-a-query.html)说明。

---

**[下一步 · 写第一条 CREATE DATABASE，亲手建 cwy_mysql](09_手写建库.md)**
