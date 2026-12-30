# S03 · 24　先写新增和编辑都会用的判断

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/controller/admin/UserController.java) · [文件说明](../sky-server/src/main/java/com/sky/controller/admin/UserController.java.md)

**把五个 HTTP 请求接到 Java**　先把共用的判断写在类底部。后面五个接口都插入到它上面。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\controller\admin\UserController.java
```

1. 展开 `sky-server → src → main → java → com → sky → controller → admin`，双击 `UserController.java`。
2. 在 UserController.java 里定位最后一个顶格的 `}`，在它前面另起一行。下面这段写在类或接口内部，不能放进上一个方法里。

## 这次只写这一段

```java
    // 新增和编辑共用账号长度规则，与 user.username 的宽度一致。
    private boolean validUsername(String username) {
        return StringUtils.hasText(username) && username.trim().length() <= 64;
    }
```

## 逐行读懂

表中行号对照上方链接里的完成版 `UserController.java` 第 95～98 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 95～96 | private 表示只供这个控制器内部调用。参数是表单里的账号。 |
| 97 | hasText 排除 null、空字符串和纯空格。前面成立才执行 trim 和长度判断。 |
| 98 | 结束这个方法，保留文件最后原有的类结束符。 |

**把它放进这次操作里看**　用户表的 username 长度为 64。新增和修改共用这条规则，不再添加手机号、身份证等员工字段。

**对照出处**　[EmployeeController.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/EmployeeController.java) · [CategoryController.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/CategoryController.java) · [ShopController.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/ShopController.java)

---

[上一课 · 在 admin 包另建 UserController](23_手写练习逐行精讲_UserController.java_在 admin 包另建 UserController.md) · **[下一课 · 新增用户复用注册逻辑](25_手写练习逐行精讲_UserController.java_新增用户复用注册逻辑.md)**
