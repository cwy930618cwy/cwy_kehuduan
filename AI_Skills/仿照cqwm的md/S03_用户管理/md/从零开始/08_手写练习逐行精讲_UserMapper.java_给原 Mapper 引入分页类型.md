# S03 · 08　给原 Mapper 引入分页类型

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/mapper/UserMapper.java) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/mapper/UserMapper.java) · [文件说明](../sky-server/src/main/java/com/sky/mapper/UserMapper.java.md)

**把 Mapper 接口和 SQL 配对**　上一课已有按账号查一人、按编号查一人和注册。保留这三个方法，只增加列表、更新和删除。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\mapper\UserMapper.java
```

1. 展开 `sky-server → src → main → java → com → sky → mapper`，双击 `UserMapper.java`。
2. 找到第一行 package 声明，光标放到分号后换行。在已有 import 上方补下面几组，原有的 import 全部保留。

## 这次只写这一段

```java
// 接收分页条件。
import com.sky.dto.UserPageQueryDTO;
// 每行只返回三项公开资料。
import com.sky.vo.UserLoginVO;
// PageHelper 为查询结果附加总记录数。
import com.github.pagehelper.Page;
```

## 逐行读懂

表中行号对照上方链接里的完成版 `UserMapper.java` 第 3～8 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 3～4 | UserPageQueryDTO 接收整组搜索条件。 |
| 5～6 | UserLoginVO 已有编号、账号和创建时间，列表正好用到这三项。 |
| 7～8 | Page 要选 com.github.pagehelper 包。它既能装多行，也能提供 getTotal()。 |

**把它放进这次操作里看**　这里的 import 只让 Java 认识类型。下一步才声明调用数据库的方法。

**对照出处**　[EmployeeMapper.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/mapper/EmployeeMapper.java) · [CategoryMapper.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/mapper/CategoryMapper.java)

---

[上一课 · 编辑为什么还要传编号](07_手写练习逐行精讲_UserDTO.java_编辑为什么还要传编号.md) · **[下一课 · 声明列表修改删除三个方法](09_手写练习逐行精讲_UserMapper.java_声明列表修改删除三个方法.md)**
