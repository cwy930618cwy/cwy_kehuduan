# UserServiceImpl.java · 注册怎么保存密码，登录又怎么比对？

[第 08 课 · 写法和逐行讲解](../../../../../../../../从零开始/08_手写练习逐行精讲_UserServiceImpl.java.md) · [S02 操作首页](../../../../../../../../00_账号密码注册登录.md)

## 文件位置与原项目对照

[完成版](../../../../../../../../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) 与 [CQWM 原文件](../../../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) 共用相对路径 `sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java`。

原用户服务按微信身份查询、首次登录时创建用户。本课参考员工登录的先查询再比对顺序，改用密码编码器处理本地密码。

可同时打开[EmployeeServiceImpl](../../../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/impl/EmployeeServiceImpl.java)。

## 谁使用它

Spring 创建并注入这个业务实现。注册负责处理密码后交给 Mapper，登录负责查询账号并核对密码。

[UserLoginDTO.java](../../../../../../../../sky-pojo/src/main/java/com/sky/dto/UserLoginDTO.java.md) · [User.java](../../../../../../../../sky-pojo/src/main/java/com/sky/entity/User.java.md) · [pom.xml](../../../../../../../../sky-server/pom.xml.md) · [UserMapper.java](../../../../../../../../sky-server/src/main/java/com/sky/mapper/UserMapper.java.md) · [UserService.java](../../../../../../../../sky-server/src/main/java/com/sky/service/UserService.java.md) · [UserController.java](../../../../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java.md)

## 值从哪里来

请求提供账号和密码。`username` 去掉首尾空格，密码保持原样。`encode` 生成带盐摘要，`matches` 返回匹配结果。账号不存在和密码不匹配走同一个 `null` 分支。

## 在 IDEA 里从哪里读

在完成版窗口按两次 Shift，搜索 `UserServiceImpl.java`，选择 `sky-server` 下的文件。从 `register` 的 `encode` 看到 `insert`，再转到 `login` 的 `getByUsername` 和 `matches`。

这个文件的完整代码见[第 08 课](../../../../../../../../从零开始/08_手写练习逐行精讲_UserServiceImpl.java.md)。
