# S03 · 09　声明列表修改删除三个方法

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/mapper/UserMapper.java) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/mapper/UserMapper.java) · [文件说明](../sky-server/src/main/java/com/sky/mapper/UserMapper.java.md)

**把 Mapper 接口和 SQL 配对**　先把 Java 这边的三个方法名定下来。后面 XML 的三个 id 要逐字相同。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\mapper\UserMapper.java
```

1. 展开 `sky-server → src → main → java → com → sky → mapper`，双击 `UserMapper.java`。
2. 在 UserMapper.java 里定位最后一个顶格的 `}`，在它前面另起一行。下面这段写在类或接口内部，不能放进上一个方法里。

## 这次只写这一段

```java
    // 按账号筛选用户，返回带总数的当前页。
    Page<UserLoginVO> pageQuery(UserPageQueryDTO userPageQueryDTO);

    // 按编号修改账号，返回匹配的记录数。
    int update(User user);

    // 删除指定编号的一行，返回删除条数。
    int deleteById(@Param("id") Long id);
```

## 逐行读懂

表中行号对照上方链接里的完成版 `UserMapper.java` 第 30～37 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 30～31 | pageQuery 收一个查询对象，返回 `Page<UserLoginVO>`。尖括号里是每行的类型。 |
| 33～34 | update 接收已有的 User 实体。int 用来报告数据库返回的行数。 |
| 36～37 | deleteById 只接收一个编号。@Param 给这个参数命名为 id，XML 用 #{id} 读它。 |

**把它放进这次操作里看**　新增继续调用 insert，详情继续调用 getById。五个管理操作里只要补这三个方法。

**对照出处**　[EmployeeMapper.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/mapper/EmployeeMapper.java) · [CategoryMapper.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/mapper/CategoryMapper.java)

---

[上一课 · 给原 Mapper 引入分页类型](08_手写练习逐行精讲_UserMapper.java_给原 Mapper 引入分页类型.md) · **[下一课 · 按账号筛选并按编号倒序](10_手写练习逐行精讲_UserMapper.xml_按账号筛选并按编号倒序.md)**
