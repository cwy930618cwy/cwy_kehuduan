# S03 · 23　在 admin 包另建 UserController

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/controller/admin/UserController.java) · [文件说明](../sky-server/src/main/java/com/sky/controller/admin/UserController.java.md)

**把五个 HTTP 请求接到 Java**　原来的 controller/user/UserController.java 负责用户自己登录。现在要由管理端操作用户，按 CQWM 的分包方式另开一个文件。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\controller\admin\UserController.java
```

1. 在手写区展开 `sky-server → src → main → java → com → sky → controller → admin`。缺少哪一级目录就在它的上一级右击 **新建 → 目录**，只填缺少的名字。
2. 右击最后一级目录，选 **新建 → 文件**，输入 `UserController.java`。如果用「新建 → Java 类」，只保留一份 package、类声明和最后的大括号。
3. 写下面的包名、导入和类骨架。最后单独一行的 `}` 是类结尾，后续方法都写在它前面。

## 这次只写这一段

```java
// 管理用户的接口，与用户自己登录的接口分包。
package com.sky.controller.admin;

// 编辑时接收 id 和 username。
import com.sky.dto.UserDTO;
// 新增账号复用已有注册表单。
import com.sky.dto.UserLoginDTO;
// 列表接收搜索词、页码和每页条数。
import com.sky.dto.UserPageQueryDTO;
// 用户详情来自业务层查询结果。
import com.sky.entity.User;
// 分页返回总数和本页记录。
import com.sky.result.PageResult;
// 所有管理接口复用统一响应。
import com.sky.result.Result;
// 复用注册和按编号查询的方法。
import com.sky.service.UserService;
// 向页面返回三项公开资料。
import com.sky.vo.UserLoginVO;
// 由 Spring 注入业务层实现。
import org.springframework.beans.factory.annotation.Autowired;
// 将账号唯一键冲突转为易读提示。
import org.springframework.dao.DuplicateKeyException;
// 判断表单是否只有空白。
import org.springframework.util.StringUtils;
// 下面的注解分别绑定请求方法、路径、参数、会话及响应。
import org.springframework.web.bind.annotation.*;

// 和 CQWM 两个 ShopController 一样，给同名控制器指定独立的 Bean 名。
@RestController("adminUserController")
@RequestMapping("/admin/user")
public class UserController {

    // 实际调用的是 UserServiceImpl。
    @Autowired
    private UserService userService;
}
```

## 逐行读懂

表中行号对照上方链接里的完成版 `UserController.java` 第 1～36 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 1～9 | 核对 package 结尾为 controller.admin。编辑、注册、查询分别采用三种输入对象。 |
| 10～19 | 引入实体、两种返回结果、业务接口和公开资料类型。 |
| 20～27 | 引入注入、重名异常、文本判断和请求注解。这里的星号表示同一注解包。 |
| 29～32 | 两个同名类在不同包。仿照原项目的 ShopController，用 adminUserController 作为 Bean 名，用 /admin/user 作为地址前缀。 |
| 34～36 | 把原来的 UserService 注入进来，不用新建第二份业务实现。 |

**把它放进这次操作里看**　adminUserController 解决的是 Spring 里的重名。/admin/user 解决的是网页该向哪个地址发送请求。

**对照出处**　[EmployeeController.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/EmployeeController.java) · [CategoryController.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/CategoryController.java) · [ShopController.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/ShopController.java)

---

[上一课 · 只拦住管理端请求](22_手写练习逐行精讲_WebMvcConfiguration.java_只拦住管理端请求.md) · **[下一课 · 先写新增和编辑都会用的判断](24_手写练习逐行精讲_UserController.java_先写新增和编辑都会用的判断.md)**
