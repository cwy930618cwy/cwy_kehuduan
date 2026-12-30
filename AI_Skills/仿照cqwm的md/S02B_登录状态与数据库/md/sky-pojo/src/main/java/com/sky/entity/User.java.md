# User 在注册和登录时分别装了什么？

[回到小明登录案例](../../../../../../../00_先跑通一次登录.md) · [查看完成版源码](../../../../../../../../../../../sky-pojo/src/main/java/com/sky/entity/User.java)

对应项目中的 `sky-pojo/src/main/java/com/sky/entity/User.java`。[CQWM 同路径原文件](../../../../../../../../../../../../cwy_java_cqwm/sky-pojo/src/main/java/com/sky/entity/User.java)

在 IDEA 打开实体类，看四个字段。注册时 `new User()` 由业务层执行，查询时由 MyBatis 创建对象并填写结果。Lombok 的 `@Getter`、`@Setter` 提供读写方法。

| Java 字段 | 数据库列 | 值由谁给 |
| --- | --- | --- |
| `Long id` | id | MySQL 自增生成 |
| `String username` | username | 小明输入账号，业务层去掉首尾空格 |
| `String passwordHash` | password_hash | 编码器处理密码后产生 |
| `LocalDateTime createTime` | create_time | 插入记录时取数据库当前时间 |

注册前业务层只填中间两项。插入后，数据库里的这一行有四项。这个版本的 insert 没要求把主键回填到刚才创建的 Java 对象，登录再查询时才取回编号和注册时间。

原版用户信息含 openid 等微信字段。这个本地练习只用上表四项。按 F5 查询时不读取密码摘要，页面展示的资料由 VO 决定。

**顺着代码看**　[login.sql](../../../../../../../sky-server/src/main/resources/db/login.sql.md) → [UserMapper.xml](../../../../../../../sky-server/src/main/resources/mapper/UserMapper.xml.md) → [UserLoginVO.java](../../../../../../../sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java.md)
