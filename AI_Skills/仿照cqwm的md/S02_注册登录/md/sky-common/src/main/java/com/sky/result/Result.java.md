# Result.java · 注册和登录怎样共用一份返回格式？

[第 04 课 · 写法和逐行讲解](../../../../../../../从零开始/04_手写练习逐行精讲_Result.java.md) · [S02 操作首页](../../../../../../../00_账号密码注册登录.md)

## 文件位置与原项目对照

[完成版](../../../../../../../../../../../sky-common/src/main/java/com/sky/result/Result.java) 与 [CQWM 原文件](../../../../../../../../../../../../cwy_java_cqwm/sky-common/src/main/java/com/sky/result/Result.java) 共用相对路径 `sky-common/src/main/java/com/sky/result/Result.java`。

沿用 CQWM 的三个字段和 `success()`、`success(T)`、`error(String)`。有参成功方法复用无参成功方法。

## 谁使用它

控制器通过静态方法为每次正常处理的请求创建一个结果对象。两个接口共用同一份格式。

[UserLoginVO.java](../../../../../../../sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java.md) · [UserController.java](../../../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java.md)

## 值从哪里来

`code` 来自成功或失败方法。`msg` 由控制器在失败时传入。`data` 由 `success(T object)` 填入，注册成功和业务失败都留空。

## 在 IDEA 里从哪里读

在完成版窗口按两次 Shift，搜索 `Result.java`，选择 `sky-common` 下的文件。从控制器返回语句判断调用的是哪一个重载，然后找到那次调用写入的字段。

这个文件的完整代码见[第 04 课](../../../../../../../从零开始/04_手写练习逐行精讲_Result.java.md)。
