# S03 · 38　把一条资料画成一行

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/users.js) · [文件说明](../sky-server/src/main/resources/static/users.js.md)

**用 JavaScript 接口请求驱动表格**　records 里的每个元素对应一条用户记录。怎样让这一行的编辑按钮知道自己应该修改哪一个人？

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\users.js
```

1. 展开 `sky-server → src → main → resources → static`，双击 `users.js`。
2. 接着上一课，在同一个文件末尾继续写。上一段的最后一行是 `}`。保留已有代码，按本课缩进接着写。

## 这次只写这一段

```javascript
// 把一条公开资料放进表格，两个按钮都绑定这一行的编号。
function renderRow(user) {
    // 创建新行，账号即使包含特殊符号也只按文字显示。
    const row = el('rows').insertRow();
    row.insertCell().textContent = user.id;
    row.insertCell().textContent = user.username;
    row.insertCell().textContent = user.createTime.replace('T', ' ');
    // 操作列包含修改入口和删除确认入口。
    const actions = row.insertCell();
    const edit = document.createElement('button');
    edit.textContent = '编辑';
    edit.onclick = () => editUser(user.id);
    const remove = document.createElement('button');
    remove.className = 'remove';
    remove.textContent = user.id === currentId ? '当前账号' : '删除';
    remove.disabled = user.id === currentId;
    remove.onclick = () => openEditor('delete', user);
    actions.append(edit, remove);
}
```

## 逐行读懂

表中行号对照上方链接里的完成版 `users.js` 第 47～65 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 47～53 | insertRow 新建一行。三个 insertCell 分别写编号、账号和时间。textContent 保证账号按文字显示。 |
| 54～58 | 增加操作单元格。点击编辑时把当前 user.id 传给 editUser。 |
| 59～63 | 当前管理员的删除按钮禁用。其他行点击时只打开确认框。 |
| 64～65 | 把两个按钮放进本行的最后一格。 |

**把它放进这次操作里看**　给编号 7 的用户画行时，onclick 记住了那一行的 user。所以点击后传的是 7，即使它排在第一行。

**对照出处**　[原项目与教学网页的分工](../01_CQWM对照与五个接口.md)

---

[上一课 · 把五个接口共用的 fetch 写一次](37_手写练习逐行精讲_users.js_把五个接口共用的 fetch 写一次.md) · **[下一课 · 发出分页查询并算最后一页](39_手写练习逐行精讲_users.js_发出分页查询并算最后一页.md)**
