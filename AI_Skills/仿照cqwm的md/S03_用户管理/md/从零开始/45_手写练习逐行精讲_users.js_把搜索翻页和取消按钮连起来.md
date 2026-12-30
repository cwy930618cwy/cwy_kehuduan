# S03 · 45　把搜索翻页和取消按钮连起来

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/users.js) · [文件说明](../sky-server/src/main/resources/static/users.js.md)

**用 JavaScript 接口请求驱动表格**　函数写好了，接下来要告诉浏览器用户做哪件事时调用它。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\users.js
```

1. 展开 `sky-server → src → main → resources → static`，双击 `users.js`。
2. 接着上一课，在同一个文件末尾继续写。上一段的最后一行是 `};`。保留已有代码，按本课缩进接着写。

## 这次只写这一段

```javascript
// 搜索和重置都从第一页开始。
el('search').onsubmit = event => {
    event.preventDefault();
    query.username = el('keyword').value.trim();
    query.page = 1;
    loadPage();
};
el('search').onreset = () => {
    query.username = '';
    query.page = 1;
    loadPage();
};
// 翻页只改变页码，保留搜索词。
el('prev').onclick = () => { query.page--; loadPage(); };
el('next').onclick = () => { query.page++; loadPage(); };
// 打开、取消和关闭弹窗，关闭后清除输入的密码。
el('add').onclick = () => openEditor('add');
el('cancel').onclick = () => el('editor').close();
el('editor').oncancel = event => { if (el('save').disabled) event.preventDefault(); };
el('editor').onclose = () => { el('password').value = ''; };
```

## 逐行读懂

表中行号对照上方链接里的完成版 `users.js` 第 159～178 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 159～165 | 查询时读取输入框，记录这次提交的搜索词，并回到第 1 页。 |
| 166～170 | 重置时清空关键词，重新加载第 1 页。 |
| 171～173 | 上一页和下一页只改变页码，保留关键词。 |
| 174～178 | 点新增打开空表单，取消只关窗口，提交期间防止 Escape 取消，关闭时清掉初始密码。 |

**把它放进这次操作里看**　用户输入新词但尚未点击查询时，翻页仍沿用上一次提交的条件。

**对照出处**　[原项目与教学网页的分工](../01_CQWM对照与五个接口.md)

---

[上一课 · 保存成功后重新读取数据库列表](44_手写练习逐行精讲_users.js_保存成功后重新读取数据库列表.md) · **[下一课 · 页面刚打开时从哪里开始](46_手写练习逐行精讲_users.js_页面刚打开时从哪里开始.md)**
