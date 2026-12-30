# S03 · 16　把一页数据和总条数一起返回

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) · [文件说明](../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java.md)

**把 SQL 交给业务层调用**　SQL 里没写 LIMIT，为什么只返回 10 条？答案是调用 Mapper 之前的这一行。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\service\impl\UserServiceImpl.java
```

1. 展开 `sky-server → src → main → java → com → sky → service → impl`，双击 `UserServiceImpl.java`。
2. 在 UserServiceImpl.java 里定位最后一个顶格的 `}`，在它前面另起一行。下面这段写在类或接口内部，不能放进上一个方法里。

## 这次只写这一段

```java
    // 管理端查询账号。分页设置要紧挨着目标查询。
    @Override
    public PageResult pageQuery(UserPageQueryDTO userPageQueryDTO) {
        // 让 PageHelper 计算总数并限制本次查询返回的记录。
        PageHelper.startPage(userPageQueryDTO.getPage(), userPageQueryDTO.getPageSize());
        // 取回当前页的公开资料和总数。
        Page<UserLoginVO> page = userMapper.pageQuery(userPageQueryDTO);
        return new PageResult(page.getTotal(), page.getResult());
    }
```

## 逐行读懂

表中行号对照上方链接里的完成版 `UserServiceImpl.java` 第 89～97 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 89～91 | @Override 表示实现 UserService.pageQuery。 |
| 92～93 | startPage 记住本次查询的页码和数量，后面紧接目标 Mapper 查询，中间不要插入别的查询。 |
| 94～95 | Mapper 用同一组条件筛选记录，插件计算总数和本页记录。 |
| 96～97 | getTotal() 是总条数，getResult() 是本页的资料集合，顺序对应 PageResult 构造方法。 |

**把它放进这次操作里看**　23 条记录，page=3，pageSize=10。total 仍是 23，records 只有最后 3 条。

**对照出处**　[EmployeeServiceImpl.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/impl/EmployeeServiceImpl.java) · [CategoryServiceImpl.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/impl/CategoryServiceImpl.java)

---

[上一课 · 实现类引入分页和复制工具](15_手写练习逐行精讲_UserServiceImpl.java_实现类引入分页和复制工具.md) · **[下一课 · 把编辑表单复制到实体](17_手写练习逐行精讲_UserServiceImpl.java_把编辑表单复制到实体.md)**
