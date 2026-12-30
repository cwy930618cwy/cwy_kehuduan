# S03 · UserPageQueryDTO.java 怎样参与用户管理？

[完成版入口](../../../../../../../00_用户管理.md) · [打开项目源码](../../../../../../../../../../../sky-pojo/src/main/java/com/sky/dto/UserPageQueryDTO.java) · [手写目录](../../../../../../../从零开始/00_手写练习目录.md)

`sky-pojo/src/main/java/com/sky/dto/UserPageQueryDTO.java`

Spring MVC 根据 GET 查询串创建对象，Service 读取页码，XML 读取筛选词。

## 对照 CQWM

[EmployeePageQueryDTO.java](../../../../../../../../../../../../cwy_java_cqwm/sky-pojo/src/main/java/com/sky/dto/EmployeePageQueryDTO.java)

对应 EmployeePageQueryDTO。员工按 name 筛选，当前用户表只有 username。增加页码和条数的初始值，便于直接查询。

## 从哪里进入

在 IDEA 中使用「导航 → 文件」，按上面的模块路径打开 `UserPageQueryDTO.java`。GET /admin/user/page?username=xiao&page=1&pageSize=10 中三个名字逐个对应 Java 字段。

**关联文件**　[UserController.java](../../../../../../../sky-server/src/main/java/com/sky/controller/admin/UserController.java.md) → [UserServiceImpl.java](../../../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java.md) → [UserMapper.xml](../../../../../../../sky-server/src/main/resources/mapper/UserMapper.xml.md)

## 按代码顺序读

### [06　用一个对象接收三个查询参数](../../../../../../../从零开始/06_手写练习逐行精讲_UserPageQueryDTO.java_用一个对象接收三个查询参数.md)

搜索 xiao、看第 2 页、每页 10 条，前端会发出三个参数。把它们放进同一个查询对象，就能一路传到 Mapper。

- 第 1～7 行　放在 dto 包，@Data 需要的注解由已引入的 Lombok 提供。
- 第 9～11 行　Spring 按查询参数名称设置字段。类名沿用 EmployeePageQueryDTO 的命名结构。
- 第 13～14 行　username 是搜索框中的文字。员工示例用 name，本表只有 username。
- 第 16～17 行　page 表示第几页，默认从 1 开始。
- 第 19～21 行　pageSize 表示每页最多取多少条，默认 10。

GET /admin/user/page?username=xiao&page=2&pageSize=10 会把 xiao、2、10 分别装进这三个字段。
