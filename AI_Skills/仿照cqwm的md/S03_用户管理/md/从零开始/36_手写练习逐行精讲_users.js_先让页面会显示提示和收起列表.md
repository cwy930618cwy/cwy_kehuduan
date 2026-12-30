# S03 · 36　先让页面会显示提示和收起列表

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/users.js) · [文件说明](../sky-server/src/main/resources/static/users.js.md)

**用 JavaScript 接口请求驱动表格**　浏览器打开一段时间后会话可能过期，下一次查询被拒绝时要把旧的用户表格收起来。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\users.js
```

1. 展开 `sky-server → src → main → resources → static`，双击 `users.js`。
2. 接着上一课，在同一个文件末尾继续写。上一段的最后一行是 `let version = 0;`。保留已有代码，按本课缩进接着写。

## 这次只写这一段

```javascript
// 显示成功提示或失败原因，不拼接用户提供的 HTML。
function notice(message, failed = false) {
    el('notice').textContent = message;
    el('notice').classList.toggle('failure', failed);
}

// 没有权限时清空表格和管理入口，避免继续显示旧资料。
function lockList() {
    version++;
    el('rows').replaceChildren();
    el('add').hidden = el('list').hidden = true;
    el('access').hidden = false;
    el('editor').close();
}
```

## 逐行读懂

表中行号对照上方链接里的完成版 `users.js` 第 14～27 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 14～18 | notice 用 textContent 放文字，toggle 根据 failed 决定是否显示失败样式。 |
| 20～23 | lockList 增加版本号使旧请求失效，并移除表格所有行。 |
| 24～27 | 收起新增和列表、展示权限说明、关闭编辑弹窗。 |

**把它放进这次操作里看**　登录信息来自后端。这里的隐藏只改变页面显示，权限边界仍在 AdminSessionInterceptor。

**对照出处**　[原项目与教学网页的分工](../01_CQWM对照与五个接口.md)

---

[上一课 · 先保存页面用到的几个值](35_手写练习逐行精讲_users.js_先保存页面用到的几个值.md) · **[下一课 · 把五个接口共用的 fetch 写一次](37_手写练习逐行精讲_users.js_把五个接口共用的 fetch 写一次.md)**
