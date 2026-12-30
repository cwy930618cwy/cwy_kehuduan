# S03 · index.html 怎样参与用户管理？

[完成版入口](../../../../../00_用户管理.md) · [打开项目源码](../../../../../../../../../sky-server/src/main/resources/static/index.html) · [手写目录](../../../../../从零开始/00_手写练习目录.md)

`sky-server/src/main/resources/static/index.html`

上一课的注册登录首页，只新增一个进入管理页的链接。

## 对照 CQWM

[原项目与教学网页的分工](../../../../../01_CQWM对照与五个接口.md)

本地教学页。原 CQWM 仓库只有后端，登录方式也不同，本课保留原有账号密码和 Session。

## 从哪里进入

在 IDEA 中使用「导航 → 文件」，按上面的模块路径打开 `index.html`。用户在 / 登录后点击链接。浏览器访问同一个服务的 /users.html，自动保留当前会话 Cookie。

**关联文件**　[users.html](users.html.md) → [users.js](users.js.md) → [AdminSessionInterceptor.java](../../java/com/sky/interceptor/AdminSessionInterceptor.java.md)

## 按代码顺序读

### [30　给登录页加一个入口](../../../../../从零开始/30_手写练习逐行精讲_index.html_给登录页加一个入口.md)

管理页单独写在 users.html。先从上一课页面放一个链接过去。

- 第 80 行　注释指出沿用已有会话。
- 第 81 行　a 标签的 href 以 / 开头，因此沿用当前服务器的主机和端口，浏览器访问 /users.html。

两页在同一个服务上，浏览器会自动带上登录 Cookie。要复刻完整的登录表单和 send 函数，可回看 S02B 第 25～30 课。
