# 10　Java 能读 SQL、能连 MySQL，分别靠哪个依赖？

启动与数据库　/　[上一课 · 09](09_主键和账号唯一键.md) · [分步目录](00_分步学习目录.md) · [手写顺序](../从零开始/00_手写练习目录.md)

打开 `sky-server/pom.xml`。用 Ctrl + F 找 `mybatis-spring-boot-starter`，它后面紧挨着 MySQL 驱动。

[pom.xml](../../../../../sky-server/pom.xml) · 第 41–52 行

```xml
<!-- MyBatis 负责把 Mapper 接口方法和 XML 里的 SQL 对应起来。 -->
<dependency>
    <groupId>org.mybatis.spring.boot</groupId>
    <artifactId>mybatis-spring-boot-starter</artifactId>
    <version>2.2.0</version>
</dependency>
<!-- MySQL 的 JDBC 驱动负责与数据库通信，版本由 Spring Boot 父工程管理。 -->
<dependency>
    <groupId>mysql</groupId>
    <artifactId>mysql-connector-java</artifactId>
    <scope>runtime</scope>
</dependency>
```

| 写法 | 在本项目的含义 |
| --- | --- |
| `org.mybatis.spring.boot` | 第一份依赖所在的组织 |
| `mybatis-spring-boot-starter` | 让 Spring Boot 配合 MyBatis 加载映射、创建 Mapper 代理 |
| `2.2.0` | 当前项目指定的 starter 版本 |
| `mysql` 与 `mysql-connector-java` | 第二份依赖的组名与名称，对应 JDBC 驱动 |
| `runtime` | 运行时提供驱动，业务 Java 源码没有直接引用驱动内部类 |

驱动这里没写版本，项目从根 POM 继承 Spring Boot 的版本管理。Maven 准备这些库，MySQL 由小皮首页启动。

```text
userMapper.getById(7)    Java 里的方法
        ↓ MyBatis 找到 XML，准备 SQL 与参数
JDBC                     Java 访问数据库的一套接口
        ↓ MySQL 驱动负责通信
MySQL                    执行查询并把结果送回
```

---

声明依赖解决“靠什么连接”。下一步看程序是怎样启动并读到数据库地址的。

[下一课 · 11　点运行后，哪一行启动 Spring Boot？](11_后端从哪一行启动.md)
