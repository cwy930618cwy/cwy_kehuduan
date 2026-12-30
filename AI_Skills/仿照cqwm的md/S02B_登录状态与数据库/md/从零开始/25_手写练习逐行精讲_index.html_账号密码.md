# S02B · 25　手写两个输入框和两个提交按钮

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/index.html) · [文件说明](../sky-server/src/main/resources/static/index.html.md)

先让小明有地方输入账号密码。两个按钮共用一组输入框，用按钮的 value 区分接下来的操作。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\index.html
```

1. 保持在手写版 `resources/static/index.html`。搜索 `id="hint"`，定位到这一行结尾。
2. 在提示文字下面、`</section>` 上面空一行，写下方表单。
3. 先写 form 的首尾标签，再依次把两个 label 和 actions 区写到里面。

## 在提示文字下新增表单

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

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1 | `form id="form"` | 表单把两处输入和两个按钮放在一起。后面通过 form 找到它。 |
| 2 | `id="username"` | 给账号框起名。required 表示必填，maxlength 与表中的 64 对应。placeholder 只显示提示。 |
| 3 | `id="password"` | 密码框用 type="password" 隐藏输入文字。后续仍通过 value 取到输入内容。 |
| 4 | `class="actions"` | 把按钮放在同一个区域，样式放在最后一课。 |
| 5 | `value="login"` | 表面文字“登录”给人看，程序读 login。 |
| 6 | `value="register"` | 这个按钮仍然提交表单，但会带出 register 动作。 |
| 7～8 | `/div、/form` | 先关掉按钮区，再关掉整张表单。 |

### 为什么两个按钮都写 submit？

第 30 课只写一个表单提交处理函数。它读取这次实际点击的按钮，拿到 login 或 register，再把动作拼到 `/user/user/` 后面。

---

[上一课 · 新建一个网页，留出表单和脚本的位置](24_手写练习逐行精讲_index.html_页面骨架.md) · **[下一课 · 留出用户资料和 JSON 的显示位置](26_手写练习逐行精讲_index.html_资料和响应.md)**
