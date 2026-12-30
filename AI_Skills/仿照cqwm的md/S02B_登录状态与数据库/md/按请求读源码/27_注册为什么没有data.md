# 27　注册成功，右边为什么只有 code 等于 1？

小明注册　/　[上一课 · 26](26_成功和重名怎么返回.md) · [分步目录](00_分步学习目录.md) · [手写顺序](../从零开始/00_手写练习目录.md)

从 [UserController.java](../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java) 的 `Result<Void>` 和 `Result.success()` 回到 sky-common。

[UserController.java](../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java) · 第 43–44 行

```java
@PostMapping("/register")
public Result<Void> register(@RequestBody UserLoginDTO userLoginDTO) {
```

`Void` 表示这次没有具体业务资料要放到 data。控制器完成注册时调用无参数的 `Result.success()`。

[Result.java](../../../../../sky-common/src/main/java/com/sky/result/Result.java) · 第 22–28 行

```java
// 注册成功时控制器无参调用，返回不带数据的成功结果。
public static <T> Result<T> success() {
    // 每次调用都创建新的结果，避免不同请求共用一个对象。
    Result<T> result = new Result<>();
    result.code = 1;
    return result;
}
```

1. `new Result<>()` 为这一次返回创建新对象。
2. `result.code = 1` 写入成功标记。
3. 没有给 `msg` 和 `data` 赋值，它们都留在 null。
4. Java 把对象返回给 Spring MVC，页面获得下面的内容。

```json
{"code":1,"msg":null,"data":null}
```

[index.html](../../../../../sky-server/src/main/resources/static/index.html) · 第 120–122 行

```javascript
} else if (action === 'register') {
    el('hint').textContent = '注册成功，直接点“登录”即可。';
    el('explain').textContent = 'MySQL 已新增一行用户记录。注册这一步没有创建登录会话。';
```

网页只是把提示换成“注册成功，直接点登录即可”。此时还没有执行登录方法，页面也不会创建自己的登录标记。表单原本的输入仍在，所以接着可以点登录。

如果想对照数据库的同一行，已有[查表说明](../01_Java是怎么连上MySQL的.md)。只读这份课件时，看上面三段就够了。

---

注册这条请求在这里完整结束。接下来点击登录会再发一个新的 HTTP 请求。

[下一课 · 28　点击登录时，哪些内容和注册相同，哪些变了？](28_登录发起第二次请求.md)
