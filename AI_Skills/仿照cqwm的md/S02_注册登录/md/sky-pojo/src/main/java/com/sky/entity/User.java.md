# User.java · 保存一条账号记录需要什么？

[第 02 课 · 写法和逐行讲解](../../../../../../../从零开始/02_手写练习逐行精讲_User.java.md) · [S02 操作首页](../../../../../../../00_账号密码注册登录.md)

## 文件位置与原项目对照

[完成版](../../../../../../../../../../../sky-pojo/src/main/java/com/sky/entity/User.java) 与 [CQWM 原文件](../../../../../../../../../../../../cwy_java_cqwm/sky-pojo/src/main/java/com/sky/entity/User.java) 共用相对路径 `sky-pojo/src/main/java/com/sky/entity/User.java`。

CQWM 的 User 保存微信用户资料。本课只保留本地账号所需的数据，用账号作唯一键，省去 openid、头像和用户编号。

## 谁使用它

业务层注册时创建一条记录，Mapper 查询成功时也会创建一条记录。控制器登录成功后只取其中的账号。

[UserLoginDTO.java](../../../../../../../sky-pojo/src/main/java/com/sky/dto/UserLoginDTO.java.md) · [UserMapper.java](../../../../../../../sky-server/src/main/java/com/sky/mapper/UserMapper.java.md) · [UserServiceImpl.java](../../../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java.md) · [UserLoginVO.java](../../../../../../../sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java.md)

## 值从哪里来

`username` 来自去掉首尾空格的账号。`passwordHash` 来自编码器或本地文件。两个字段都通过构造方法赋值。

## 在 IDEA 里从哪里读

在完成版窗口按两次 Shift，搜索 `User.java`，选择 `sky-pojo` 下的文件。先看 `UserServiceImpl.register` 如何调用构造方法，再看 `UserMapper.getByUsername` 如何从文件还原对象。

这个文件的完整代码见[第 02 课](../../../../../../../从零开始/02_手写练习逐行精讲_User.java.md)。
