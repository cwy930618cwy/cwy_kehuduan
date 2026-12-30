# S03 · 27　按编号查详情给编辑框回填

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/controller/admin/UserController.java) · [文件说明](../sky-server/src/main/java/com/sky/controller/admin/UserController.java.md)

**把五个 HTTP 请求接到 Java**　点编辑先读一次数据库，表单会显示服务器里的当前值。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\controller\admin\UserController.java
```

1. 展开 `sky-server → src → main → java → com → sky → controller → admin`，双击 `UserController.java`。
2. 找到刚写过的 `private boolean validUsername`。把这节的方法加在它上面的中文注释之前，放在已写的方法之后。

## 这次只写这一段

```java
    // 点编辑时用路径里的编号查询最新资料，避免把密码摘要送到页面。
    @GetMapping("/{id}")
    public Result<UserLoginVO> getById(@PathVariable("id") Long id) {
        // 沿用上一课的按编号查询。
        User user = userService.getById(id);
        if (user == null) {
            return Result.error("用户不存在");
        }
        return Result.success(new UserLoginVO(user.getId(), user.getUsername(), user.getCreateTime()));
    }
```

## 逐行读懂

表中行号对照上方链接里的完成版 `UserController.java` 第 61～70 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 61～63 | 路径里的 {id} 是占位符。GET /admin/user/7 会把数字 7 交给参数 id。 |
| 64～68 | 复用原来的 getById，空结果表示用户已经不存在。 |
| 69～70 | 只取 id、username、createTime 三项组装 UserLoginVO。 |

**把它放进这次操作里看**　用编号查一人返回 data.username。搜索列表返回 data.records，两处取值方式不同。

**对照出处**　[EmployeeController.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/EmployeeController.java) · [CategoryController.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/CategoryController.java) · [ShopController.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/ShopController.java)

---

[上一课 · 让 GET 参数进入分页对象](26_手写练习逐行精讲_UserController.java_让 GET 参数进入分页对象.md) · **[下一课 · 用 PUT 保存新账号](28_手写练习逐行精讲_UserController.java_用 PUT 保存新账号.md)**
