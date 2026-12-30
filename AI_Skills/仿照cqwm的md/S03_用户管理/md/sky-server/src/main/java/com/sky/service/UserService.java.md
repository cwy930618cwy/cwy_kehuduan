# S03 · UserService.java 怎样参与用户管理？

[完成版入口](../../../../../../../00_用户管理.md) · [打开项目源码](../../../../../../../../../../../sky-server/src/main/java/com/sky/service/UserService.java) · [手写目录](../../../../../../../从零开始/00_手写练习目录.md)

`sky-server/src/main/java/com/sky/service/UserService.java`

约定 Controller 能使用哪些方法。分页返回 PageResult，编辑和删除返回是否成功。

## 对照 CQWM

[EmployeeService.java](../../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/EmployeeService.java) · [CategoryService.java](../../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/CategoryService.java)

对照 EmployeeService 的 pageQuery、update、getById，以及 CategoryService 的 deleteById。新增继续使用已有 register。

## 从哪里进入

在 IDEA 中使用「导航 → 文件」，按上面的模块路径打开 `UserService.java`。从控制器的 userService 进入这个接口，再看实现类里对应的 @Override，接口本身不执行 SQL。

**关联文件**　[UserServiceImpl.java](impl/UserServiceImpl.java.md) → [UserController.java](../controller/admin/UserController.java.md) → [PageResult.java](../../../../../../../sky-common/src/main/java/com/sky/result/PageResult.java.md)

## 按代码顺序读

### [13　在业务接口中引入三个类型](../../../../../../../从零开始/13_手写练习逐行精讲_UserService.java_在业务接口中引入三个类型.md)

Controller 将通过 UserService 调用管理功能。接口要先认识编辑参数、查询参数和分页结果。

- 第 3～4 行　UserDTO 携带编号和新账号。
- 第 5～6 行　UserPageQueryDTO 携带用户名片段、页码和条数。
- 第 7～8 行　PageResult 统一返回总数和本页多条资料。

保留 UserLoginDTO 和 User 原来的 import。两个类型仍由注册、登录、详情查询使用。 如果原来的类注释还写着“这三个方法”，也把它改成“这些方法”，因为下一步会多出三个。

### [14　让业务接口说明能做哪些事](../../../../../../../从零开始/14_手写练习逐行精讲_UserService.java_让业务接口说明能做哪些事.md)

Mapper 关注数据库返回的行数。Service 对调用者说的是这次操作是否成功。

- 第 27～28 行　pageQuery 输入查询对象，返回 PageResult。
- 第 30～31 行　update 接收 UserDTO，把更新一行解释成 true。
- 第 33～34 行　deleteById 接收用户编号，用布尔值告诉控制器是否删到了记录。

方法声明到分号为止。真正的执行顺序接下来写进 impl 文件。
