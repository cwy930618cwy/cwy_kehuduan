# S03 · 10　按账号筛选并按编号倒序

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/resources/mapper/UserMapper.xml) · [完成版源码](../../../../../sky-server/src/main/resources/mapper/UserMapper.xml) · [文件说明](../sky-server/src/main/resources/mapper/UserMapper.xml.md)

**把 Mapper 接口和 SQL 配对**　列表最常见的两种情况是打开页面看全部账号，或者输入 xiao 只看匹配的账号。两种请求共用一条查询。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\mapper\UserMapper.xml
```

1. 展开 `sky-server → src → main → resources → mapper`，双击 `UserMapper.xml`。
2. 打开原有的 UserMapper.xml，定位最后的 `</mapper>`。把新语句写在它上方，保留原来的 insert、getByUsername、getById。

## 这次只写这一段

```xml
    <!-- 按 UserLoginVO 构造参数顺序取三列，列表不读取密码摘要。 -->
    <select id="pageQuery" resultType="com.sky.vo.UserLoginVO">
        SELECT id, username, create_time
        FROM `user`
        <where>
            <if test="username != null and username != ''">
                AND username LIKE CONCAT('%', #{username}, '%')
            </if>
        </where>
        ORDER BY id DESC
    </select>
```

## 逐行读懂

表中行号对照上方链接里的完成版 `UserMapper.xml` 第 24～34 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 24～27 | pageQuery 对应 Mapper 的同名方法。按 UserLoginVO 构造顺序取三列，故意不查 password_hash。 |
| 28～29 | where 里有条件才生成 WHERE。if 同时排除 null 和空串。 |
| 30～32 | CONCAT 把 xiao 两侧加上百分号，LIKE 可以匹配 xiaoming。#{username} 交由 MyBatis 绑定，where 自动去掉前面的 AND。 |
| 33～34 | 按唯一编号倒序。翻页时记录顺序明确，新建用户在最前。 |

**把它放进这次操作里看**　空关键词时不生成 WHERE，结果按编号倒序。只取多少行由后面的 PageHelper 决定。

**对照出处**　[EmployeeMapper.xml](../../../../../../cwy_java_cqwm/sky-server/src/main/resources/mapper/EmployeeMapper.xml) · [CategoryMapper.xml](../../../../../../cwy_java_cqwm/sky-server/src/main/resources/mapper/CategoryMapper.xml)

---

[上一课 · 声明列表修改删除三个方法](09_手写练习逐行精讲_UserMapper.java_声明列表修改删除三个方法.md) · **[下一课 · 只修改指定用户的账号](11_手写练习逐行精讲_UserMapper.xml_只修改指定用户的账号.md)**
