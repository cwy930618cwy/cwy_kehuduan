# S02B · 28　写 send，把按钮动作变成请求

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/index.html) · [文件说明](../sky-server/src/main/resources/static/index.html.md)

接着写 `send(action)`。先让它能组装请求、收到结果并更新页面。下一课再给每种结果加提示文字。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\index.html
```

1. 在 `showUser` 最后的右花括号后空一行，仍然位于 `<script>` 内。
2. 先写 async 函数和 options，再按顺序写 try、catch、finally。下方给出这一步的整个函数。
3. 先让 `showUser(result.data)` 后面紧接 `} catch {`。下一课正好在这两行之间加分支。

## 先写 send 函数的第一版

```javascript
// 发送一个请求，显示真实响应。只有注册和登录会发送表单。
async function send(action) {
    const method = action === 'me' ? 'GET' : 'POST';
    const path = '/user/user/' + action;
    const options = {method, credentials: 'same-origin', cache: 'no-store'};
    if (action === 'register' || action === 'login') {
        options.headers = {'Content-Type': 'application/json'};
        options.body = JSON.stringify({username: el('username').value, password: el('password').value});
    }
    const buttons = document.querySelectorAll('button');
    buttons.forEach(button => button.disabled = true);
    el('route').textContent = method + ' ' + path;
    el('json').textContent = '正在请求…';
    el('explain').textContent = '';
    try {
        const response = await fetch(path, options);
        const result = await response.json();
        if (!response.ok || result.code === undefined) throw Error();
        el('json').textContent = JSON.stringify(result, null, 2);
        if (action === 'me' || action === 'login') showUser(result.data);
    } catch {
        el('state').textContent = '查询失败';
        el('state').classList.remove('active');
        el('json').textContent = '请求失败，请检查后端和 MySQL 是否已启动。';
        el('hint').textContent = '连接恢复后按 F5 重试。';
    } finally {
        buttons.forEach(button => button.disabled = false);
    }
}
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～2 | `async function send(action)` | 动作将由按钮传入。async 允许在函数里用 await 等待请求结果。 |
| 3～5 | `method、path、options` | me 用 GET，其余用 POST。路径使用公共前缀加动作名。同源请求可以带会话 Cookie，no-store 表示本次不使用缓存结果。 |
| 6～9 | `options.headers、options.body` | 只有注册或登录才把两个输入框的 value 拼成对象，再用 JSON.stringify 编成请求正文。 |
| 10～11 | `buttons` | 找到页面上的按钮，请求期间暂时禁用，减少重复提交。 |
| 12～14 | `route、json、explain` | 显示这次请求地址，提示等待，清掉上一条解释。 |
| 15～17 | `try、fetch、response.json` | 发送请求，先等响应，再把正文解析成 JavaScript 对象 result。 |
| 18 | `response.ok` | 请求状态异常或缺少业务 code 时进入错误处理。业务 code 为 0 仍是可以解释的接口结果。 |
| 19～20 | `JSON.stringify、showUser` | 把完整结果排到右栏。查询和登录时，把 data 送给上一课的函数。 |
| 21～25 | `catch` | 遇到请求或解析错误时，更新状态和说明。 |
| 26～29 | `finally` | 无论结果如何都恢复按钮，最后一个右花括号结束 send。 |

### 这一段怎样接上第 21 课？

```text
send('login')
  → POST /user/user/login
  → 控制器返回 Result<UserLoginVO>
  → result.data 交给 showUser
```

先把 send 当作接收一个动作名的工具。第 30 课才把点击按钮和调用这个工具接起来。

---

[上一课 · 写 showUser，把 data 填到页面上](27_手写练习逐行精讲_index.html_显示用户.md) · **[下一课 · 接住 JSON，分别处理注册、登录和退出](29_手写练习逐行精讲_index.html_接收响应.md)**
