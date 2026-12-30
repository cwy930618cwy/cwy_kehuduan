# S02B · 10　新建映射文件，先写注册的 INSERT

**[先看图解 · 已经写了 UserMapper.java，为什么还要新建 XML？](../答疑/10_为什么要新建UserMapper.xml.md)**　跟着小明注册一次，看 `userMapper.insert(user)` 怎么找到 SQL，再看账号和密码摘要分别写进哪一列。

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/mapper/UserMapper.xml) · [文件说明](../sky-server/src/main/resources/mapper/UserMapper.xml.md)

上一课写完了三个方法名。这次换到 resources 目录，先把 `insert(User user)` 对应的 SQL 写出来。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\mapper\UserMapper.xml
```

1. 展开手写版 `sky-server → src → main → resources`，找到已有的 `application.yml` 和 `db` 目录。
2. 右击 **resources → 新建 → 目录**，输入 `mapper`。它与 db 同级。之前有 Java 接口的 mapper 是另一个目录。
3. 右击这个新建的 **mapper → 新建 → 文件**，输入 `UserMapper.xml`。
4. 先写第 1～4 行和最后的 `</mapper>`。在开头与结尾之间留一行空行，写第 6～10 行的插入语句。

## 先写第一版完整 XML

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE mapper PUBLIC "-//mybatis.org//DTD Mapper 3.0//EN" "https://mybatis.org/dtd/mybatis-3-mapper.dtd">
<!-- namespace 写 Java 接口的完整名称，下面的 id 写方法名。 -->
<mapper namespace="com.sky.mapper.UserMapper">

    <!-- 注册只写入账号和摘要，编号和创建时间由 MySQL 填写。 -->
    <insert id="insert">
        INSERT INTO `user` (username, password_hash)
        VALUES (#{username}, #{passwordHash})
    </insert>
</mapper>
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1 | `<?xml` | 声明文件使用 XML 1.0、UTF-8 编码。 |
| 2 | `DOCTYPE mapper` | 声明这是 MyBatis 的 Mapper XML。整行照写，保留引号和最后的右尖括号。 |
| 3～4 | `namespace` | 把第 09 课的包名 com.sky.mapper 和接口名 UserMapper 用点连起来。这里指向 Java 接口。 |
| 6～7 | `insert id="insert"` | 标签表示插入，id 的值必须对上 Java 的 insert 方法名。 |
| 8 | `INSERT INTO` | 选中 user 表，只指定 username 和 password_hash 两列。表名两边是反引号。 |
| 9 | `VALUES` | 括号里的值与上一行的列一一对应。`#{username}` 读 User.username，`#{passwordHash}` 读 User.passwordHash。 |
| 10～11 | `</insert>、</mapper>` | 第一个关掉本条 SQL，第二个关掉整份映射。下两课都要写在这两个标签之间。 |

### 两个名字为什么写得不一样？

```text
SQL 列名         username       password_hash
                    ↑                 ↑
Java 对象属性     username       passwordHash
```

第 8 行用数据库列名，第 9 行用 Java 属性名。id 和 create_time 由第 03 课的表规则生成，所以本次写两列就够。

---

[上一课 · 把读写文件的类改成数据库接口](09_手写练习逐行精讲_UserMapper.java.md) · **[下一课 · 写登录时按账号查询的 SELECT](11_手写练习逐行精讲_UserMapper.xml_按账号查.md)**
