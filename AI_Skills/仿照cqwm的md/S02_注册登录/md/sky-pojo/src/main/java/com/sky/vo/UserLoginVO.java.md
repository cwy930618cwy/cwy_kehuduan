# UserLoginVO.java · 登录成功为什么只返回账号？

[第 03 课 · 写法和逐行讲解](../../../../../../../从零开始/03_手写练习逐行精讲_UserLoginVO.java.md) · [S02 操作首页](../../../../../../../00_账号密码注册登录.md)

## 文件位置与原项目对照

[完成版](../../../../../../../../../../../sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java) 与 [CQWM 原文件](../../../../../../../../../../../../cwy_java_cqwm/sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java) 共用相对路径 `sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java`。

CQWM 用户端返回 id、openid 和 token。本课使用本机会话，响应只展示账号。

## 谁使用它

控制器只在登录成功的分支创建这个对象，交给 `Result.success`，Spring MVC 将它转换为响应中的 `data`。

[User.java](../../../../../../../sky-pojo/src/main/java/com/sky/entity/User.java.md) · [UserController.java](../../../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java.md) · [Result.java](../../../../../../../sky-common/src/main/java/com/sky/result/Result.java.md)

## 值从哪里来

唯一字段 `username` 来自登录成功后 `User.getUsername()` 的返回值。VO 没有密码和摘要字段。

## 在 IDEA 里从哪里读

在完成版窗口按两次 Shift，搜索 `UserLoginVO.java`，选择 `sky-pojo` 下的文件。从控制器的 `new UserLoginVO(...)` 开始，顺着 `Result.success(userLoginVO)` 找到 `data` 的赋值。

这个文件的完整代码见[第 03 课](../../../../../../../从零开始/03_手写练习逐行精讲_UserLoginVO.java.md)。
