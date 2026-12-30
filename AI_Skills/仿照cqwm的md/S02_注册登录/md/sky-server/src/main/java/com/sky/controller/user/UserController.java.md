# UserController.java · 两个 POST 请求是怎样走到业务层的？

[第 09 课 · 写法和逐行讲解](../../../../../../../../从零开始/09_手写练习逐行精讲_UserController.java.md) · [S02 操作首页](../../../../../../../../00_账号密码注册登录.md)

## 文件位置与原项目对照

[完成版](../../../../../../../../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java) 与 [CQWM 原文件](../../../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/user/UserController.java) 共用相对路径 `sky-server/src/main/java/com/sky/controller/user/UserController.java`。

沿用 CQWM 的 `/user/user` 公共路径与 `/login`。显式 `/register` 和本地 Session 是 S02 的教学改动，原用户端用微信登录和 JWT。

## 谁使用它

Spring MVC 按方法和路径将注册、登录请求分派给该类。控制器接收 DTO，调用业务接口，组装 `Result`，在登录成功时设置会话。

[UserLoginDTO.java](../../../../../../../../sky-pojo/src/main/java/com/sky/dto/UserLoginDTO.java.md) · [User.java](../../../../../../../../sky-pojo/src/main/java/com/sky/entity/User.java.md) · [UserLoginVO.java](../../../../../../../../sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java.md) · [Result.java](../../../../../../../../sky-common/src/main/java/com/sky/result/Result.java.md) · [UserService.java](../../../../../../../../sky-server/src/main/java/com/sky/service/UserService.java.md) · [UserServiceImpl.java](../../../../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java.md)

## 值从哪里来

账号密码来自 JSON，`HttpServletRequest` 来自当前请求。注册成功 `data` 为空，登录成功 `data.username` 来自用户记录，`JSESSIONID` 由 Tomcat 管理。

## 在 IDEA 里从哪里读

在完成版窗口按两次 Shift，搜索 `UserController.java`，选择 `sky-server` 下的文件。分别从 `register` 和 `login` 入口读到 `return`。遇到 `userService` 时，跳到接口实现类，完成业务后再回到控制器。

这个文件的完整代码见[第 09 课](../../../../../../../../从零开始/09_手写练习逐行精讲_UserController.java.md)。
