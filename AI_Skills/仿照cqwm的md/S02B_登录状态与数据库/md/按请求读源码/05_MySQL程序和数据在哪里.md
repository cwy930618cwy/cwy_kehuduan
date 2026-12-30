# 05　MySQL 程序、数据库和 Java 项目分别在哪里？

启动与数据库　/　[上一课 · 04](04_从双击找到脚本入口.md) · [分步目录](00_分步学习目录.md) · [建库笔记](../数据库/小皮从零开始/建库.md)

```text
D:\phpstudy_pro\COM\phpstudy_pro.exe                     小皮面板
D:\phpstudy_pro\Extensions\MySQL8.0.12\bin\mysqld.exe    MySQL 服务器程序
E:\kehuduan\cwy_kehuduan\sky-server\src\main\resources   项目中的配置、SQL 和网页
```

数据保存在 MySQL 管理的库表里。平时在 IDEA 右侧走 **mysql练习 → cwy_mysql → 表 → user**。不要直接打开或改动 MySQL 的数据文件。

[login.sql](../../../../../sky-server/src/main/resources/db/login.sql) 记录的是怎样建出这张表。用记事本查看它，只会看到字段的定义。想看注册记录，双击右侧表名，或者执行下方查询。

```sql
-- 只查看可展示给用户的三列。
SELECT id, username, create_time FROM cwy_mysql.`user` ORDER BY id;
```

---

[下一课 · 06　谁建了 cwy_mysql，chenweiyu 是谁？](06_第一次启动如何建库.md)
