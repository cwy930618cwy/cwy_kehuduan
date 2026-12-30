# S02B · 这套项目怎么连上 MySQL？

[查看这次建库的截图](../数据库/小皮从零开始/建库.md) · [手写课目录](00_手写练习目录.md)

```text
网页用户 xiaoming01 → 浏览器 → 127.0.0.1:8081 → Java 后端
                                                   ↓ 使用 chenweiyu 连接
IDEA 右侧 mysql练习 ───────────────→ 127.0.0.1:3306 → cwy_mysql → user
```

## 1　数据库地址写在哪？

手写练习接着写 [application.yml](../../../../学习仿照cqwm项目/sky-server/src/main/resources/application.yml)。完成版另外写 [xiaopi.yml](../数据库/小皮从零开始/08_让Java连接小皮.md)，用 `SPRING_CONFIG_NAME=xiaopi` 选中它。两份写法中，连接数据库的部分一致。

```yaml
spring:
  datasource:
    # 依次写主机、MySQL 端口、库名、字符编码和时区。
    url: "jdbc:mysql://127.0.0.1:3306/cwy_mysql?characterEncoding=UTF-8&serverTimezone=Asia/Shanghai"
    # 这里对应小皮的「用户」列。
    username: chenweiyu
    # 保留这一行原样，实际密码由本机运行配置的同名环境变量提供。
    password: ${CWY_XIAOPI_PASSWORD}
```

## 2　为什么有两个用户名？

| 你填的值 | 放在哪里 | 什么时间用 |
| --- | --- | --- |
| `mysql练习` | IDEA 的连接名称 | 方便你从右边打开表格 |
| `chenweiyu` | `spring.datasource.username` | Java 以这个用户名连接 MySQL |
| `cwy_mysql` | URL 中斜杠与问号之间 | 决定读写哪个库 |
| `xiaoming` | 网页表单里的 `username` | SQL 在表中查哪一行 |

小皮创建的数据库账号对应环境变量 `CWY_XIAOPI_PASSWORD`。换个网页用户登录，Java 仍用 `chenweiyu` 访问 MySQL。

## 3　写完配置，哪行 Java 会用到它？

[sky-server/pom.xml](../../../../../sky-server/pom.xml) 里引入了两个库。`mysql-connector-java` 提供与 MySQL 通信的驱动，`mybatis-spring-boot-starter` 让 Java 的 Mapper 方法能调用 XML 里的 SQL。

Spring Boot 根据上面的地址和凭据准备好数据源。执行查询时，MyBatis 从数据源取得连接，所以业务代码里只要写下面这一行。

```java
// 取出小明输入的账号，去掉首尾空格，再按账号查用户。
User user = userMapper.getByUsername(userLoginDTO.getUsername().trim());
```

这个方法对应 [UserMapper.xml](../../../../../sky-server/src/main/resources/mapper/UserMapper.xml) 里的 `getByUsername`。

```sql
-- 连接地址已经选中了 cwy_mysql 库，这里再指定 user 表。
SELECT id, username, password_hash, create_time
FROM `user` WHERE username = #{username}
```

小明提交账号后，MyBatis 给 `#{username}` 绑定值 `xiaoming`，再把查到的那一行装进 Java 的 `User` 对象。接着业务层才能比对密码。

---

**准备动手时**　[第 01 课写 MyBatis 依赖](01_手写练习逐行精讲_sky-server.pom.xml_引入MyBatis.md) → [第 02 课写 MySQL 驱动](02_手写练习逐行精讲_sky-server.pom.xml_引入MySQL驱动.md) → [第 05 课写连接地址](05_手写练习逐行精讲_application.yml_连接数据库.md) · [回到手写目录](00_手写练习目录.md)
