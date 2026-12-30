# Java 怎么连上 MySQL，再查回小明？

[S02B 手写练习目录](从零开始/00_手写练习目录.md) · **[开始第 01 课，给 sky-server 加 6 行](从零开始/01_手写练习逐行精讲_sky-server.pom.xml_引入MyBatis.md)**

[回到登录案例](00_先跑通一次登录.md) · [打开登录页](http://127.0.0.1:8081/)

**先看这张表。** IDEA 和 Java 分别建立连接，读的都是 `cwy_mysql.user`。

| 谁发起连接 | 目的地 | 用什么身份 |
| --- | --- | --- |
| 浏览器 | `http://127.0.0.1:8081/` | 网页账号，例如 `xiaoming01` |
| IDEA 的 `mysql练习` | `127.0.0.1:3306/cwy_mysql` | MySQL 用户 `chenweiyu` |
| Java 数据源 | `127.0.0.1:3306/cwy_mysql` | 同一个数据库用户 `chenweiyu` |

## 第一步　谁启动 MySQL、谁建表？

小皮首页启动 MySQL。你在面板创建了库和用户，再在 IDEA 查询控制台执行 [建表语句](数据库/小皮从零开始/建库.md)。以后启动 Java 时直接使用已有表。

在 IDEA 右侧右击 **mysql练习 → 新建 → 查询控制台**，可以执行这条 SQL 看注册记录。

```sql
-- 查用户编号、账号和注册时间。
SELECT id, username, create_time FROM cwy_mysql.`user` ORDER BY id;
```

## 第二步　Java 怎么知道该连到哪里？

完成版读取 [application.yml](sky-server/src/main/resources/application.yml.md)。下面只摘出数据源部分。

```yaml
spring:
  datasource:
    # 依次写主机、MySQL 端口、库名、字符编码和时区。
    url: "jdbc:mysql://127.0.0.1:3306/cwy_mysql?characterEncoding=UTF-8&serverTimezone=Asia/Shanghai"
    # 这里对应小皮的「用户」列。
    username: chenweiyu
    # 密码来自本机配置文件，亦可用同名环境变量覆盖。
    password: ${CWY_XIAOPI_PASSWORD}
```

当前电脑已经准备好本机配置，可以[直接启动 SkyApplication](数据库/小皮从零开始/09_用新配置启动网页.md)。如果之前选择了 `SkyApplication-小皮`，它也会使用同一份配置。写自己的练习版时，读 [手写第 05 课](从零开始/05_手写练习逐行精讲_application.yml_连接数据库.md)。

[sky-server/pom.xml](../../../../sky-server/pom.xml) 引入的 `mysql-connector-java` 负责和 MySQL 通信，`mybatis-spring-boot-starter` 把 Mapper 接口和 XML 里的 SQL 关联起来。

## 第三步，Java 调用的方法怎么找到 SQL？

打开 [UserMapper.java](../../../../sky-server/src/main/java/com/sky/mapper/UserMapper.java)，看刷新页面用到的方法。

```java
// 接收当前会话里的用户编号。
User getById(@Param("id") Long id);
```

再打开 [UserMapper.xml](../../../../sky-server/src/main/resources/mapper/UserMapper.xml)。

```xml
<!-- 方法名 getById 对应这条查询。 -->
<select id="getById" resultType="com.sky.entity.User">
    SELECT id, username, create_time
    FROM `user` WHERE id = #{id}
</select>
```

1. `namespace="com.sky.mapper.UserMapper"` 找到接口全名。
2. `id="getById"` 对上方法名。这里的 `id` 是 SQL 语句的名字。
3. `@Param("id")` 对上 `#{id}`。假设 Session 里是 7，MyBatis 给查询绑定的值就是 7。这里的 `id` 是用户编号。
4. `resultType` 表示把这一行装进 `User`。配置里的 `map-underscore-to-camel-case: true` 让 `create_time` 对应 `createTime`。
5. 控制器把这三个值放进 `UserLoginVO`，页面收到的就是那一行用户资料。

## 下次怎么启动和停止？

先打开小皮的 MySQL，再在 IDEA 里运行 **SkyApplication**。退出网页登录只结束当前会话。想关闭后端，在 IDEA 的运行窗口点停止。下次看表可以只开 MySQL。

[看一次注册如何写入一行](数据库/小皮从零开始/10_注册再查一行数据.md) · [常见问题](数据库/小皮从零开始/12_下次打开和常见问题.md)
