# S03 · 13　在业务接口中引入三个类型

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/service/UserService.java) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/service/UserService.java) · [文件说明](../sky-server/src/main/java/com/sky/service/UserService.java.md)

**把 SQL 交给业务层调用**　Controller 将通过 UserService 调用管理功能。接口要先认识编辑参数、查询参数和分页结果。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\service\UserService.java
```

1. 展开 `sky-server → src → main → java → com → sky → service`，双击 `UserService.java`。
2. 找到第一行 package 声明，光标放到分号后换行。在已有 import 上方补下面几组，原有的 import 全部保留。

## 这次只写这一段

```java
// 编辑账号只接收编号和新账号。
import com.sky.dto.UserDTO;
// 读取页码和搜索条件。
import com.sky.dto.UserPageQueryDTO;
// 复用 CQWM 的分页结果结构。
import com.sky.result.PageResult;
```

## 逐行读懂

表中行号对照上方链接里的完成版 `UserService.java` 第 3～8 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 3～4 | UserDTO 携带编号和新账号。 |
| 5～6 | UserPageQueryDTO 携带用户名片段、页码和条数。 |
| 7～8 | PageResult 统一返回总数和本页多条资料。 |

**把它放进这次操作里看**　保留 UserLoginDTO 和 User 原来的 import。两个类型仍由注册、登录、详情查询使用。 如果原来的类注释还写着“这三个方法”，也把它改成“这些方法”，因为下一步会多出三个。

**对照出处**　[EmployeeService.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/EmployeeService.java) · [CategoryService.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/CategoryService.java)

---

[上一课 · 按主键删除一条记录](12_手写练习逐行精讲_UserMapper.xml_按主键删除一条记录.md) · **[下一课 · 让业务接口说明能做哪些事](14_手写练习逐行精讲_UserService.java_让业务接口说明能做哪些事.md)**
