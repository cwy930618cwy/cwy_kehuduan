# S03 · 14　让业务接口说明能做哪些事

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/service/UserService.java) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/service/UserService.java) · [文件说明](../sky-server/src/main/java/com/sky/service/UserService.java.md)

**把 SQL 交给业务层调用**　Mapper 关注数据库返回的行数。Service 对调用者说的是这次操作是否成功。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\service\UserService.java
```

1. 展开 `sky-server → src → main → java → com → sky → service`，双击 `UserService.java`。
2. 在 UserService.java 里定位最后一个顶格的 `}`，在它前面另起一行。下面这段写在类或接口内部，不能放进上一个方法里。

## 这次只写这一段

```java
    // 管理页传入条件，返回总数和当前页。
    PageResult pageQuery(UserPageQueryDTO userPageQueryDTO);

    // 目标存在时更新账号，重名由数据库唯一键拒绝。
    boolean update(UserDTO userDTO);

    // 删除成功返回 true，找不到目标返回 false。
    boolean deleteById(Long id);
```

## 逐行读懂

表中行号对照上方链接里的完成版 `UserService.java` 第 27～34 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 27～28 | pageQuery 输入查询对象，返回 PageResult。 |
| 30～31 | update 接收 UserDTO，把更新一行解释成 true。 |
| 33～34 | deleteById 接收用户编号，用布尔值告诉控制器是否删到了记录。 |

**把它放进这次操作里看**　方法声明到分号为止。真正的执行顺序接下来写进 impl 文件。

**对照出处**　[EmployeeService.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/EmployeeService.java) · [CategoryService.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/CategoryService.java)

---

[上一课 · 在业务接口中引入三个类型](13_手写练习逐行精讲_UserService.java_在业务接口中引入三个类型.md) · **[下一课 · 实现类引入分页和复制工具](15_手写练习逐行精讲_UserServiceImpl.java_实现类引入分页和复制工具.md)**
