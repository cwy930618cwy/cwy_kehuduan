# S02B · 12　写刷新时按编号查询的 SELECT

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/mapper/UserMapper.xml) · [文件说明](../sky-server/src/main/resources/mapper/UserMapper.xml.md)

小明登录后，会话会记住编号 7。刷新时只需根据这个编号重新取资料，所以再写一个按主键查人的查询。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\mapper\UserMapper.xml
```

1. 找到刚才那条 `getByUsername` 的结束标签 `</select>`，在它后面空一行。
2. 把下方五行写到最后一个 `</mapper>` 上面，两条 select 左边对齐。
3. 保留前面的 insert 和第一条 select。这里仍然只有一对 mapper 根标签。

## 增加按 id 查询的 select

```xml
    <!-- 刷新时按会话中的编号查用户，无需再读取密码摘要。 -->
    <select id="getById" resultType="com.sky.entity.User">
        SELECT id, username, create_time
        FROM `user` WHERE id = #{id}
    </select>
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～2 | `getById` | 这次把 id 属性值写成 Java 接口中第三个方法的名字。 |
| 2 | `resultType` | 返回的仍是一份 User，所以继续用相同的实体类型。 |
| 3 | `id, username, create_time` | 只查展示需要的三列，这次没有核对密码的任务。 |
| 4 | `WHERE id = #{id}` | 等号左边是主键列，右边的 id 对应 `@Param("id")`。调用时传入 7，按主键找小明。 |
| 5 | `</select>` | 结束第三条映射，不要在这一行后重复补一对 mapper 标签。 |

### 连续三个 id 各指什么？

| 位置 | 含义 |
| --- | --- |
| `<select id="getById">` | 给这一条 SQL 起名字 |
| `WHERE id` | 表中的列 |
| `#{id}` | 调用 Java 方法时传入的值 |

至此一个接口配一份 XML，三个方法各有一条语句。

## 全部写完后的对照

下面是前几步拼好的整个文件，只用来找位置，**不用再写第二遍**。

<details>
<summary>展开查看 UserMapper.xml 全文</summary>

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

    <!-- 登录时根据账号查出记录，密码摘要仅供业务层比对。 -->
    <select id="getByUsername" resultType="com.sky.entity.User">
        SELECT id, username, password_hash, create_time
        FROM `user` WHERE username = #{username}
    </select>

    <!-- 刷新时按会话中的编号查用户，无需再读取密码摘要。 -->
    <select id="getById" resultType="com.sky.entity.User">
        SELECT id, username, create_time
        FROM `user` WHERE id = #{id}
    </select>
</mapper>
```

</details>

---

[上一课 · 写登录时按账号查询的 SELECT](11_手写练习逐行精讲_UserMapper.xml_按账号查.md) · **[下一课 · 给业务接口加上按编号查人的方法](13_手写练习逐行精讲_UserService.java.md)**
