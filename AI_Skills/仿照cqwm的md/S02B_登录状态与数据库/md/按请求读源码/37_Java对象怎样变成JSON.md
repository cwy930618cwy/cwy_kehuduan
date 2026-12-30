# 37　控制器没写字符串拼接，网页为什么能收到 JSON？

小明登录　/　[上一课 · 36](36_Result怎样把VO放进data.md) · [分步目录](00_分步学习目录.md) · [手写顺序](../从零开始/00_手写练习目录.md)

看一遍从 Java 的 return 到网页右侧 JSON 的过程。这里有两个方向相反的转换。

[UserController.java](../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java) · 第 33–35 行

```java
// 完整地址由类路径和方法路径拼成。
@RestController
@RequestMapping("/user/user")
```

控制器的 `@RestController` 让 Spring MVC 把方法返回值写进响应体。本工程使用 Web starter 带来的 JSON 转换能力，Jackson 从 Result 和里面的 UserLoginVO 读取属性并写成 JSON 文本。

```json
{
  "code": 1,
  "msg": null,
  "data": {
    "id": 7,
    "username": "xiaoming",
    "createTime": "2026-12-29T20:19:04"
  }
}
```

[index.html](../../../../../sky-server/src/main/resources/static/index.html) · 第 112–116 行

```javascript
const response = await fetch(path, options);
const result = await response.json();
if (!response.ok || result.code === undefined) throw Error();
el('json').textContent = JSON.stringify(result, null, 2);
if (action === 'me' || action === 'login') showUser(result.data);
```

- `response` 表示收到的 HTTP 响应。`await response.json()` 把响应体解析成 JavaScript 能读取的对象 result。
- `response.ok` 关心 HTTP 状态，`result.code` 关心本系统的业务结果。密码错误也可能通过正常的 HTTP 响应传回来。
- `JSON.stringify(result, null, 2)` 再把对象排成缩进两格的文字，填到右边的区域。这里用它方便人看。
- `showUser(result.data)` 把中间的用户资料交给左边的显示函数。

### 为什么不能写 result.username

从最外面先找到 data，才能再找到 username。因此要读 `result.data.username`。成功这次是 xiaoming，失败时应先处理 data 为空的情况。

---

同一份响应，右边展示整个 result，左边只取其中的 data。

[下一课 · 38　页面左边从哪一行开始显示 xiaoming？](38_用户名怎样出现在网页.md)
