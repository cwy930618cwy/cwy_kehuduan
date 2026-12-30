# sky-common 是干嘛的？登录时在哪一步用到？

[同一个案例 · 继续读 sky-pojo 和 sky-server 的 8 个文件](小明登录案例/00_从一次登录看懂8个文件.md)

**当后端准备告诉客户端“登录成功”或“账号或密码错误”时，就会用到 `sky-common` 里的 `Result.java`。**

`sky-common` 是放公共代码的模块。你现在只需要看里面的 [Result.java](../../../../学习仿照cqwm项目/sky-common/src/main/java/com/sky/result/Result.java)。它负责把后端的回答整理成三个字段，方便客户端每次都用同一种方式读取。

## 假设小明输错了密码

```text
小明点击登录
      ↓
业务层发现密码不匹配，返回 null
      ↓
UserController 决定回复“账号或密码错误”
      ↓ 调用 Result.error("账号或密码错误")
sky-common 里的 Result.java
      ├── code = 0               这次失败了
      ├── msg  = 账号或密码错误    失败原因
      └── data = null            没有用户资料
      ↓ 把结果交回 UserController
Spring MVC 和 Jackson 把结果写成 JSON
      ↓
客户端收到回复，可以显示错误提示
```

**密码对不对，业务层已经判断完了。** 到 `Result.java` 这一步，只剩下把回答整理好。

## 只跟着两个文件读

### 第一个文件　谁调用了 Result？

打开手写的 [sky-server 里的 UserController.java](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/controller/user/UserController.java)，找到 `login` 方法里的这几行。

```java
// 让业务层处理登录。小明输错密码，所以 user 得到 null。
User user = userService.login(userLoginDTO);

// 没有拿到用户，控制器就把这条提示交给 Result.error。
if (user == null) {
    return Result.error("账号或密码错误");
}
```

读到 `Result.error(...)` 时，顺着 `error` 去看第二个文件。括号里的那句话会传给下面的参数 `msg`。

### 第二个文件　Result 收到这句话后做了什么？

打开手写的 [sky-common 里的 Result.java](../../../../学习仿照cqwm项目/sky-common/src/main/java/com/sky/result/Result.java)，找到最下面的 `error` 方法。先只读大括号里面的四行。

```java
// 接收控制器传来的失败原因，返回整理好的结果。
public static <T> Result<T> error(String msg) {
    // ① 创建一个空的结果对象。
    Result<T> result = new Result<>();
    // ② 填入 0，表示业务失败。
    result.code = 0;
    // ③ 把传进来的“账号或密码错误”放进结果对象。
    result.msg = msg;
    // ④ 把结果交回刚才调用它的控制器。
    return result;
}
```

这里没给 `data` 赋值，所以它保留默认值 `null`。控制器返回这个对象，客户端最终收到下面的 JSON。

```json
{
  "code": 0,
  "msg": "账号或密码错误",
  "data": null
}
```

## 如果密码输对了呢？

这次业务层返回了用户。控制器取出账号，放进 `userLoginVO`，然后调用 `Result.success(userLoginVO)`。同一个 `Result.java` 也能整理成功的回答。

| 发生了什么 | 控制器调用哪一句 | code | msg | data |
| --- | --- | --- | --- | --- |
| 登录失败 | `Result.error("账号或密码错误")` | 0 | 账号或密码错误 | `null` |
| 登录成功 | `Result.success(userLoginVO)` | 1 | `null` | `{"username":"xiaoming"}` |
| 注册成功 | `Result.success()` | 1 | `null` | `null` |

注册和登录都可以用这三个字段回答客户端，所以把 `Result.java` 放在公共模块里。即使用户一开始就没填账号，控制器也能直接调用 `Result.error(...)` 提前回复。

**以后看到 `return Result...`，就知道这条分支已经准备把结果交回去了。**

[回到第 04 课 · Result.java 完整写法](../从零开始/04_手写练习逐行精讲_Result.java.md) · [回到注册登录数据流总图](../10_注册登录数据流_14个文件的关联和引用代码.md)
