# S03 · 30　给登录页加一个入口

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/resources/static/index.html) · [完成版源码](../../../../../sky-server/src/main/resources/static/index.html) · [文件说明](../sky-server/src/main/resources/static/index.html.md)

**在网页上摆放按钮、表格和弹窗**　管理页单独写在 users.html。先从上一课页面放一个链接过去。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\index.html
```

1. 展开 `sky-server → src → main → resources → static`，双击 `index.html`。
2. 在旧 index.html 找到 `<footer>`，在它的上一行插入。已有的登录脚本和表单全部保留。

## 这次只写这一段

```html
  <!-- 进入同一台服务器的管理页，浏览器会带上登录时的 Cookie。 -->
  <nav><a href="/users.html">用户管理 →</a></nav>
```

## 逐行读懂

表中行号对照上方链接里的完成版 `index.html` 第 80～81 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 80 | 注释指出沿用已有会话。 |
| 81 | a 标签的 href 以 / 开头，因此沿用当前服务器的主机和端口，浏览器访问 /users.html。 |

**把它放进这次操作里看**　两页在同一个服务上，浏览器会自动带上登录 Cookie。要复刻完整的登录表单和 send 函数，可回看 S02B 第 25～30 课。

**对照出处**　[原项目与教学网页的分工](../01_CQWM对照与五个接口.md)

---

[上一课 · 把目标编号和当前管理员编号分开](29_手写练习逐行精讲_UserController.java_把目标编号和当前管理员编号分开.md) · **[下一课 · 新建用户管理页](31_手写练习逐行精讲_users.html_新建用户管理页.md)**
