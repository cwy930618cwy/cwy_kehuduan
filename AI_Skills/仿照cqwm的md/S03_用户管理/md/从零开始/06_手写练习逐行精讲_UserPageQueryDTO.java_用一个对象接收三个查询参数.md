# S03 · 06　用一个对象接收三个查询参数

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-pojo/src/main/java/com/sky/dto/UserPageQueryDTO.java) · [文件说明](../sky-pojo/src/main/java/com/sky/dto/UserPageQueryDTO.java.md)

**接收条件，封装结果**　搜索 xiao、看第 2 页、每页 10 条，前端会发出三个参数。把它们放进同一个查询对象，就能一路传到 Mapper。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-pojo\src\main\java\com\sky\dto\UserPageQueryDTO.java
```

1. 在手写区展开 `sky-pojo → src → main → java → com → sky → dto`。缺少哪一级目录就在它的上一级右击 **新建 → 目录**，只填缺少的名字。
2. 右击最后一级目录，选 **新建 → 文件**，输入 `UserPageQueryDTO.java`。如果用「新建 → Java 类」，只保留一份 package、类声明和最后的大括号。
3. 把下面这份完整文件写进去。

## 这次只写这一段

```java
// 接收网页参数。
package com.sky.dto;

// 生成访问器，供 Spring 和业务层读写。
import lombok.Data;
// 沿用参考项目的序列化接口。
import java.io.Serializable;

// Spring MVC 把地址问号后的同名参数放进这个对象。
@Data
public class UserPageQueryDTO implements Serializable {

    // 搜索框里的账号片段，留空时查全部账号。
    private String username;

    // PageHelper 的页码从 1 开始。
    private int page = 1;

    // 每页默认显示 10 个用户。
    private int pageSize = 10;
}
```

## 逐行读懂

表中行号对照上方链接里的完成版 `UserPageQueryDTO.java` 第 1～21 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 1～7 | 放在 dto 包，@Data 需要的注解由已引入的 Lombok 提供。 |
| 9～11 | Spring 按查询参数名称设置字段。类名沿用 EmployeePageQueryDTO 的命名结构。 |
| 13～14 | username 是搜索框中的文字。员工示例用 name，本表只有 username。 |
| 16～17 | page 表示第几页，默认从 1 开始。 |
| 19～21 | pageSize 表示每页最多取多少条，默认 10。 |

**把它放进这次操作里看**　GET /admin/user/page?username=xiao&page=2&pageSize=10 会把 xiao、2、10 分别装进这三个字段。

**对照出处**　[EmployeePageQueryDTO.java](../../../../../../cwy_java_cqwm/sky-pojo/src/main/java/com/sky/dto/EmployeePageQueryDTO.java)

---

[上一课 · 把总条数和本页记录装在一起](05_手写练习逐行精讲_PageResult.java_把总条数和本页记录装在一起.md) · **[下一课 · 编辑为什么还要传编号](07_手写练习逐行精讲_UserDTO.java_编辑为什么还要传编号.md)**
