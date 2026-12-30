# S03 · 07　编辑为什么还要传编号

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-pojo/src/main/java/com/sky/dto/UserDTO.java) · [文件说明](../sky-pojo/src/main/java/com/sky/dto/UserDTO.java.md)

**接收条件，封装结果**　小明把账号从 xiaoming 改成 xiaoming2。只知道新账号，数据库怎么知道原先要改谁？

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-pojo\src\main\java\com\sky\dto\UserDTO.java
```

1. 在手写区展开 `sky-pojo → src → main → java → com → sky → dto`。缺少哪一级目录就在它的上一级右击 **新建 → 目录**，只填缺少的名字。
2. 右击最后一级目录，选 **新建 → 文件**，输入 `UserDTO.java`。如果用「新建 → Java 类」，只保留一份 package、类声明和最后的大括号。
3. 把下面这份完整文件写进去。

## 这次只写这一段

```java
// 接收网页参数。
package com.sky.dto;

// 生成访问器，供 Spring 和业务层读写。
import lombok.Data;
// 沿用参考项目的序列化接口。
import java.io.Serializable;

// 编辑只接收目标编号和新账号，保留密码和注册时间。
@Data
public class UserDTO implements Serializable {

    // 详情接口返回的用户编号。
    private Long id;

    // 编辑框里填写的新账号。
    private String username;
}
```

## 逐行读懂

表中行号对照上方链接里的完成版 `UserDTO.java` 第 1～18 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 1～7 | 这是 dto 包中另一个文件，保留已有的 UserLoginDTO。 |
| 9～11 | @Data 提供 getId、getUsername 等方法。 |
| 13～14 | id 是旧记录的固定编号。用 Long 允许控制器区分缺少编号和传了一个数字。 |
| 16～18 | username 是输入的新值。对象中没有 passwordHash 和 createTime。 |

**把它放进这次操作里看**　编辑提交 {"id":7,"username":"xiaoming2"}。第 7 行的编号和身份不变，只有账号改变。

**对照出处**　[EmployeeDTO.java](../../../../../../cwy_java_cqwm/sky-pojo/src/main/java/com/sky/dto/EmployeeDTO.java)

---

[上一课 · 用一个对象接收三个查询参数](06_手写练习逐行精讲_UserPageQueryDTO.java_用一个对象接收三个查询参数.md) · **[下一课 · 给原 Mapper 引入分页类型](08_手写练习逐行精讲_UserMapper.java_给原 Mapper 引入分页类型.md)**
