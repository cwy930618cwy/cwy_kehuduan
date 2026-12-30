# 24　userMapper.insert(user) 如何把两个值送进 SQL？

小明注册　/　[上一课 · 23](23_从DTO到User.md) · [分步目录](00_分步学习目录.md) · [手写顺序](../从零开始/00_手写练习目录.md)

沿着一个参数走，先找调用处，再找方法签名，最后把列名和占位符上下对齐。

[UserServiceImpl.java](../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) · 第 48–50 行

```java
try {
    userMapper.insert(user);
    return true;
```

[UserMapper.java](../../../../../sky-server/src/main/java/com/sky/mapper/UserMapper.java) · 第 15–16 行

```java
// 注册时插入账号和密码摘要。账号重复时数据库触发唯一键异常。
void insert(User user);
```

`void` 说明调用方不接收插入方法的返回值。`User user` 说明传入一个对象。用接口的全名与方法名定位到 XML 里的 insert。

[UserMapper.xml](../../../../../sky-server/src/main/resources/mapper/UserMapper.xml) · 第 6–10 行

```xml
<!-- 注册只写入账号和摘要，编号和创建时间由 MySQL 填写。 -->
<insert id="insert">
    INSERT INTO `user` (username, password_hash)
    VALUES (#{username}, #{passwordHash})
</insert>
```

```text
数据库列       username                 password_hash
                  ↑                          ↑
SQL 参数       #{username}              #{passwordHash}
                  ↑                          ↑
Java 属性      user.getUsername()       user.getPasswordHash()
                  ↑                          ↑
本次值         xiaoming                 H1
```

`INSERT INTO` 指出目标表和要写的列。`VALUES` 用相同顺序给这些列提供值。`#{...}` 表示让 MyBatis 取参数并绑定到 SQL，占位符里面写 Java 属性名。

第二列的数据库名中间有下划线，Java 属性用大写 H。这里由两边在 SQL 里的位置建立对应关系。

---

数据库收到两项。省略 id 和 create_time 是为了让表本身的规则填入它们。

[下一课 · 25　MySQL 已经生成 id，为什么 Java 里的 user.id 还能是 null？](25_插入后谁拿到了编号.md)
