# 14　MyBatis 到哪里找 UserMapper.xml？

启动与数据库　/　[上一课 · 13](13_拆开连接地址和两个端口.md) · [分步目录](00_分步学习目录.md) · [手写顺序](../从零开始/00_手写练习目录.md)

在 [xiaopi.yml 的最后一段](../数据库/小皮从零开始/08_让Java连接小皮.md) 看 `mybatis`。它和 `spring` 平级。原项目 [application.yml](../../../../../sky-server/src/main/resources/application.yml) 里沿用相同的映射设置。

```yaml
mybatis:
  # 加载 resources/mapper 下的 SQL 映射。
  mapper-locations: classpath:mapper/*.xml
  configuration:
    # 把表里的 password_hash 和 create_time 映射到 Java 的驼峰字段。
    map-underscore-to-camel-case: true
```

把 `classpath:mapper/*.xml` 分成三段。

1. `classpath:` 指程序运行时能找到的资源位置。本项目里写在 `src/main/resources` 的文件会被 Maven 复制到 `target/classes`。
2. `mapper/` 指这个位置下面的 mapper 文件夹。
3. `*.xml` 表示选取该目录中扩展名为 .xml 的映射文件。

```text
写代码时   sky-server/src/main/resources/mapper/UserMapper.xml
编译之后   sky-server/target/classes/mapper/UserMapper.xml
配置写法   classpath:mapper/*.xml
```

### 下面的 true 影响什么

数据库把注册时间叫 `create_time`，Java 对象把它叫 `createTime`。自动映射开启后，下划线后面的字母转为大写。`password_hash` 同理变成 `passwordHash`。

`db/login.sql` 是普通建表文件，这次由你在 IDEA 的查询控制台执行。[UserMapper.xml](../../../../../sky-server/src/main/resources/mapper/UserMapper.xml) 包含多条按名字区分的语句，MyBatis 先加载它，等相应方法被调用再执行具体语句。

---

先找到文件，再看文件第一层的 namespace 指向谁。

[下一课 · 15　UserMapper 只有一排分号，到底谁在执行它？](15_接口为什么没有实现类.md)
