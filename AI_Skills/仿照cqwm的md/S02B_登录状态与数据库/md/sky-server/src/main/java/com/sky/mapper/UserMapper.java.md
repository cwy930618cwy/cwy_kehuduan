# UserMapper 只有方法名，谁执行查询？

[回到小明登录案例](../../../../../../../00_先跑通一次登录.md) · [查看完成版源码](../../../../../../../../../../../sky-server/src/main/java/com/sky/mapper/UserMapper.java)

对应项目中的 `sky-server/src/main/java/com/sky/mapper/UserMapper.java`。[CQWM 同路径原文件](../../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/mapper/UserMapper.java)

在 IDEA 看接口上面的 `@Mapper`。启动时 MyBatis 为这个接口提供代理对象，Spring 把它注入 `UserServiceImpl`。业务层调用接口时，代理根据接口全名和方法名选择 XML 里的语句。

| Java 方法 | XML 标签 | 取值 |
| --- | --- | --- |
| `insert(User user)` | `<insert id="insert">` | `#{username}` 和 `#{passwordHash}` 读 User 属性 |
| `getByUsername(String username)` | `<select id="getByUsername">` | `@Param("username")` 给账号命名 |
| `getById(Long id)` | `<select id="getById">` | `@Param("id")` 给会话里的数字命名 |

打开配套的 XML，搜 `getById`。当业务层传入 7，MyBatis 就给 `#{id}` 绑定数字 7。查到一行返回 User，没有记录返回 null。注册重复时异常由业务层处理。

原项目通过 openid 查用户。本练习沿用 Mapper 的分层，增加本地用户名查询。

**顺着代码看**　[UserServiceImpl.java](../../../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java.md) → [UserMapper.xml](../../../../../../../sky-server/src/main/resources/mapper/UserMapper.xml.md) → [User.java](../../../../../../../sky-pojo/src/main/java/com/sky/entity/User.java.md)
