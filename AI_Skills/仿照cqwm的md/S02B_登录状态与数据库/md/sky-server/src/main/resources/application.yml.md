# application.yml 和小皮的 xiaopi.yml 分别怎么用？

[回到小明登录案例](../../../../00_先跑通一次登录.md) · [查看完成版源码](../../../../../../../../sky-server/src/main/resources/application.yml)

对应项目中的 `sky-server/src/main/resources/application.yml`。[CQWM 同路径原文件](../../../../../../../../../cwy_java_cqwm/sky-server/src/main/resources/application.yml)

**完成版直接读取 `application.yml`。** 如果 IDEA 里已经设置 `SPRING_CONFIG_NAME=xiaopi`，[xiaopi.yml](xiaopi.yml.md) 也会导入这一份配置。

| 配置 | 谁使用 | 效果 |
| --- | --- | --- |
| `server.address`、`port` | 内嵌 Tomcat | 在本机 127.0.0.1 的 8081 接收浏览器请求 |
| `server.servlet.session.timeout` | 会话管理器 | 空闲 30 分钟后需要再次登录 |
| `cookie.http-only`、`same-site` | 浏览器 | 页面脚本不用读取会话 Cookie，跨站请求不携带 Strict Cookie |
| `spring.datasource.username` | 数据源 | 用 `chenweiyu` 连接 MySQL |
| `spring.config.import` | Spring Boot | 读取个人目录里的 `.cwy-kehuduan\xiaopi\connection.properties` |
| `spring.datasource.password` | 数据源 | 使用 `CWY_XIAOPI_PASSWORD`，同名环境变量优先 |
| `spring.sql.init.mode` | Spring Boot | `never` 关闭启动时的 SQL 脚本初始化 |
| `spring.datasource.url` | JDBC 数据源 | 连接 `127.0.0.1:3306/cwy_mysql` |
| `mybatis.mapper-locations` | MyBatis | 从 classpath 的 mapper 目录加载 XML |
| `map-underscore-to-camel-case` | 查询结果映射 | 把 create_time 写到 createTime |

启动时使用已有的 `user` 表。等你主动点注册，才会调用 [UserMapper.xml](mapper/UserMapper.xml.md) 的 `insert`。手写项目仍可参考[手写第 05 课](../../../../从零开始/05_手写练习逐行精讲_application.yml_连接数据库.md)。

**顺着代码看**　[建库笔记](../../../../数据库/小皮从零开始/建库.md) → [pom.xml](../../../../sky-server/pom.xml.md) → [UserMapper.xml](../../../../sky-server/src/main/resources/mapper/UserMapper.xml.md)
