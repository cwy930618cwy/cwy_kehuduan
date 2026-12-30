# login.sql 怎样建一张用户表？

[回到小明登录案例](../../../../../00_先跑通一次登录.md) · [查看完成版源码](../../../../../../../../../sky-server/src/main/resources/db/login.sql)

对应项目中的 `sky-server/src/main/resources/db/login.sql`。这份文件是为本机登录练习补充的，CQWM 没有对应的同名文件。

在 IDEA 看 `CREATE TABLE IF NOT EXISTS`。你在 IDEA 的 `mysql练习` 查询控制台选择 `cwy_mysql` 库，再执行建表 SQL。表已存在时保留原表。它只负责建表，不会预先注册用户。

- `id BIGINT ... AUTO_INCREMENT` 是每一行的编号，也是主键。删除或重复插入都可能让编号不连续。
- `username VARCHAR(64)` 存账号。唯一键 `uk_user_username` 阻止同名账号再次插入。
- `password_hash VARCHAR(255)` 存业务层生成的密码摘要。
- `create_time DATETIME ... DEFAULT CURRENT_TIMESTAMP` 记录第一次插入的时间。

在 **mysql练习 → cwy_mysql → 表** 下双击 **user**，把数据行与网页对照。退出时应用没有执行删除语句，所以记录仍在。表里也没有“当前浏览器是否登录”的字段。

**顺着代码看**　[小皮建库笔记](../../../../../数据库/小皮从零开始/建库.md) → [UserMapper.xml](../../../../../sky-server/src/main/resources/mapper/UserMapper.xml.md) → [User.java](../../../../../sky-pojo/src/main/java/com/sky/entity/User.java.md)
