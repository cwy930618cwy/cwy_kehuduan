# S02B · 06　让 MyBatis 找到 XML，认出下划线字段

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/resources/application.yml) · [小皮版完整配置](../数据库/小皮从零开始/08_让Java连接小皮.md) · [文件说明](../sky-server/src/main/resources/application.yml.md)

数据库地址写完了，现在再加 6 行，指定 SQL 映射文件要放在哪里，以及表里的 `create_time` 怎么对应 Java 里的 `createTime`。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\application.yml
```

1. 继续打开手写的 `application.yml`，在 `password: ${CWY_XIAOPI_PASSWORD}` 末尾按两次 Enter。
2. 把 `mybatis:` 写在第 1 列，和 `server:`、`spring:` 对齐。
3. 下一层缩进 2 个空格，`map-underscore-to-camel-case` 前面是 4 个空格。

## 在文件末尾追加这一段

```yaml
mybatis:
  # 加载 resources/mapper 下的 SQL 映射。
  mapper-locations: classpath:mapper/*.xml
  configuration:
    # 把表里的 password_hash 和 create_time 映射到 Java 的驼峰字段。
    map-underscore-to-camel-case: true
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1 | `mybatis:` | 开始 MyBatis 自己的配置段。 |
| 2～3 | `mapper-locations:` | 让 MyBatis 去指定位置加载 SQL 映射。`classpath:` 指程序运行时的资源路径。 |
| 3 | `mapper/*.xml` | mapper 是文件夹名，星号匹配这个目录下的 XML 文件。第 10 课按这个约定建文件。 |
| 4 | `configuration:` | 和 mapper-locations 平级。接下来写查询结果如何映射成对象。 |
| 5～6 | `map-underscore-to-camel-case: true` | 允许把以下划线分隔的列名映射成 Java 驼峰属性名。 |

### 下一课写字段时，对照这两行

```text
数据库的 password_hash  →  Java 的 passwordHash
数据库的 create_time    →  Java 的 createTime
```

`db/login.sql` 负责定义表，`mapper/UserMapper.xml` 负责注册和查询。只有后一份文件放在本节刚指定的位置。

## 全部写完后的对照

下面是前几步拼好的整个文件，只用来找位置，**不用再写第二遍**。

<details>
<summary>展开查看 application.yml 全文</summary>

```yaml
# 内嵌服务器的配置。
server:
  # 浏览器访问本机登录页的端口。
  port: 8081
  # 登录练习只在本机开放。
  address: 127.0.0.1
  servlet:
    session:
      # 30 分钟没有请求后，此次登录失效。
      timeout: 30m
      cookie:
        name: CWY_XIAOPI_SESSION
        http-only: true
        same-site: strict

spring:
  datasource:
    # 依次写主机、MySQL 端口、库名、字符编码和时区。
    url: "jdbc:mysql://127.0.0.1:3306/cwy_mysql?characterEncoding=UTF-8&serverTimezone=Asia/Shanghai"
    # 这里对应小皮的「用户」列。
    username: chenweiyu
    # 保留这一行原样，实际密码由本机运行配置的同名环境变量提供。
    password: ${CWY_XIAOPI_PASSWORD}

mybatis:
  # 加载 resources/mapper 下的 SQL 映射。
  mapper-locations: classpath:mapper/*.xml
  configuration:
    # 把表里的 password_hash 和 create_time 映射到 Java 的驼峰字段。
    map-underscore-to-camel-case: true
```

</details>

---

[上一课 · 写数据库连接地址，告诉 Java 去哪里查](05_手写练习逐行精讲_application.yml_连接数据库.md) · **[下一课 · 把两个字段的 User 改成一行数据库记录](07_手写练习逐行精讲_User.java.md)**
