# UserService.java · 控制器怎么知道业务层提供哪些方法？

[第 07 课 · 写法和逐行讲解](../../../../../../../从零开始/07_手写练习逐行精讲_UserService.java.md) · [S02 操作首页](../../../../../../../00_账号密码注册登录.md)

## 文件位置与原项目对照

[完成版](../../../../../../../../../../../sky-server/src/main/java/com/sky/service/UserService.java) 与 [CQWM 原文件](../../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/UserService.java) 共用相对路径 `sky-server/src/main/java/com/sky/service/UserService.java`。

CQWM 用户服务使用 `wxLogin`。按本地账号的教学需求，这里分为显式 `register` 和 `login`。

## 谁使用它

`UserController` 依赖这个 Java 接口。Spring 注入 `UserServiceImpl` 实例，实际方法体在实现类中。

[UserLoginDTO.java](../../../../../../../sky-pojo/src/main/java/com/sky/dto/UserLoginDTO.java.md) · [User.java](../../../../../../../sky-pojo/src/main/java/com/sky/entity/User.java.md) · [UserServiceImpl.java](../../../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java.md) · [UserController.java](../../../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java.md)

## 值从哪里来

两个方法都接收 `UserLoginDTO`。注册返回 `boolean`，登录返回 `User` 或 `null`。文件异常沿方法声明上报。

## 在 IDEA 里从哪里读

在完成版窗口按两次 Shift，搜索 `UserService.java`，选择 `sky-server` 下的文件。对照两个方法的返回类型，接着在实现类里找到同名的 `@Override` 方法。

这个文件的完整代码见[第 07 课](../../../../../../../从零开始/07_手写练习逐行精讲_UserService.java.md)。
