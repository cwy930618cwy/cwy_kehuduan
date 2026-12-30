# S03 · 41　根据动作切换弹窗内容

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/users.js) · [文件说明](../sky-server/src/main/resources/static/users.js.md)

**用 JavaScript 接口请求驱动表格**　共用一个编辑窗口的关键是先记录操作，再决定输入框是否允许使用。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\users.js
```

1. 展开 `sky-server → src → main → resources → static`，双击 `users.js`。
2. 接着上一课，在同一个文件末尾继续写。上一段的最后一行是 `}`。保留已有代码，按本课缩进接着写。

## 这次只写这一段

```javascript
// 新增只填账号和密码。编辑只改账号。删除只显示待确认的编号与账号。
function openEditor(action, user = {}) {
    mode = action;
    selectedId = user.id;
    el('editForm').reset();
    el('error').textContent = '';
    el('title').textContent = {add: '新增用户', edit: '编辑用户', delete: '删除用户'}[mode];
    el('nameField').hidden = el('username').disabled = mode === 'delete';
    el('pwdField').hidden = el('password').disabled = mode !== 'add';
    el('username').value = user.username || '';
    el('detail').textContent = mode === 'delete'
        ? '确定删除用户 #' + user.id + '「' + user.username + '」？删除后无法撤销。'
        : mode === 'edit' ? '用户 #' + user.id + '，仅修改账号，保留原密码。' : '为新用户设置本地登录账号。';
    el('save').textContent = mode === 'delete' ? '确认删除' : '保存';
    el('save').className = mode === 'delete' ? 'danger' : 'primary';
    el('editor').showModal();
    if (mode === 'delete') el('cancel').focus();
}
```

## 逐行读懂

表中行号对照上方链接里的完成版 `users.js` 第 100～117 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 100～105 | 记住 mode、selectedId，清空上次的输入和错误。 |
| 106～109 | 按模式选标题，隐藏不用的输入框并停用它，编辑时回填账号。 |
| 110～114 | 删除时把编号和账号写在确认提示中，并使用红色按钮。 |
| 115～117 | showModal 打开窗口，删除时把焦点放在取消上。 |

**把它放进这次操作里看**　新增时两个框都能填，改名时只有账号框，删除时两个框都停用。打开对话框本身不执行写入。

**对照出处**　[原项目与教学网页的分工](../01_CQWM对照与五个接口.md)

---

[上一课 · 把 records 放进表格](40_手写练习逐行精讲_users.js_把 records 放进表格.md) · **[下一课 · 先查详情再打开编辑框](42_手写练习逐行精讲_users.js_先查详情再打开编辑框.md)**
