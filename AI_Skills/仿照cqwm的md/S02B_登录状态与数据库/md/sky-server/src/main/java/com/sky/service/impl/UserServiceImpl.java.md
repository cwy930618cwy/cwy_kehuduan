# UserServiceImpl 在哪一步比对密码？

[回到小明登录案例](../../../../../../../../00_先跑通一次登录.md) · [查看完成版源码](../../../../../../../../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java)

对应项目中的 `sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java`。[CQWM 同路径原文件](../../../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java)

在 IDEA 里搜索 `passwordEncoder.matches`，这一行只会在登录时执行。Spring 根据 `@Service` 创建实现类，注入 MyBatis 生成的 `UserMapper`。

### 注册

表单中的账号去掉首尾空格。密码原样交给 `passwordEncoder.encode(...)`。新建 User，写入账号和编码结果，再调用 `userMapper.insert(user)`。同名账号触发数据库唯一键约束，捕获 `DuplicateKeyException` 后返回 false，控制器会提示“账号已存在”。

### 登录

```java
// 先按表单中的账号查询数据库。
User user = userMapper.getByUsername(userLoginDTO.getUsername().trim());
// 没有查到账号时直接失败。查到才比对本次输入和已保存的摘要。
if (user == null || !passwordEncoder.matches(userLoginDTO.getPassword(), user.getPasswordHash())) {
    return null;
}
```

假设小明的账号存在，密码也匹配，方法最后把 `user` 交还给控制器。输入错密码时不会进入控制器写会话的步骤。

### 刷新

`return userMapper.getById(id);` 只根据登录成功时记住的编号查资料。这个方法不接收密码。原版的微信登录逻辑没有带入本地练习。

**顺着代码看**　[UserService.java](../../../../../../../../sky-server/src/main/java/com/sky/service/UserService.java.md) → [UserMapper.java](../../../../../../../../sky-server/src/main/java/com/sky/mapper/UserMapper.java.md) → [UserController.java](../../../../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java.md)
