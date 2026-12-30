# S03 · 15　实现类引入分页和复制工具

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) · [文件说明](../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java.md)

**把 SQL 交给业务层调用**　同一组参数在接口里只出现于声明，在实现类里才需要真正调用工具。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\service\impl\UserServiceImpl.java
```

1. 展开 `sky-server → src → main → java → com → sky → service → impl`，双击 `UserServiceImpl.java`。
2. 找到第一行 package 声明，光标放到分号后换行。在已有 import 上方补下面几组，原有的 import 全部保留。

## 这次只写这一段

```java
// 编辑账号只接收编号和新账号。
import com.sky.dto.UserDTO;
// 读取页码和搜索条件。
import com.sky.dto.UserPageQueryDTO;
// 复用 CQWM 的分页结果结构。
import com.sky.result.PageResult;
// 每条公开资料只含编号、账号和注册时间。
import com.sky.vo.UserLoginVO;
// 读取 MyBatis 分页结果。
import com.github.pagehelper.Page;
// 设置紧随其后的查询所用的页码和条数。
import com.github.pagehelper.PageHelper;
// 复制同名的编号和账号。
import org.springframework.beans.BeanUtils;
```

## 逐行读懂

表中行号对照上方链接里的完成版 `UserServiceImpl.java` 第 3～16 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 3～8 | 与 UserService 使用同一套 DTO 和分页结果。 |
| 9～12 | UserLoginVO 是单行公开资料，Page 是装着多行的查询结果。 |
| 13～14 | PageHelper 用于指定页码和数量。 |
| 15～16 | 选 org.springframework.beans.BeanUtils，与 CQWM 员工编辑使用同一工具。 |

**把它放进这次操作里看**　从 UserServiceImpl 继续写，已有的 passwordEncoder、register、login 和 getById 不动。

**对照出处**　[EmployeeServiceImpl.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/impl/EmployeeServiceImpl.java) · [CategoryServiceImpl.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/impl/CategoryServiceImpl.java)

---

[上一课 · 让业务接口说明能做哪些事](14_手写练习逐行精讲_UserService.java_让业务接口说明能做哪些事.md) · **[下一课 · 把一页数据和总条数一起返回](16_手写练习逐行精讲_UserServiceImpl.java_把一页数据和总条数一起返回.md)**
