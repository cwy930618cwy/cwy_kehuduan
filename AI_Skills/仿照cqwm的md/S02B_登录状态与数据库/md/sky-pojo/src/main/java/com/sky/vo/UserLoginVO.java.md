# UserLoginVO 如何决定网页能看到哪些资料？

[回到小明登录案例](../../../../../../../00_先跑通一次登录.md) · [查看完成版源码](../../../../../../../../../../../sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java)

对应项目中的 `sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java`。[CQWM 同路径原文件](../../../../../../../../../../../../cwy_java_cqwm/sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java)

在 IDEA 先打开控制器的 `toVO`，再回到这个类看字段顺序。控制器把 User 中的三个值按顺序传给构造方法。

```java
// 只把可以显示的值传给返回对象。
return new UserLoginVO(user.getId(), user.getUsername(), user.getCreateTime());
```

`@AllArgsConstructor` 按字段声明顺序生成构造方法。`@Getter` 生成三个读取方法。Spring MVC 写 JSON 时会读到下面的值。

| User 的值 | 网页读取的位置 |
| --- | --- |
| `getId()` | `result.data.id` |
| `getUsername()` | `result.data.username` |
| `getCreateTime()` | `result.data.createTime` |

`User` 在登录时含有 `passwordHash`。这个 VO 没有该字段。登录和查询当前用户都复用这个 VO，所以按 F5 前后的资料格式一致。

**顺着代码看**　[User.java](../../../../../../../sky-pojo/src/main/java/com/sky/entity/User.java.md) → [UserController.java](../../../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java.md) → [index.html](../../../../../../../sky-server/src/main/resources/static/index.html.md)
