# S02B · 27　写 showUser，把 data 填到页面上

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/index.html) · [文件说明](../sky-server/src/main/resources/static/index.html.md)

现在从 HTML 切换到 JavaScript。写一个函数，收到用户资料时显示三项值，收到 null 时显示登录表单。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\index.html
```

1. 在手写版 `index.html` 最下面找到 `<script>` 和 `</script>`。
2. 这次把代码写在两个标签之间，先写 el，再写 showUser。
3. 保留文件末尾的 `</script>`、`</body>`、`</html>`。下方片段只列脚本内容。

## 在 script 中先写这两个函数

```javascript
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
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～2 | `const el` | 把 document.getElementById 简写成一个函数。`el('uid')` 用来定位上节写的编号位置。 |
| 3～4 | `function showUser(user)` | 收到的 user 以后来自响应的 data。未登录时可以传 null。 |
| 5～6 | `hidden` | 两个感叹号把对象转成布尔值。user 有资料时隐藏 form、显示 profile，传 null 时相反。 |
| 7～9 | `state、title` | 根据 user 改状态文字、状态点样式和标题。 |
| 10 | `user?.id` | 有资料时取编号，没有资料时通过空值合并运算符补空字符串。 |
| 11 | `user?.username` | 把账号填进 id 为 account 的标签，textContent 表示按文字展示。 |
| 12～13 | `createTime.replace` | 显示时把日期和时间中间的 T 替换成空格。最后结束函数。 |

### 为什么函数参数叫 user？

稍后手写 `showUser(result.data)` 时，整块 data 交给这个参数。因此函数内部直接写 `user.username` 就能读到账号。这里没有重新从数据库查询，函数只管展示。

---

[上一课 · 留出用户资料和 JSON 的显示位置](26_手写练习逐行精讲_index.html_资料和响应.md) · **[下一课 · 写 send，把按钮动作变成请求](28_手写练习逐行精讲_index.html_发送请求.md)**
