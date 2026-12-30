# S03 · 28　用 PUT 保存新账号

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/controller/admin/UserController.java) · [文件说明](../sky-server/src/main/java/com/sky/controller/admin/UserController.java.md)

**把五个 HTTP 请求接到 Java**　输入新账号后，浏览器把选中行的编号和输入的文字放在同一个请求体里。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\controller\admin\UserController.java
```

1. 展开 `sky-server → src → main → java → com → sky → controller → admin`，双击 `UserController.java`。
2. 找到刚写过的 `private boolean validUsername`。把这节的方法加在它上面的中文注释之前，放在已写的方法之后。

## 这次只写这一段

```java
    // 保存编辑结果。用主键定位用户，只允许改账号。
    @PutMapping
    public Result<Void> update(@RequestBody UserDTO userDTO) {
        if (userDTO.getId() == null || !validUsername(userDTO.getUsername())) {
            return Result.error("请选择用户并填写 1 到 64 个字符的账号");
        }
        userDTO.setUsername(userDTO.getUsername().trim());
        try {
            return userService.update(userDTO) ? Result.success() : Result.error("用户不存在");
        } catch (DuplicateKeyException duplicate) {
            return Result.error("账号已存在");
        }
    }
```

## 逐行读懂

表中行号对照上方链接里的完成版 `UserController.java` 第 72～84 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 72～74 | PUT /admin/user 用 UserDTO 接收 JSON。 |
| 75～78 | 必须有目标 ID 和新账号，写入前去掉两端空格。 |
| 79～80 | 正常更新返回成功。编号已不存在时返回提示。 |
| 81～84 | 数据库拒绝重名，捕获 DuplicateKeyException 并告知网页保留输入重新改。 |

**把它放进这次操作里看**　编号 7 改名成功后仍为 7，旧账号不能再用来登录，原密码仍可配合新账号使用。

**对照出处**　[EmployeeController.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/EmployeeController.java) · [CategoryController.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/CategoryController.java) · [ShopController.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/ShopController.java)

---

[上一课 · 按编号查详情给编辑框回填](27_手写练习逐行精讲_UserController.java_按编号查详情给编辑框回填.md) · **[下一课 · 把目标编号和当前管理员编号分开](29_手写练习逐行精讲_UserController.java_把目标编号和当前管理员编号分开.md)**
