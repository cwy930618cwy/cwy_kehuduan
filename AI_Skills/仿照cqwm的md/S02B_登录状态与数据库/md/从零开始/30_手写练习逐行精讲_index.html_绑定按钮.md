# S02B · 30　把表单、查询、退出和刷新接到 send

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/index.html) · [文件说明](../sky-server/src/main/resources/static/index.html.md)

函数已经写好了，最后把四个动作接到页面上，再写打开页面时的第一次查询。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\index.html
```

1. 找到 send 最末尾的 finally。它下面第一个右花括号结束 finally，第二个结束 send。
2. 把光标放在第二个右花括号后面，空一行。仍然在 `</script>` 之前。
3. 下方监听代码要与 send 函数同级，不能放在 send 里面。

## 在脚本结尾绑定动作

```javascript
// 表单共用账号和密码，用点击的按钮决定走哪个接口。
el('form').onsubmit = event => {
    event.preventDefault();
    send(event.submitter?.value || 'login');
};
el('refresh').onclick = () => send('me');
el('logout').onclick = () => send('logout');
// 第一次打开和按 F5 刷新时都查一次当前用户。
send('me');
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～2 | `form.onsubmit` | 为第 25 课的表单指定提交时调用的函数。event 代表这次提交。 |
| 3 | `event.preventDefault()` | 阻止表单按默认方式跳转，下面由我们写的 send 负责发请求。 |
| 4～5 | `event.submitter?.value` | 看实际触发提交的按钮，得到 login 或 register。取不到时沿用 login。 |
| 6 | `refresh.onclick` | 点击查询按钮时调用 send，动作名 me 对上第 22 课。 |
| 7 | `logout.onclick` | 点击退出按钮时调用 send，动作名 logout 对上第 23 课。 |
| 8～9 | `send('me')` | 最后一行直接调用，页面刚加载和刷新时都会查一次当前用户。 |

### 为什么前面用了箭头，最后一行却直接调用？

写 `() => send('me')` 时，浏览器拿到的是一个等点击再执行的函数。最后一行 `send('me')` 直接执行，所以即使没点按钮也能取得登录状态。

页面行为到这里写齐。第 31 课只处理布局。

---

[上一课 · 接住 JSON，分别处理注册、登录和退出](29_手写练习逐行精讲_index.html_接收响应.md) · **[下一课 · 补上布局和样式，让资料与响应并排显示](31_手写练习逐行精讲_index.html_样式.md)**
