# S03　先看 CQWM 原来怎么写，再看本课改了什么

[完成版和使用步骤](00_用户管理.md) · [手写目录](从零开始/00_手写练习目录.md) · [一次改名的完整过程](02_图解一次改名与删除.md)

原项目 [用户端 UserController](../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/user/UserController.java) 只有微信登录。管理端有员工管理，员工有启用和禁用。**本地这份 CQWM 没有现成的管理端用户 CRUD，也没有用户管理页面。**

本课管理的是 S02B 已经注册的账号。表和登录方式继续用 S02B，层次和调用顺序对照下面的 CQWM 文件。下表右侧路径是本课把员工、分类的操作换到用户表后的教学接口。

## 1　五个接口的出处

| 功能 | 原项目实现 | 本课请求 | Controller → Service → Mapper |
| --- | --- | --- | --- |
| 新增 | [EmployeeController.java](../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/EmployeeController.java) 的 `POST /admin/employee` | `POST /admin/user` | save → register → insert |
| 分页 | 员工的 `GET /admin/employee/page` | `GET /admin/user/page` | page → pageQuery → pageQuery |
| 查详情 | 员工的 `GET /admin/employee/{id}` | `GET /admin/user/{id}` | getById → getById → getById |
| 修改 | 员工的 `PUT /admin/employee` | `PUT /admin/user` | update → update → update |
| 删除 | [CategoryController.java](../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/CategoryController.java) 的 `DELETE /admin/category?id=7` | `DELETE /admin/user?id=7` | deleteById → deleteById → deleteById |

原项目 [ShopController.java](../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/ShopController.java) 通过给控制器命名，避免不同包的 ShopController 重名。本课管理端用 `adminUserController`，用户端的 [UserController](../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java) 继续处理自己的登录会话。两个类都叫 UserController，要看清包名。

## 2　每一层具体借用了什么

| 原文件 | 跟着哪一段读 | 在本课哪里看 |
| --- | --- | --- |
| [pom.xml](../../../../../cwy_java_cqwm/pom.xml)、[pom.xml](../../../../../cwy_java_cqwm/sky-server/pom.xml)、[application.yml](../../../../../cwy_java_cqwm/sky-server/src/main/resources/application.yml) | PageHelper 1.3.0 版本管理、模块依赖、循环引用兼容项 | [第 01～04 课](从零开始/01_手写练习逐行精讲_pom.xml_单独记住分页插件的版本.md) |
| [PageResult.java](../../../../../cwy_java_cqwm/sky-common/src/main/java/com/sky/result/PageResult.java) | total 和 records 包进同一个对象 | [第 05 课](从零开始/05_手写练习逐行精讲_PageResult.java_把总条数和本页记录装在一起.md) |
| [EmployeePageQueryDTO.java](../../../../../cwy_java_cqwm/sky-pojo/src/main/java/com/sky/dto/EmployeePageQueryDTO.java)、[EmployeeDTO.java](../../../../../cwy_java_cqwm/sky-pojo/src/main/java/com/sky/dto/EmployeeDTO.java) | 分页参数与编辑参数分开 | [第 06～07 课](从零开始/06_手写练习逐行精讲_UserPageQueryDTO.java_用一个对象接收三个查询参数.md) |
| [EmployeeMapper.java](../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/mapper/EmployeeMapper.java)、[EmployeeMapper.xml](../../../../../cwy_java_cqwm/sky-server/src/main/resources/mapper/EmployeeMapper.xml) | 分页查询、按编号取详情和更新 | [第 08～11 课](从零开始/08_手写练习逐行精讲_UserMapper.java_给原 Mapper 引入分页类型.md) |
| [CategoryMapper.java](../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/mapper/CategoryMapper.java)、[CategoryMapper.xml](../../../../../cwy_java_cqwm/sky-server/src/main/resources/mapper/CategoryMapper.xml) | 按编号删除，Mapper 参数与 XML 占位符同名 | [第 12 课](从零开始/12_手写练习逐行精讲_UserMapper.xml_按主键删除一条记录.md) |
| [EmployeeService.java](../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/EmployeeService.java)、[EmployeeServiceImpl.java](../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/impl/EmployeeServiceImpl.java) | PageHelper.startPage、紧接 Mapper、封装 PageResult，编辑时复制同名属性 | [第 13～17 课](从零开始/13_手写练习逐行精讲_UserService.java_在业务接口中引入三个类型.md) |
| [CategoryService.java](../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/CategoryService.java)、[CategoryServiceImpl.java](../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/impl/CategoryServiceImpl.java) | 单条删除，先决定是否允许，再调用 Mapper | [第 18 课](从零开始/18_手写练习逐行精讲_UserServiceImpl.java_把删除行数翻译成成功或失败.md) |
| [JwtTokenAdminInterceptor.java](../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/interceptor/JwtTokenAdminInterceptor.java)、[WebMvcConfiguration.java](../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/config/WebMvcConfiguration.java) | 在进入管理接口前统一检查身份 | [第 19～22 课](从零开始/19_手写练习逐行精讲_AdminSessionInterceptor.java_区分登录人和管理员.md) |
| [EmployeeController.java](../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/EmployeeController.java)、[CategoryController.java](../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/CategoryController.java) | POST、GET、PUT、DELETE 分开接收不同的请求 | [第 23～29 课](从零开始/23_手写练习逐行精讲_UserController.java_在 admin 包另建 UserController.md) |

## 3　哪些地方跟原项目不同

- **字段**。员工有姓名、身份证等信息。`cwy_mysql.user` 只有 id、username、password_hash、create_time。因此筛选和编辑都用账号，按编号定位。沿用 [S02B 表定义](../../../../sky-server/src/main/resources/db/login.sql)，不用加列或迁移。
- **新增**。员工使用默认密码。用户练习沿用 [UserServiceImpl.register](../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java)，由管理员输入初始密码，业务层生成摘要，无需再写一套插入逻辑。查询只取三项公开资料。
- **编辑与删除**。员工有多列可选，本课只改 username。分类删除前要检查菜品和套餐关联，当前练习只有一张 user 表。我们增加了禁止删除当前管理员的判断，更新和删除取影响行数，避免用户已经不存在时仍提示成功。
- **身份**。原项目用员工 JWT。本课沿用上一课登录后的 Session，确认账号仍然存在。本机默认所有已登录用户均可操作。恢复 `CWY_REQUIRE_ADMIN_ID=true` 后才会核对管理员编号，网页提交的编号只决定操作对象。
- **网页**。本机 [CQWM 目录核对笔记](../../S02B_登录状态与数据库/md/04_CQWM原项目有没有前端代码.md) 记录了原项目包含的文件。已有后台管理系统直接对接下方接口。原网页讲义保留存档，手写课程在第 29 课结束。

## 4　参数从哪里传

| 页面动作 | 发送到后端的参数 | Java 怎么取 |
| --- | --- | --- |
| 账号搜索 | `?username=xiao&page=1&pageSize=10` | Spring 把查询参数写入 UserPageQueryDTO |
| 点编辑 | 路径最后的 `/7` | `@PathVariable("id")` |
| 新增后保存 | JSON 的 `username` 和 `password` | `@RequestBody UserLoginDTO` |
| 改名后保存 | `{"id":7,"username":"xiaoming2"}` | `@RequestBody UserDTO` |
| 确认删除 | `?id=7` | `@RequestParam("id")` |
| 管理员身份 | 登录时服务器记录的 userId | 拦截器从会话读，删除时用 `@SessionAttribute` 再取当前编号 |

## 5　读懂分页响应

假设只有一个账号匹配 xiao。下面是示例响应。

```json
{
  "code": 1,
  "msg": null,
  "data": {
    "total": 1,
    "records": [
      {"id": 7, "username": "xiaoming", "createTime": "2026-12-30T12:00:00"}
    ]
  }
}
```

[Result.java](../../../../sky-common/src/main/java/com/sky/result/Result.java) 决定最外面三项。[PageResult.java](../../../../sky-common/src/main/java/com/sky/result/PageResult.java) 决定 `data` 里有 `total` 和 `records`。每一行都对应 [UserLoginVO.java](../../../../sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java)。查详情则只返回一个对象，直接读 `data.username`。
