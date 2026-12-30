# S02B · 03　新建 login.sql，给小明的账号建一张表

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/db/login.sql) · [文件说明](../sky-server/src/main/resources/db/login.sql.md)

这次**新建一个文件**。只写建表语句，先决定小明注册时要保存哪些值。后面的 Java 实体和查询都会用到这里写下的名字。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\db\login.sql
```

1. 展开 `AI_Skills → 学习仿照cqwm项目 → sky-server → src → main → resources`。你上次写的 `application.yml` 就在这里。
2. 右击 **resources → 新建 → 目录**，输入 `db`。已有 db 就直接展开。
3. 右击 **db → 新建 → 文件**，输入 `login.sql`，带上扩展名。
4. 先写第 1、2、9 行搭出外框，再回到括号中间顺序写第 3～8 行。最后一项后面没有逗号。

## 这个新文件的完整写法

```sql
-- 一个账号一行。重复启动时保留已有数据。
CREATE TABLE IF NOT EXISTS `user` (
    id BIGINT NOT NULL AUTO_INCREMENT,
    username VARCHAR(64) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_user_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin;
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1 | `--` | SQL 单行注释。两个短横后留一个空格。 |
| 2 | `CREATE TABLE IF NOT EXISTS` | 创建名为 user 的表。反引号包住表名，左括号开始列出表的定义。同名表存在时不重复建。 |
| 3 | `id BIGINT NOT NULL AUTO_INCREMENT` | id 用整数存用户编号。不能为 NULL，插入时由数据库分配，后面登录要读取它。 |
| 4 | `username VARCHAR(64)` | 放账号，例如 xiaoming。最多 64 个字符。 |
| 5 | `password_hash VARCHAR(255)` | 放编码后的密码摘要，留出 255 个字符的长度。不要在这里写示例密码。 |
| 6 | `create_time DATETIME` | 放注册时间。`DEFAULT CURRENT_TIMESTAMP` 表示插入时没指定这一列，就用当时的时间。 |
| 7 | `PRIMARY KEY (id)` | 主键让每条记录有唯一的编号。以后按编号 7 找到小明。 |
| 8 | `UNIQUE KEY uk_user_username (username)` | 括号里是限制的列，中间是约束名称。同一个账号不能插入两行。这里是括号里的最后一项。 |
| 9 | `) ENGINE=InnoDB` | 闭合表定义，指定存储引擎、字符集 utf8mb4 和文本比较规则 utf8mb4_bin，分号结束这条 SQL。 |

### 用刚写的四列放一行数据

| id | username | password_hash | create_time |
| --- | --- | --- | --- |
| 7 | xiaoming | H1（代指编码结果） | 2026-12-29 20:19:04 |

Java 注册时只提供中间两列。第一列和最后一列由 MySQL 填写。这里只是帮助理解的示例，表格里的内容不用写入文件。

你在 `mysql练习 → cwy_mysql → 表 → user` 里已经建好了这张表。此处把它的结构存成项目文件，SQL 中省略库名时由当前连接选择库。详见[建库笔记](../数据库/小皮从零开始/建库.md)。

**这一步到文件末尾的分号就停。** 手写练习不执行 SQL。

---

[上一课 · 再加一段依赖，让 Java 能连接 MySQL](02_手写练习逐行精讲_sky-server.pom.xml_引入MySQL驱动.md) · **[下一课 · 把网页端口改成 8081，接着写会话配置](04_手写练习逐行精讲_application.yml_会话.md)**
