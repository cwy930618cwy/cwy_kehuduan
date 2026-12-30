# UserLoginDTO.java · JSON 里的账号和密码，Java 用什么接收？

[第 01 课 · 写法和逐行讲解](../../../../../../../从零开始/01_手写练习逐行精讲_UserLoginDTO.java.md) · [S02 操作首页](../../../../../../../00_账号密码注册登录.md)

## 文件位置与原项目对照

[完成版](../../../../../../../../../../../sky-pojo/src/main/java/com/sky/dto/UserLoginDTO.java) 与 [CQWM 原文件](../../../../../../../../../../../../cwy_java_cqwm/sky-pojo/src/main/java/com/sky/dto/UserLoginDTO.java) 共用相对路径 `sky-pojo/src/main/java/com/sky/dto/UserLoginDTO.java`。

CQWM 用户端的 `code` 是微信临时凭证。本课使用本地账号，字段参考员工登录的 `username` 和 `password`。

可同时打开[EmployeeLoginDTO](../../../../../../../../../../../../cwy_java_cqwm/sky-pojo/src/main/java/com/sky/dto/EmployeeLoginDTO.java)。

## 谁使用它

`UserController` 用 `@RequestBody` 接收注册或登录的 JSON。Spring MVC 在读取请求时创建并填充这个对象，业务层再从中取值。

[UserController.java](../../../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java.md) · [UserService.java](../../../../../../../sky-server/src/main/java/com/sky/service/UserService.java.md) · [UserServiceImpl.java](../../../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java.md)

## 值从哪里来

`username` 和 `password` 分别来自 JSON 的同名键。未提供的字符串字段默认为 `null`。密码只用于这次处理，不放进返回对象。

## 在 IDEA 里从哪里读

在完成版窗口按两次 Shift，搜索 `UserLoginDTO.java`，选择 `sky-pojo` 下的文件。先找控制器方法中的 `@RequestBody UserLoginDTO userLoginDTO`，再看实现类中 `getUsername()` 和 `getPassword()` 分别在哪用。

这个文件的完整代码见[第 01 课](../../../../../../../从零开始/01_手写练习逐行精讲_UserLoginDTO.java.md)。
