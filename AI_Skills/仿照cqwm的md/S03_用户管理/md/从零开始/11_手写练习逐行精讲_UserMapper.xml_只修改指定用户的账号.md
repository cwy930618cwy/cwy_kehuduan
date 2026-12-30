# S03 · 11　只修改指定用户的账号

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/resources/mapper/UserMapper.xml) · [完成版源码](../../../../../sky-server/src/main/resources/mapper/UserMapper.xml) · [文件说明](../sky-server/src/main/resources/mapper/UserMapper.xml.md)

**把 Mapper 接口和 SQL 配对**　编辑第 7 个用户时，SQL 要同时写清楚改哪一列、定位哪一行。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\mapper\UserMapper.xml
```

1. 展开 `sky-server → src → main → resources → mapper`，双击 `UserMapper.xml`。
2. 打开原有的 UserMapper.xml，定位最后的 `</mapper>`。把新语句写在它上方，保留原来的 insert、getByUsername、getById。

## 这次只写这一段

```xml
    <!-- 只更新账号，编号决定更新哪一行。 -->
    <update id="update">
        UPDATE `user` SET username = #{username}
        WHERE id = #{id}
    </update>
```

## 逐行读懂

表中行号对照上方链接里的完成版 `UserMapper.xml` 第 36～40 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 36～37 | update 标签的 id 对应 UserMapper.update。 |
| 38 | SET 左边的 username 是表里的列，右边 #{username} 取 Java 对象的新账号。 |
| 39～40 | WHERE id = #{id} 只定位指定主键。这行必须连同 UPDATE 一起写。 |

**把它放进这次操作里看**　传入 id 7、username xiaoming2，其他用户、密码摘要和注册时间全部保留。

**对照出处**　[EmployeeMapper.xml](../../../../../../cwy_java_cqwm/sky-server/src/main/resources/mapper/EmployeeMapper.xml) · [CategoryMapper.xml](../../../../../../cwy_java_cqwm/sky-server/src/main/resources/mapper/CategoryMapper.xml)

---

[上一课 · 按账号筛选并按编号倒序](10_手写练习逐行精讲_UserMapper.xml_按账号筛选并按编号倒序.md) · **[下一课 · 按主键删除一条记录](12_手写练习逐行精讲_UserMapper.xml_按主键删除一条记录.md)**
