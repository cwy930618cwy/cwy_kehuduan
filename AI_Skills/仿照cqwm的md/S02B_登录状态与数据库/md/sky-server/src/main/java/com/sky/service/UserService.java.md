# UserService 为什么要加 getById？

[回到小明登录案例](../../../../../../../00_先跑通一次登录.md) · [查看完成版源码](../../../../../../../../../../../sky-server/src/main/java/com/sky/service/UserService.java)

对应项目中的 `sky-server/src/main/java/com/sky/service/UserService.java`。[CQWM 同路径原文件](../../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/UserService.java)

先在 IDEA 打开这个接口，依次看三个方法。Spring 把实现类交给控制器使用，接口负责约定参数和返回值。

| 控制器调用 | 传进去 | 拿回来 |
| --- | --- | --- |
| `register(dto)` | 注册表单 | 保存成功为 true，重名为 false |
| `login(dto)` | 登录表单 | 账号密码匹配得到 User，否则为 null |
| `getById(userId)` | 后端会话里的编号 | 这条用户资料，查不到为 null |

小明第一次登录时带了账号密码。刷新时只有会话，重新调用 `login(dto)` 就缺少密码。因此给本地案例增加第三个方法，查资料时只传用户编号。

按住 Ctrl 点击方法名，或在 IDEA 用 `Ctrl + Alt + B` 跳到实现，观察同名方法怎样调用 Mapper。

**顺着代码看**　[UserController.java](../../../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java.md) → [UserServiceImpl.java](../../../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java.md) → [UserMapper.java](../../../../../../../sky-server/src/main/java/com/sky/mapper/UserMapper.java.md)
