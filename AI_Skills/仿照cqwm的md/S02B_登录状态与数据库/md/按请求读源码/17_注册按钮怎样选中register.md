# 17　两个按钮放在同一张表单里，网页怎么知道我点了注册？

小明注册　/　[上一课 · 16](16_首次打开为什么请先登录.md) · [分步目录](00_分步学习目录.md) · [手写顺序](../从零开始/00_手写练习目录.md)

在 [index.html](../../../../../sky-server/src/main/resources/static/index.html) 找到 `id="form"`。输入框负责提供值，按钮负责选择动作。

[index.html](../../../../../sky-server/src/main/resources/static/index.html) · 第 53–60 行

```html
<form id="form">
  <label>账号<input id="username" required maxlength="64" autocomplete="username" placeholder="例如 xiaoming"></label>
  <label>密码<input id="password" type="password" required autocomplete="current-password" placeholder="请用练习专用密码"></label>
  <div class="actions">
    <button type="submit" class="primary" value="login">登录</button>
    <button type="submit" value="register">注册账号</button>
  </div>
</form>
```

- `id="username"` 和 `id="password"` 是网页查找输入框的名字。`placeholder` 是示例提示，用户没有输入时它不算账号。
- `required` 要求填入内容，`maxlength="64"` 限制账号长度。密码框的 `type="password"` 让页面隐藏输入的文字。
- 两个按钮都写了 `type="submit"`，都会触发表单提交。它们的 `value` 分别是 `login`、`register`。

[index.html](../../../../../sky-server/src/main/resources/static/index.html) · 第 143–146 行

```javascript
el('form').onsubmit = event => {
    event.preventDefault();
    send(event.submitter?.value || 'login');
};
```

按执行顺序读。`event` 是这次提交的事件，`preventDefault()` 阻止浏览器按普通表单方式跳转。`event.submitter` 指这次触发提交的按钮。`?.value` 在有按钮时读它的值，取不到有效值时 `|| 'login'` 使用默认动作。

小明点“注册账号”，于是最后的实际调用是 `send('register')`。

---

按钮上显示的汉字方便人看，程序取 value 里的 register 来拼地址。

[下一课 · 18　小明输入的两段文字是怎样送出去的？](18_把输入框拼成请求.md)
