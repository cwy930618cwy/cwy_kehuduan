# UserMapper.java · 账号保存在哪里，怎样按名字查找？

[第 06 课 · 写法和逐行讲解](../../../../../../../从零开始/06_手写练习逐行精讲_UserMapper.java.md) · [S02 操作首页](../../../../../../../00_账号密码注册登录.md)

## 文件位置与原项目对照

[完成版](../../../../../../../../../../../sky-server/src/main/java/com/sky/mapper/UserMapper.java) 与 [CQWM 原文件](../../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/mapper/UserMapper.java) 共用相对路径 `sky-server/src/main/java/com/sky/mapper/UserMapper.java`。

CQWM 的 UserMapper 是 MyBatis 接口，按 openid 查用户，SQL 见映射 XML。这里保留 Mapper 职责，改由一个 Spring 类读写本地文件，查询命名参考员工的 `getByUsername`。

可同时打开[UserMapper.xml](../../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/resources/mapper/UserMapper.xml)、[EmployeeMapper](../../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/mapper/EmployeeMapper.java)、[EmployeeMapper.xml](../../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/resources/mapper/EmployeeMapper.xml)。

## 谁使用它

Spring 启动时创建本地数据访问对象。注册调用 `insert`，登录和查重调用 `getByUsername`。这里没有数据库连接。

[User.java](../../../../../../../sky-pojo/src/main/java/com/sky/entity/User.java.md) · [UserServiceImpl.java](../../../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java.md)

## 值从哪里来

路径来自 `user.home`，文件是 `.cwy-kehuduan/s02-users.properties`。键是账号，值是密码摘要。查不到返回 `null`，重复插入返回 `false`，读写故障抛出 `IOException`。

## 在 IDEA 里从哪里读

在完成版窗口按两次 Shift，搜索 `UserMapper.java`，选择 `sky-server` 下的文件。先从 `getByUsername` 看文件怎样变成 `User`，再读 `insert` 中查重和追加的顺序。

这个文件的完整代码见[第 06 课](../../../../../../../从零开始/06_手写练习逐行精讲_UserMapper.java.md)。
