# S02B · 31　补上布局和样式，让资料与响应并排显示

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/index.html) · [文件说明](../sky-server/src/main/resources/static/index.html.md)

最后补网页样式。先写整体布局，再写输入框、按钮和 JSON 栏。所有内容都在第 24 课预留的 style 标签之间。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\index.html
```

1. 回到手写 `index.html` 文件顶部，找到 `<style>` 和 `</style>`。
2. 将下面样式写进这两个标签之间。不要再加第二对 style 标签。
3. 可以分三段抄，第 1～16 行定页面布局，第 17～28 行定输入和按钮，第 29～33 行定响应区和窄屏显示。

## 只写 style 里面的内容

```css
*{box-sizing:border-box}
body{margin:0;background:#f3f5f8;color:#182c41;font:16px/1.6 system-ui,"Microsoft YaHei",sans-serif}
main{width:min(960px,92%);margin:clamp(30px,9vh,105px) auto}
header,.row,.actions{display:flex;align-items:center;justify-content:space-between;gap:12px}
header{margin-bottom:24px}
small{color:#50657b;font:600 13px/1.5 monospace;letter-spacing:1px}
h1,h2,p,dl,pre{margin:0}
h1{font-size:clamp(25px,4vw,34px);letter-spacing:-.04em}
h2{font-size:19px}
#state{display:flex;align-items:center;gap:8px;font-size:14px;white-space:nowrap}
#state:before{content:"";width:9px;height:9px;border-radius:50%;background:#8996a6}
#state.active:before{background:#008364}
.grid{display:grid;grid-template-columns:1fr 1.1fr;gap:18px}
section,aside{padding:clamp(20px,3.5vw,32px);border-radius:18px}
section{background:white;border:1px solid #dfe5ec}
aside{background:#15283d;color:#eef5ff;min-width:0;display:flex;flex-direction:column}
p{font-size:14px;color:#586b7e}
#hint{margin:6px 0 19px}
label,dt{display:block;font-size:14px;font-weight:600;margin-top:15px}
input,button{font:inherit;border:1px solid #cbd6df;border-radius:9px;padding:10px 14px}
input{width:100%;margin-top:6px;background:#fafbfd;color:inherit}
:focus-visible{outline:3px solid #5bbcb4;outline-offset:2px}
.actions{margin-top:24px}
button{cursor:pointer;background:white;color:#155854;font-weight:600;flex:1}
button.primary{background:#007561;color:white;border-color:#007561}
button:hover{filter:brightness(.94)}
button:disabled{opacity:.6;cursor:wait}
dd{margin:2px 0 0;overflow-wrap:anywhere;font-size:18px}
#route{display:block;margin:18px 0;padding-bottom:13px;border-bottom:1px solid #35495c;color:#82e0ca}
pre{white-space:pre-wrap;overflow-wrap:anywhere;font:15px/1.75 Consolas,monospace;min-height:185px}
aside p{margin-top:auto;padding-top:18px;color:#bed1df}
footer{margin-top:20px;color:#516479;font-size:14px}
@media(max-width:740px){.grid{grid-template-columns:1fr}pre{min-height:0;font-size:14px}}
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～3 | `*、body、main` | 统一盒子尺寸计算，设置网页背景、字体和主体的最大宽度。 |
| 4～9 | `header、small、h1、h2` | 排列标题区，统一字号与间距。 |
| 10～12 | `#state` | 用伪元素画状态点。showUser 切换 active 后，点的颜色也会变化。 |
| 13～16 | `.grid、section、aside` | 用网格划分两栏，分别设置白色资料区与深色 JSON 区。 |
| 17～21 | `p、label、input` | 安排提示、标签和输入框。输入框占满当前列。 |
| 22～27 | `focus-visible、actions、button` | 设置焦点提示、按钮颜色、悬停与禁用效果。 |
| 28～32 | `dd、#route、pre、footer` | 处理用户资料、请求路径、JSON 换行和页脚文字。 |
| 33 | `@media` | 可用宽度较小时改成上下两块，避免左右两栏太挤。 |

### 三种选择器怎样找到前面写的内容？

`button` 按标签名找所有按钮。`.actions` 按 class 找按钮区域。`#state` 按 id 找登录状态文字。CSS 只改展示，不需要再改登录接口。

到这里，手写的页面与后端对应完成。下面是这八课拼成的整份 HTML。

## 全部写完后的对照

下面是前几步拼好的整个文件，只用来找位置，**不用再写第二遍**。

<details>
<summary>展开查看 index.html 全文</summary>

```html
<!doctype html>
<html lang="zh-CN">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width,initial-scale=1">
<title>账号登录练习 · S02</title>
<style>
*{box-sizing:border-box}
body{margin:0;background:#f3f5f8;color:#182c41;font:16px/1.6 system-ui,"Microsoft YaHei",sans-serif}
main{width:min(960px,92%);margin:clamp(30px,9vh,105px) auto}
header,.row,.actions{display:flex;align-items:center;justify-content:space-between;gap:12px}
header{margin-bottom:24px}
small{color:#50657b;font:600 13px/1.5 monospace;letter-spacing:1px}
h1,h2,p,dl,pre{margin:0}
h1{font-size:clamp(25px,4vw,34px);letter-spacing:-.04em}
h2{font-size:19px}
#state{display:flex;align-items:center;gap:8px;font-size:14px;white-space:nowrap}
#state:before{content:"";width:9px;height:9px;border-radius:50%;background:#8996a6}
#state.active:before{background:#008364}
.grid{display:grid;grid-template-columns:1fr 1.1fr;gap:18px}
section,aside{padding:clamp(20px,3.5vw,32px);border-radius:18px}
section{background:white;border:1px solid #dfe5ec}
aside{background:#15283d;color:#eef5ff;min-width:0;display:flex;flex-direction:column}
p{font-size:14px;color:#586b7e}
#hint{margin:6px 0 19px}
label,dt{display:block;font-size:14px;font-weight:600;margin-top:15px}
input,button{font:inherit;border:1px solid #cbd6df;border-radius:9px;padding:10px 14px}
input{width:100%;margin-top:6px;background:#fafbfd;color:inherit}
:focus-visible{outline:3px solid #5bbcb4;outline-offset:2px}
.actions{margin-top:24px}
button{cursor:pointer;background:white;color:#155854;font-weight:600;flex:1}
button.primary{background:#007561;color:white;border-color:#007561}
button:hover{filter:brightness(.94)}
button:disabled{opacity:.6;cursor:wait}
dd{margin:2px 0 0;overflow-wrap:anywhere;font-size:18px}
#route{display:block;margin:18px 0;padding-bottom:13px;border-bottom:1px solid #35495c;color:#82e0ca}
pre{white-space:pre-wrap;overflow-wrap:anywhere;font:15px/1.75 Consolas,monospace;min-height:185px}
aside p{margin-top:auto;padding-top:18px;color:#bed1df}
footer{margin-top:20px;color:#516479;font-size:14px}
@media(max-width:740px){.grid{grid-template-columns:1fr}pre{min-height:0;font-size:14px}}
</style>
</head>
<body>
<main>
  <header>
    <div><small>S02 / 本地练习</small><h1>账号注册与登录</h1></div>
    <span id="state" role="status">查询中</span>
  </header>
  <div class="grid">
    <section>
      <h2 id="title">账号和密码</h2>
      <p id="hint" role="status">首次使用，先注册一个练习账号。</p>
      <form id="form">
        <label>账号<input id="username" required maxlength="64" autocomplete="username" placeholder="例如 xiaoming"></label>
        <label>密码<input id="password" type="password" required autocomplete="current-password" placeholder="请用练习专用密码"></label>
        <div class="actions">
          <button type="submit" class="primary" value="login">登录</button>
          <button type="submit" value="register">注册账号</button>
        </div>
      </form>
      <div id="profile" hidden>
        <dl>
          <dt>用户 ID</dt><dd id="uid"></dd>
          <dt>账号</dt><dd id="account"></dd>
          <dt>注册时间</dt><dd id="created"></dd>
        </dl>
        <div class="actions">
          <button id="refresh" class="primary">查询当前用户</button>
          <button id="logout">退出登录</button>
        </div>
      </div>
    </section>
    <aside>
      <h2>后端返回的 JSON</h2>
      <code id="route"></code>
      <pre id="json" aria-live="polite"></pre>
      <p id="explain"></p>
    </aside>
  </div>
  <footer>登录后按 F5 刷新，再退出并刷新一次。观察两次查询中 data 的变化。</footer>
</main>
<script>
// 按页面元素的 id 找到输入框、按钮或展示位置。
const el = id => document.getElementById(id);
// 只用后端返回的资料更新页面，不把账号或登录状态写进本地存储。
function showUser(user) {
    el('form').hidden = !!user;
    el('profile').hidden = !user;
    el('state').textContent = user ? '已登录' : '未登录';
    el('state').classList.toggle('active', !!user);
    el('title').textContent = user ? '当前用户' : '账号和密码';
    el('uid').textContent = user?.id ?? '';
    el('account').textContent = user?.username ?? '';
    el('created').textContent = user ? user.createTime.replace('T', ' ') : '';
}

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
        if (result.code === 0) {
            el('hint').textContent = action === 'me' ? '第一次使用，请先注册账号，再登录。' : result.msg;
            el('explain').textContent = action === 'me' ? '当前浏览器没有有效登录，data 为空。' : '这次操作没有成功，原因写在 msg 里。';
        } else if (action === 'register') {
            el('hint').textContent = '注册成功，直接点“登录”即可。';
            el('explain').textContent = 'MySQL 已新增一行用户记录。注册这一步没有创建登录会话。';
        } else if (action === 'logout') {
            showUser(null);
            el('hint').textContent = '已退出。可以用刚才的账号再次登录。';
            el('explain').textContent = '本次会话已失效，数据库里的账号仍然保留。';
        } else {
            el('password').value = '';
            el('hint').textContent = '按 F5 刷新，看看后端还能不能认出你。';
            el('explain').textContent = action === 'login' ? '密码匹配。后端在 Session 中记住用户 ID，把三项资料放进 data。' : '浏览器带上会话 Cookie，后端取出用户 ID，再查一次 MySQL。';
        }
    } catch {
        el('state').textContent = '查询失败';
        el('state').classList.remove('active');
        el('json').textContent = '请求失败，请检查后端和 MySQL 是否已启动。';
        el('hint').textContent = '连接恢复后按 F5 重试。';
    } finally {
        buttons.forEach(button => button.disabled = false);
    }
}

// 表单共用账号和密码，用点击的按钮决定走哪个接口。
el('form').onsubmit = event => {
    event.preventDefault();
    send(event.submitter?.value || 'login');
};
el('refresh').onclick = () => send('me');
el('logout').onclick = () => send('logout');
// 第一次打开和按 F5 刷新时都查一次当前用户。
send('me');
</script>
</body>
</html>
```

</details>

---

[上一课 · 把表单、查询、退出和刷新接到 send](30_手写练习逐行精讲_index.html_绑定按钮.md) · **[回到手写目录](00_手写练习目录.md)**
