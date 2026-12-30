# UserMapper.xml 里的三句 SQL 分别什么时候运行？

[回到小明登录案例](../../../../../00_先跑通一次登录.md) · [查看完成版源码](../../../../../../../../../sky-server/src/main/resources/mapper/UserMapper.xml)

对应项目中的 `sky-server/src/main/resources/mapper/UserMapper.xml`。[CQWM 同路径原文件](../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/resources/mapper/UserMapper.xml)

在 IDEA 打开 `resources/mapper/UserMapper.xml`。MyBatis 启动时按照配置读到它。最上面的 `namespace` 等于 Java 接口的全名 `com.sky.mapper.UserMapper`。

1. 小明点注册，`insert` 只写 `username` 和 `password_hash`。MySQL 填 `id` 和 `create_time`。
2. 小明点登录，`getByUsername` 通过 `WHERE username = #{username}` 找到记录。这次需要读取密码摘要，业务层要比对密码。
3. 小明按 F5，`getById` 通过 `WHERE id = #{id}` 找同一条记录。这次只取编号、账号、注册时间。

看两条 `SELECT` 的列名。第二条少了 `password_hash`，所以返回的 User 中 `passwordHash` 为空。两条查询都用 `resultType="com.sky.entity.User"` 把结果交还给 Java。

`#{...}` 由 MyBatis 绑定实际参数。自己读 SQL 时可以把 `#{id}` 想成 7，源码里继续保留占位符。

**顺着代码看**　[UserMapper.java](../../../../../sky-server/src/main/java/com/sky/mapper/UserMapper.java.md) → [application.yml](../../../../../sky-server/src/main/resources/application.yml.md) → [User.java](../../../../../sky-pojo/src/main/java/com/sky/entity/User.java.md)
