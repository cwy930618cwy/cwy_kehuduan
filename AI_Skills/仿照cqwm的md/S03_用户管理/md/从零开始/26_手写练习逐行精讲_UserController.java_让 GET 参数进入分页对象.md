# S03 · 26　让 GET 参数进入分页对象

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/controller/admin/UserController.java) · [文件说明](../sky-server/src/main/java/com/sky/controller/admin/UserController.java.md)

**把五个 HTTP 请求接到 Java**　这次请求不带 JSON，参数写在地址的问号后面。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\controller\admin\UserController.java
```

1. 展开 `sky-server → src → main → java → com → sky → controller → admin`，双击 `UserController.java`。
2. 找到刚写过的 `private boolean validUsername`。把这节的方法加在它上面的中文注释之前，放在已写的方法之后。

## 这次只写这一段

```java
    // 按账号分页。限制一次查询的条数，避免无界查询。
    @GetMapping("/page")
    public Result<PageResult> page(UserPageQueryDTO query) {
        if (query.getPage() < 1 || query.getPageSize() < 1 || query.getPageSize() > 100) {
            return Result.error("页码从 1 开始，每页可查 1 到 100 条");
        }
        // 去掉搜索词两端空格，空串由 XML 忽略。
        if (query.getUsername() != null) {
            query.setUsername(query.getUsername().trim());
        }
        return Result.success(userService.pageQuery(query));
    }
```

## 逐行读懂

表中行号对照上方链接里的完成版 `UserController.java` 第 48～59 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 48～50 | 类前缀加 /page。框架根据名字把查询串放进 UserPageQueryDTO。 |
| 51～53 | page 从 1 开始，pageSize 限制为 1 到 100，防止一次取整张表。 |
| 54～57 | 有关键词时才修剪首尾空格。 |
| 58～59 | Service 返回 PageResult，控制器用 Result.success 放到 data 里。 |

**把它放进这次操作里看**　查询结果中 `data.total` 给底部总数用，`data.records` 给表格用。

**对照出处**　[EmployeeController.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/EmployeeController.java) · [CategoryController.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/CategoryController.java) · [ShopController.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/ShopController.java)

---

[上一课 · 新增用户复用注册逻辑](25_手写练习逐行精讲_UserController.java_新增用户复用注册逻辑.md) · **[下一课 · 按编号查详情给编辑框回填](27_手写练习逐行精讲_UserController.java_按编号查详情给编辑框回填.md)**
