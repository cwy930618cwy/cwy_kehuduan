# S03 · 25　新增用户复用注册逻辑

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/controller/admin/UserController.java) · [文件说明](../sky-server/src/main/java/com/sky/controller/admin/UserController.java.md)

**把五个 HTTP 请求接到 Java**　新增用户和自己注册，都需要把一个新账号和密码摘要放进 user 表。直接使用上一课已经写好的方法。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\controller\admin\UserController.java
```

1. 展开 `sky-server → src → main → java → com → sky → controller → admin`，双击 `UserController.java`。
2. 找到刚写过的 `private boolean validUsername`。把这节的方法加在它上面的中文注释之前，放在已写的方法之后。

## 这次只写这一段

```java
    // 管理页提交账号和密码。注册成功只返回结果，账号重名返回提示。
    @PostMapping
    public Result<Void> save(@RequestBody UserLoginDTO userLoginDTO) {
        if (!validUsername(userLoginDTO.getUsername()) || !StringUtils.hasText(userLoginDTO.getPassword())) {
            return Result.error("请输入 1 到 64 个字符的账号和非空密码");
        }
        // 复用注册方法计算密码摘要，不改变管理员的登录会话。
        return userService.register(userLoginDTO) ? Result.success() : Result.error("账号已存在");
    }
```

## 逐行读懂

表中行号对照上方链接里的完成版 `UserController.java` 第 38～46 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 38～40 | @PostMapping 没写子路径，因此请求是 POST /admin/user。@RequestBody 把请求体转换成 UserLoginDTO。 |
| 41～43 | 新增要求有账号和非空密码。 |
| 44～46 | register 内部编码密码、调用 insert、处理唯一键冲突。返回 true 走问号后面，false 走冒号后面。 |

**把它放进这次操作里看**　管理员创建小明后，浏览器仍是管理员自己。这个方法只创建用户，不会改写 Session 里的登录编号。

**对照出处**　[EmployeeController.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/EmployeeController.java) · [CategoryController.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/CategoryController.java) · [ShopController.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/ShopController.java)

---

[上一课 · 先写新增和编辑都会用的判断](24_手写练习逐行精讲_UserController.java_先写新增和编辑都会用的判断.md) · **[下一课 · 让 GET 参数进入分页对象](26_手写练习逐行精讲_UserController.java_让 GET 参数进入分页对象.md)**
