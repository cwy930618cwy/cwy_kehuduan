# S03 · UserDTO.java 怎样参与用户管理？

[完成版入口](../../../../../../../00_用户管理.md) · [打开项目源码](../../../../../../../../../../../sky-pojo/src/main/java/com/sky/dto/UserDTO.java) · [手写目录](../../../../../../../从零开始/00_手写练习目录.md)

`sky-pojo/src/main/java/com/sky/dto/UserDTO.java`

点保存时由 Spring 从 JSON 创建。只允许提交目标 id 和新的 username。

## 对照 CQWM

[EmployeeDTO.java](../../../../../../../../../../../../cwy_java_cqwm/sky-pojo/src/main/java/com/sky/dto/EmployeeDTO.java)

取 EmployeeDTO 中两份表都有的 id 和 username。员工手机号、性别、身份证号没有对应列，不在本课增加。

## 从哪里进入

在 IDEA 中使用「导航 → 文件」，按上面的模块路径打开 `UserDTO.java`。PUT /admin/user 的请求体包含 id 和 username。两项先复制到 User，SQL 按 id 定位，SET 中只写 username。

**关联文件**　[UserController.java](../../../../../../../sky-server/src/main/java/com/sky/controller/admin/UserController.java.md) → [UserServiceImpl.java](../../../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java.md) → [UserMapper.xml](../../../../../../../sky-server/src/main/resources/mapper/UserMapper.xml.md)

## 按代码顺序读

### [07　编辑为什么还要传编号](../../../../../../../从零开始/07_手写练习逐行精讲_UserDTO.java_编辑为什么还要传编号.md)

小明把账号从 xiaoming 改成 xiaoming2。只知道新账号，数据库怎么知道原先要改谁？

- 第 1～7 行　这是 dto 包中另一个文件，保留已有的 UserLoginDTO。
- 第 9～11 行　@Data 提供 getId、getUsername 等方法。
- 第 13～14 行　id 是旧记录的固定编号。用 Long 允许控制器区分缺少编号和传了一个数字。
- 第 16～18 行　username 是输入的新值。对象中没有 passwordHash 和 createTime。

编辑提交 {"id":7,"username":"xiaoming2"}。第 7 行的编号和身份不变，只有账号改变。
