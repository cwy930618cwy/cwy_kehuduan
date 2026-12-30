# S02B · 02　再加一段依赖，让 Java 能连接 MySQL

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/pom.xml) · [完成版源码](../../../../../sky-server/pom.xml) · [文件说明](../sky-server/pom.xml.md)

上一步引入了能把 Mapper 方法对应到 SQL 的工具。这次再写 6 行，让 Java 在运行时有与 MySQL 通信的驱动。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\pom.xml
```

1. 继续用手写项目的 `sky-server/pom.xml`。按 **Ctrl + F** 找 `mybatis-spring-boot-starter`。
2. 找到紧挨着 `<version>2.2.0</version>` 的 `</dependency>`，在它后面另起一行。
3. 把下面一段写在这里。上一步的 6 行全部保留，下面的密码库、Lombok 和其他依赖也不动。

## 紧接着追加第二段

```xml
        <!-- MySQL 的 JDBC 驱动负责与数据库通信，版本由 Spring Boot 父工程管理。 -->
        <dependency>
            <groupId>mysql</groupId>
            <artifactId>mysql-connector-java</artifactId>
            <scope>runtime</scope>
        </dependency>
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1 | `<!-- ... -->` | 记录引入驱动的理由。JDBC 是 Java 访问数据库用的一套接口。 |
| 2 | `<dependency>` | 为驱动单独开一个依赖块。两个库各自有开始标签与结束标签。 |
| 3 | `mysql` | 组名。这里还没填数据库名、地址或者登录账号。 |
| 4 | `mysql-connector-java` | 这个项目所用的 MySQL JDBC 驱动名称。 |
| 5 | `runtime` | 运行时需要驱动。我们写业务层时用 Mapper 接口，不直接在 Java 源文件里导入这个驱动的实现类。 |
| 6 | `</dependency>` | 结束驱动这段。原来后面的密码编码库另起一个依赖块。 |

### 这次为什么少一行 version？

当前工程继承的 Spring Boot 父工程已经为这个驱动管理版本。写在 `sky-server` 的 `dependencies` 中表示本模块用它。

| 你刚写的库 | 后面在哪一步派上用场 |
| --- | --- |
| MyBatis 启动器 | 找出 `getByUsername` 对应的查询 |
| MySQL 驱动 | 把查询交给连接的 MySQL，接收结果 |

两段依赖到此写完。下一步要亲手定义数据库里“一条账号记录”长什么样。

---

[上一课 · 在 sky-server 里加上 MyBatis](01_手写练习逐行精讲_sky-server.pom.xml_引入MyBatis.md) · **[下一课 · 新建 login.sql，给小明的账号建一张表](03_手写练习逐行精讲_login.sql.md)**
