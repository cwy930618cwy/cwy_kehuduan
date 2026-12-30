# S03 · 43　把三个提交动作分给不同接口

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/users.js) · [文件说明](../sky-server/src/main/resources/static/users.js.md)

**用 JavaScript 接口请求驱动表格**　同一个保存按钮根据 mode 选择请求方式。删与改最容易混淆的是编号放在什么位置。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\users.js
```

1. 展开 `sky-server → src → main → resources → static`，双击 `users.js`。
2. 接着上一课，在同一个文件末尾继续写。上一段的最后一行是 `}`。保留已有代码，按本课缩进接着写。

## 这次只写这一段

```javascript
// 用户明确提交表单后，再选择新增、修改或删除。失败保留提示。
el('editForm').onsubmit = async event => {
    event.preventDefault();
    if (el('save').disabled) return;
    el('save').disabled = el('cancel').disabled = true;
    try {
        // 用户名去掉首尾空格，密码保留原值。
        const username = el('username').value.trim();
        if (mode === 'add') {
            await request(api, 'POST', {username, password: el('password').value});
        } else if (mode === 'edit') {
            await request(api, 'PUT', {id: selectedId, username});
        } else if (mode === 'delete') {
            await request(api + '?id=' + selectedId, 'DELETE');
        }
```

## 逐行读懂

表中行号对照上方链接里的完成版 `users.js` 第 129～143 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 129～134 | 接管提交并阻止浏览器跳页。请求没结束时禁用按钮。 |
| 135～138 | 新增发 POST，传 username 和 password。密码保持用户原样。 |
| 139～140 | 编辑发 PUT，把 selectedId 写成 JSON 里的 id。 |
| 141～143 | 删除发 DELETE，把编号放进地址的 ?id=，不发密码或 JSON。 |

**把它放进这次操作里看**　这里只写到 if 的结束处，try 仍然打开。下一课接着完成成功和失败两个分支。

**对照出处**　[原项目与教学网页的分工](../01_CQWM对照与五个接口.md)

---

[上一课 · 先查详情再打开编辑框](42_手写练习逐行精讲_users.js_先查详情再打开编辑框.md) · **[下一课 · 保存成功后重新读取数据库列表](44_手写练习逐行精讲_users.js_保存成功后重新读取数据库列表.md)**
