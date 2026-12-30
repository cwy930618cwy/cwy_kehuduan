# 第 10 课答疑 · 已经写了 UserMapper.java，为什么还要新建 XML？

[手写目录](../从零开始/00_手写练习目录.md) · [第 09 课的 Java 接口](../从零开始/09_手写练习逐行精讲_UserMapper.java.md) · [回到第 10 课](../从零开始/10_手写练习逐行精讲_UserMapper.xml_注册.md)

**第 09 课写了 Java 可以调用的 `insert` 方法。第 10 课要告诉 MyBatis，调用这个方法时，往哪张表、哪几列写什么值。** 项目把这条 SQL 放在 `UserMapper.xml` 里。

你已经在 IDEA 右侧打开过 `mysql练习 → cwy_mysql → 表 → user`。当时有四个列名，下面是 **0 行**。这一课就是在写将来点「注册账号」时，怎样把小明变成表里的第一行。

## 1　先看你上节课最后写的那个分号

打开你手写的 [UserMapper.java 第 16 行](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/mapper/UserMapper.java#L16)。

```java
// 注册时，业务层把准备保存的用户对象交给这个方法。
void insert(User user);
```

把这一行拆开看。

| 你写的部分 | 这次注册时代表什么 |
| --- | --- |
| `User user` | 传进来一个 `User` 对象，里面有小明的账号和密码摘要 |
| `insert` | 业务层要调用的方法名 |
| `void` | 调用方不用从这个方法接收返回值 |
| `;` | 方法声明到这里就结束了，下面没有 `{ ... }` 方法体 |

**只看这一行，能知道数据要存到哪张表吗？** 它连表名都没写。叫 `insert` 的方法也可以向订单表里写订单。MyBatis 需要一条明确的 SQL，才能知道你要对数据库做什么。

回想 S02，旧的 `UserMapper.java` 里有 `users.load(...)`、`record.store(...)`，那些 Java 代码负责读写本地文件。第 09 课把它改成了接口，旧的文件读写代码已经拿掉了。现在由 **MyBatis** 负责执行 SQL，你在 XML 里写清具体的 SQL。

## 2　先读 XML 中间两行，就能看懂它要做什么

打开你手写的 [UserMapper.xml 第 7～10 行](../../../../学习仿照cqwm项目/sky-server/src/main/resources/mapper/UserMapper.xml#L7)。先用手遮住第一行和最后一行，只读中间两行。

```xml
<!-- Java 调用 insert 方法时，使用这里的插入语句。 -->
<insert id="insert">
    INSERT INTO `user` (username, password_hash)
    VALUES (#{username}, #{passwordHash})
</insert>
```

- **`INSERT INTO` 这一行**说的是「往 `user` 表加一行，这次给 `username` 和 `password_hash` 两列填值」。
- **`VALUES` 这一行**说的是「第一个值从传进来的对象取 `username`，第二个值取 `passwordHash`」。
- **外面的 `<insert ...>` 和 `</insert>`** 把这条 SQL 包起来，告诉 MyBatis 这是一条插入语句，名字叫 `insert`。

XML 是一种用标签组织内容的文本格式。你以前写过的 `pom.xml` 也使用 XML。**谁读取这个文件，决定这些标签是用来干什么的。** Maven 读取 `pom.xml` 里的依赖，MyBatis 读取 `UserMapper.xml` 里的 SQL。MySQL 收到的是 SQL 和参数，外层 XML 标签由 MyBatis 处理。

## 3　同样叫 insert，两个地方怎么连起来？

把你写过的三个文件按顺序摆在一起。先看程序启动时，再看注册时。

### 程序启动时，MyBatis 先找到文件

你在 [application.yml 第 18～19 行](../../../../学习仿照cqwm项目/sky-server/src/main/resources/application.yml#L18) 已经写过这一段。

```yaml
# 加载资源目录下 mapper 文件夹里的 XML 映射。
mybatis:
  mapper-locations: classpath:mapper/*.xml
```

这里的 `mapper/*.xml` 会匹配 `mapper/UserMapper.xml`。所以这次文件放在 `resources` 下面。两个 mapper 目录从这里分开。

```text
sky-server/src/main/
├─ java/com/sky/mapper/
│  └─ UserMapper.java         业务层可以调用哪些方法
└─ resources/
   ├─ application.yml         连接哪个库、去哪里找 XML
   ├─ db/login.sql            建表时定义 user 表的结构
   └─ mapper/UserMapper.xml   每个方法要执行哪一条 SQL
```

### 点注册时，MyBatis 再找到具体语句

```text
Java 里的接口全名     com.sky.mapper.UserMapper
                              ↕ 要一致
XML 的 namespace      <mapper namespace="com.sky.mapper.UserMapper">

Java 里的方法名       void insert(User user);
                           ↕ 要一致
XML 的语句名          <insert id="insert">
```

MyBatis 把它们合起来，按 `com.sky.mapper.UserMapper.insert` 查找这条语句。这个对应关系就叫**映射**。文件同名方便人找代码，实际对应要看 `namespace` 和 `id`。

你在接口上加了 `@Mapper`，项目就可以让 MyBatis 为它提供一个能被 Java 调用的对象。业务层执行 `userMapper.insert(user)` 时，这个对象会按上面的名字找到 SQL，交给数据库执行。所以本课不用手写 `UserMapperImpl.java`。

## 4　跟着小明走一遍，两个值到底是怎么进去的？

下面提前看一眼[第 15 课的注册方法](../从零开始/15_手写练习逐行精讲_UserServiceImpl.java_注册.md)。这几行在 **UserServiceImpl.java** 里，今天不用抄进 XML。

```java
// 这些是第 15 课注册方法中的关键步骤，省略了异常处理。
// 先从网页提交的数据中取出账号。
String username = userLoginDTO.getUsername().trim();
// 由业务层把网页密码处理成摘要。
String passwordHash = passwordEncoder.encode(userLoginDTO.getPassword());
// 准备一个 User 对象，把这两个值放进去。
User user = new User();
user.setUsername(username);
user.setPasswordHash(passwordHash);
// 把刚才装好数据的对象传给第 09 课的接口。
userMapper.insert(user);
```

假设账号是 `xiaoming01`，密码摘要用「摘要 A」代表示意。**盯住下面的两条横线，从左往右读。**

```text
传进来的 User 对象          XML 从对象取值             MySQL 写入的列

username = xiaoming01  ──→  #{username}      ──→  username
passwordHash = 摘要 A  ──→  #{passwordHash}  ──→  password_hash
```

`#{...}` 是 MyBatis 的参数占位符。本例给 `insert` 传了一个 `User`，MyBatis 就按里面的属性名读取这个对象。它通过 JDBC 准备的语句可以这样理解。

```sql
-- 只看参数位置。两个问号由程序绑定值，这段不用在 IDEA 控制台执行。
INSERT INTO `user` (username, password_hash) VALUES (?, ?);
```

第一个问号对应 `xiaoming01`，第二个问号对应摘要。**哪一个值进入哪一列，取决于两边的书写顺序。** 这就是为什么上面写 `password_hash`，下面写 `#{passwordHash}`。上面是 MySQL 列名，下面是 Java 属性名。

### 只传了两个值，表里另外两列从哪来？

| id | username | password_hash | create_time |
| --- | --- | --- | --- |
| 7（示例） | xiaoming01 | 摘要 A（示意） | 注册时刻 |
| MySQL 自动编号 | Java 传入 | Java 传入 | MySQL 自动填时间 |

回头看 [login.sql](../../../../学习仿照cqwm项目/sky-server/src/main/resources/db/login.sql)。`id` 写了 `AUTO_INCREMENT`，`create_time` 写了 `DEFAULT CURRENT_TIMESTAMP`。建表时已经约定好了这两项，所以这次只传另外两列。

## 5　容易混淆的三个地方

**已经有 login.sql，怎么又要写 SQL？** 建表时执行 `CREATE TABLE`，目的是让空表存在。以后每注册一个新账号，就要执行一次 `INSERT`，目的是给这张表加一行。只把 XML 保存到项目里，数据库还是原来的行数。

**`<insert id="insert">` 里的 id 是小明的编号吗？** 这里的 `id` 是这条 SQL 的名字，叫 `insert`。表里的 `id` 是某一个用户的数字编号，例如 7。

**Java 连数据库都要新建 XML 吗？** MyBatis 还可以把简单的 SQL 写到 Java 方法的 `@Insert` 注解里。本项目沿用 CQWM 的「Java 接口 + XML」写法，让同一个接口的注册、按账号查询和按编号查询放在一起。两种写法选一种就够了。[MyBatis 入门说明](https://mybatis.org/mybatis-3/zh_CN/getting-started.html) 和 [SQL 参数说明](https://mybatis.org/mybatis-3/zh_CN/sqlmap-xml.html) 可以留到以后再读。

---

**你现在的第 10 课已经写对了。** 你手写的 [UserServiceImpl.java](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) 还保留着上一阶段的 `return userMapper.insert(user);`。第 09 课的 `insert` 已经改成 `void`，所以这里暂时不能直接 `return`。第 15 课会把调用和返回成功分成两行。

下一课仍然用这一个 `UserMapper.xml`。在 `</insert>` 后面、`</mapper>` 前面加入 `<select id="getByUsername">`，登录时就能按账号找到刚注册的小明。

[回看第 10 课的完整 XML](../从零开始/10_手写练习逐行精讲_UserMapper.xml_注册.md) · **[下一课 · 11 按账号查小明](../从零开始/11_手写练习逐行精讲_UserMapper.xml_按账号查.md)**
