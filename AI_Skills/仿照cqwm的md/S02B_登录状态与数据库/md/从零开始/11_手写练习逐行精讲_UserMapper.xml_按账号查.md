# S02B · 11　写登录时按账号查询的 SELECT

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/mapper/UserMapper.xml) · [文件说明](../sky-server/src/main/resources/mapper/UserMapper.xml.md)

现在补第二个方法 `getByUsername`。登录时小明只知道自己的账号，所以第一条查询要用账号去找这一行。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\mapper\UserMapper.xml
```

1. 继续打开手写版 `resources → mapper → UserMapper.xml`。
2. 把光标放到上次的 `</insert>` 后面，按两次 Enter。下面仍要保留 `</mapper>`。
3. 写下面 5 行。不要重复写 XML 声明、DOCTYPE、mapper 根标签。

## 在 insert 后面增加第一条 select

```xml
    <!-- 登录时根据账号查出记录，密码摘要仅供业务层比对。 -->
    <select id="getByUsername" resultType="com.sky.entity.User">
        SELECT id, username, password_hash, create_time
        FROM `user` WHERE username = #{username}
    </select>
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～2 | `select id="getByUsername"` | select 表示查询。id 的大小写要与接口方法 `getByUsername` 完全一致。 |
| 2 | `resultType="com.sky.entity.User"` | 每条查询结果要映射到第 07 课的 User，得到含密码摘要的内部记录。 |
| 3 | `SELECT` | 列出需要的四列。登录要核对密码，因此这一次把 password_hash 也查出来。 |
| 4 | `FROM ... WHERE` | FROM 后面是表名。等号左边是表中的 username 列，右边 `#{username}` 来自第 09 课的 `@Param("username")`。 |
| 5 | `</select>` | 这条查询到这里结束。整个文件的结束标签仍在更下面。 |

### 把方法与 SQL 连起来

```text
接口声明的参数名  @Param("username")
                          ↓
XML 取值         #{username}
                          ↓
本次传入的值      xiaoming
```

查到小明只说明账号存在。核对密码是第 16 课业务层的事。

---

[上一课 · 新建映射文件，先写注册的 INSERT](10_手写练习逐行精讲_UserMapper.xml_注册.md) · **[下一课 · 写刷新时按编号查询的 SELECT](12_手写练习逐行精讲_UserMapper.xml_按编号查.md)**
