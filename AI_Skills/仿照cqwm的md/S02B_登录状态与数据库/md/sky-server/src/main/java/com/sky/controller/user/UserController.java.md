# UserController 如何记住小明，又把资料返回给网页？

[回到小明登录案例](../../../../../../../../00_先跑通一次登录.md) · [查看完成版源码](../../../../../../../../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java)

对应项目中的 `sky-server/src/main/java/com/sky/controller/user/UserController.java`。[CQWM 同路径原文件](../../../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/user/UserController.java)

在 IDEA 打开 `controller/user` 下的这个类。Spring 启动时扫描到 `@RestController`，创建控制器并把 `UserService` 注入进来。类上的 `/user/user` 与每个方法的路径合起来，才是页面实际调用的地址。

| 网页做什么 | 方法 | 从哪里取值 | 返回什么 |
| --- | --- | --- | --- |
| 注册 | `POST /register` | 请求 JSON 里的账号、密码 | 成功时 data 为空 |
| 登录 | `POST /login` | 表单交给业务层，拿到匹配的 User | 三项资料 |
| 刷新 | `GET /me` | Session 中的 userId | 当前资料，未登录时提示“请先登录” |
| 退出 | `POST /logout` | 当前浏览器对应的会话 | 使会话失效，data 为空 |

## 只盯住登录成功后的四行

```java
// 找已有会话，没有就创建一个。
HttpSession session = request.getSession();
// 登录成功后更新会话编号，浏览器会收到新的会话 Cookie。
request.changeSessionId();
// 假设查到的小明 id 为 7，这里保存的是数字 7。
session.setAttribute("userId", user.getId());
// 把允许展示的资料放到这次响应的 data。
return Result.success(toVO(user));
```

`me()` 里的 `getSession(false)` 只找已有会话。用同一个键 `"userId"` 取得数字 7 后，才调用 `userService.getById(7)`。如果用户记录已经不存在，就让本次会话失效。

在原版 CQWM 中用户控制器签发 JWT。本案例用现有的 Session 继续讲，单独增加注册、查询自己、退出三个操作。

**顺着代码看**　[UserServiceImpl.java](../../../../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java.md) → [UserLoginVO.java](../../../../../../../../sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java.md) → [index.html](../../../../../../../../sky-server/src/main/resources/static/index.html.md)
