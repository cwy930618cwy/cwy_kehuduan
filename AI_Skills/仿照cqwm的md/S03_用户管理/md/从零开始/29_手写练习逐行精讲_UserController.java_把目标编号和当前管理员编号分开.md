# S03 · 29　把目标编号和当前管理员编号分开

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/controller/admin/UserController.java) · [文件说明](../sky-server/src/main/java/com/sky/controller/admin/UserController.java.md)

**把五个 HTTP 请求接到 Java**　参考 CQWM 分类删除，用问号参数指定一条记录。本课额外保护当前管理员，避免误删自己。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\controller\admin\UserController.java
```

1. 展开 `sky-server → src → main → java → com → sky → controller → admin`，双击 `UserController.java`。
2. 找到刚写过的 `private boolean validUsername`。把这节的方法加在它上面的中文注释之前，放在已写的方法之后。

## 这次只写这一段

```java
    // 按分类管理的方式读取 ?id=，用会话编号阻止删除当前管理员。
    @DeleteMapping
    public Result<Void> deleteById(@RequestParam("id") Long id, @SessionAttribute("userId") Long currentId) {
        if (id.equals(currentId)) {
            return Result.error("不能删除当前管理员");
        }
        return userService.deleteById(id) ? Result.success() : Result.error("用户不存在");
    }
```

## 逐行读懂

表中行号对照上方链接里的完成版 `UserController.java` 第 86～93 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 86～88 | DELETE /admin/user?id=7 的 7 来自请求。currentId 从服务器会话的 userId 取出。 |
| 89～91 | 比较两个编号，不能删除本人。这个判断在后端也执行。 |
| 92～93 | 调用 deleteById，删除一行返回成功，零行提示用户不存在。 |

**把它放进这次操作里看**　管理员 3 可以删除用户 7。请求删除 3 时会提前返回，因此不会执行 DELETE SQL。

**对照出处**　[EmployeeController.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/EmployeeController.java) · [CategoryController.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/CategoryController.java) · [ShopController.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/ShopController.java)

---

[上一课 · 用 PUT 保存新账号](28_手写练习逐行精讲_UserController.java_用 PUT 保存新账号.md) · **S03 后端手写完成。** [回看五个接口](../01_CQWM对照与五个接口.md) · [回手写目录](00_手写练习目录.md)
