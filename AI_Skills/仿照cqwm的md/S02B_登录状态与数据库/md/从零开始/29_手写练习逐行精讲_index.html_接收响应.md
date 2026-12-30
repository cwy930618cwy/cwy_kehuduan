# S02B · 29　接住 JSON，分别处理注册、登录和退出

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/index.html) · [文件说明](../sky-server/src/main/resources/static/index.html.md)

上一课已经拿到了 result。现在给四种返回情况写不同的提示，让小明知道刚才做完了哪一步。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\index.html
```

1. 在 `index.html` 搜 `showUser(result.data)`，找到 send 方法里的那一行。
2. 把光标放在该行末尾按 Enter，在原有的 `} catch {` 前插入下面 15 行。
3. 原来的 `} catch {` 还需要保留。新增代码最后一个右花括号只关掉条件分支。

## 只补 try 里面的结果分支

```javascript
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
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～3 | `result.code === 0` | 先处理业务不成功。查询自己时给出首次使用提示，其他操作显示后端返回的 msg。 |
| 4～6 | `action === 'register'` | 能走到这里说明注册成功。保留输入框的值，让用户接下来可以直接点登录。 |
| 7～10 | `action === 'logout'` | 退出后调用 showUser(null)，让资料隐藏、表单重现。数据库里的账号仍存在。 |
| 11～12 | `else` | 前面三个分支都没有进入，剩下成功登录或查询。清空密码输入框。 |
| 13～15 | `hint、explain` | 根据当前动作写登录或刷新的解释。最后结束整个条件结构。 |

### 为什么先判断 code？

如果只按动作判断，重名注册也会进入 register 分支显示“注册成功”。先判断 `result.code === 0`，失败时就不会再进入后面的成功分支。

---

[上一课 · 写 send，把按钮动作变成请求](28_手写练习逐行精讲_index.html_发送请求.md) · **[下一课 · 把表单、查询、退出和刷新接到 send](30_手写练习逐行精讲_index.html_绑定按钮.md)**
