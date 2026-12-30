# S03 · 34　三个动作共用一个弹窗

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/users.html) · [文件说明](../sky-server/src/main/resources/static/users.html.md)

**在网页上摆放按钮、表格和弹窗**　新增要密码，编辑只改账号，删除要确认。三个窗口布局接近，用一个 dialog 按模式切换。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\users.html
```

1. 展开 `sky-server → src → main → resources → static`，双击 `users.html`。
2. 接着上一课，在同一个文件末尾继续写。上一段的最后一行是 `</main>`。保留已有代码，按本课缩进接着写。

## 这次只写这一段

```html
<!-- 新增、编辑和删除共用一个对话框，按操作显示所需字段。 -->
<dialog id="editor" aria-labelledby="title">
  <form id="editForm">
    <h2 id="title"></h2>
    <p id="detail"></p>
    <label id="nameField">账号
      <input id="username" maxlength="64" autocomplete="off" required>
    </label>
    <label id="pwdField">初始密码
      <input id="password" type="password" autocomplete="new-password" required>
    </label>
    <p id="error" role="alert"></p>
    <div class="actions">
      <button id="cancel" type="button">取消</button>
      <button id="save" class="primary">保存</button>
    </div>
  </form>
</dialog>
</body>
</html>
```

## 逐行读懂

表中行号对照上方链接里的完成版 `users.html` 第 52～71 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 52～56 | dialog 是浏览器原生弹窗。editForm 统一处理提交，title、detail 由当前操作决定。 |
| 57～62 | 两个 label 包住输入框。账号限制为 64 个字符，密码输入框遮盖屏幕上的文字。 |
| 63～67 | 错误显示在 error，取消使用 type=button 避免提交，保存默认提交。 |
| 68～71 | 依次结束表单、弹窗、body 和 html。 |

**把它放进这次操作里看**　隐藏 required 输入框时还要设为 disabled，否则原生表单校验仍可能阻止提交。第 41 课会用到。

**对照出处**　[原项目与教学网页的分工](../01_CQWM对照与五个接口.md)

---

[上一课 · 先把表头和翻页位置写好](33_手写练习逐行精讲_users.html_先把表头和翻页位置写好.md) · **[下一课 · 先保存页面用到的几个值](35_手写练习逐行精讲_users.js_先保存页面用到的几个值.md)**
