# 07　双击 user 表，看懂自己注册的那一行

[数据库目录](00_打开数据库从这里开始.md) · [上一课](06_连接并选中练习库.md)

**找的是表名 `user`。** 同名的 Java 类、SQL 文件和网页都在项目文件夹里，这一步只看 Database 窗口。

## 第一步　展开到表这一层

```text
数据库 / Database
└─ mysql练习
   └─ cwy_mysql
      └─ 表 / Tables
         └─ user          ← 在这个名字上双击
            └─ 列 / Columns
```

1. 点连接名旁的小三角，再展开 `cwy_mysql`。
2. 展开 **表 / Tables**。没有这一层时，直接在 `cwy_mysql` 下面找 `user`。
3. **双击 `user` 这个名字**。也可选中表名后按 **F4** 打开数据。
4. 如果只看见 id、username 等字段名排成竖列，说明你展开了表结构。回到 `user` 这一行，双击文字。看到中间像 Excel 那样的行列才是数据。

## 第二步　横着读一行

下面是表格示意，密码摘要列已省略。真实表格里这一列可能很宽，向右拖底部滚动条就能看到时间。

| id | username | password_hash | create_time |
| --- | --- | --- | --- |
| 7 | xiaoming | 已省略 | 2026-12-29 20:19:04 |
| 9 | xiaohong | 已省略 | 2026-12-29 20:36:10 |

先在 `username` 这一列找到自己的账号，再横着读左右两格。用示例第一行来说，小明的用户编号是 7，第一次注册在 20:19:04。IDEA 最左侧有时还会显示行序号，用户编号要看列头写着 `id` 的那一格。

## 第三步　和网页对上

| 数据库这一列 | 网页登录返回的 JSON |
| --- | --- |
| id | data.id |
| username | data.username |
| create_time | data.createTime |
| password_hash | 只用于后端比对，不会返回给页面 |

只查看时不用编辑单元格、提交修改或删除行。若打算截图，推荐使用[下一课的三列查询](08_按账号查询自己的数据.md)，避免把账号摘要带到图里。

表的打开方式可对照 [JetBrains 数据编辑器](https://www.jetbrains.com/help/idea/data-editor-and-viewer.html)和[数据库窗口中的 F4 操作](https://www.jetbrains.com/help/idea/database-tool-window.html)。

---

**[下一步 · 只查自己的账号，先写一条 SELECT](08_按账号查询自己的数据.md)**
