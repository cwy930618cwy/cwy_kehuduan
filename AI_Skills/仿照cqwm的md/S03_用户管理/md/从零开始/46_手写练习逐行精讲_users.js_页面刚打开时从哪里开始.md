# S03 · 46　页面刚打开时从哪里开始

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/users.js) · [文件说明](../sky-server/src/main/resources/static/users.js.md)

**用 JavaScript 接口请求驱动表格**　前面的函数只是定义。这一小段决定第一次访问时谁先执行。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\users.js
```

1. 展开 `sky-server → src → main → resources → static`，双击 `users.js`。
2. 接着上一课，在同一个文件末尾继续写。上一段的最后一行是 `el('editor').onclose = () => { el('password').value = ''; };`。保留已有代码，按本课缩进接着写。

## 这次只写这一段

```javascript
// 进入页面或从浏览器历史返回时先读会话，再请求第一页。
window.onpageshow = async () => {
    try {
        const me = await request('/user/user/me');
        currentId = me.id;
        el('identity').textContent = me.username + ' · ID ' + me.id;
        await loadPage();
    } catch (error) {
        lockList();
        el('identity').textContent = '未登录';
        notice(error.message, true);
    }
};
```

## 逐行读懂

表中行号对照上方链接里的完成版 `users.js` 第 180～192 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 180～183 | pageshow 在页面显示时触发。先复用上一课的 /user/user/me 取登录资料。 |
| 184～186 | 记住当前登录人的编号、显示账号，再请求管理列表。 |
| 187～192 | 没有有效登录时收起管理功能并显示提示。 |

**把它放进这次操作里看**　登录成功和具有管理权限分两步。先取个人资料，再由 /admin/user/page 判断是否允许查看所有人。

**对照出处**　[原项目与教学网页的分工](../01_CQWM对照与五个接口.md)

---

[上一课 · 把搜索翻页和取消按钮连起来](45_手写练习逐行精讲_users.js_把搜索翻页和取消按钮连起来.md) · **[下一课 · 排好标题导航和操作提示](47_手写练习逐行精讲_users.css_排好标题导航和操作提示.md)**
