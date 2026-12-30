# 页面怎么把 data.username 显示给小明？

[回到小明登录案例](../../../../../00_先跑通一次登录.md) · [查看完成版源码](../../../../../../../../../sky-server/src/main/resources/static/index.html)

对应项目中的 `sky-server/src/main/resources/static/index.html`。这份文件是为本机登录练习补充的，CQWM 没有对应的同名文件。

先按 [IDEA 小皮运行配置](../../../../../数据库/小皮从零开始/09_用新配置启动网页.md) 启动完成版，再用浏览器打开 [本机首页](http://127.0.0.1:8081/)。Spring Boot 会提供这个静态页面。不要在资源管理器中直接打开 HTML，页面要通过同一个后端地址发请求。

在 IDEA 中从文件末尾往上读。

1. 页面加载就会调用 `send('me')`。它发 GET 请求，浏览器自动带上本次会话的 Cookie。
2. 点“登录”时，`form.onsubmit` 根据按钮值调用 `send('login')`。只有注册和登录才把输入框内容组装为 JSON。
3. `await response.json()` 把响应读成 `result`。右边显示完整返回值，左边调用 `showUser(result.data)`。
4. `showUser(user)` 中的 `el('account').textContent = user?.username ?? ''` 把账号填到页面里。资料为空时回到登录框。
5. 点“退出登录”后，后端使会话失效。再刷新会得到空的 data。

页面只用后端返回的数据决定显示什么，刷新时不会从本地存储找用户编号。

**顺着代码看**　[UserController.java](../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java.md) → [UserLoginVO.java](../../../../../sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java.md)
