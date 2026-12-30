# S03 · 42　先查详情再打开编辑框

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/users.js) · [文件说明](../sky-server/src/main/resources/static/users.js.md)

**用 JavaScript 接口请求驱动表格**　表格显示的账号可能是几分钟前取的。点编辑时根据编号查一次最新资料。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\users.js
```

1. 展开 `sky-server → src → main → resources → static`，双击 `users.js`。
2. 接着上一课，在同一个文件末尾继续写。上一段的最后一行是 `}`。保留已有代码，按本课缩进接着写。

## 这次只写这一段

```javascript
// 点编辑时按编号重新查询，显示服务器返回的最新账号。
async function editUser(id) {
    try {
        const user = await request(api + '/' + id);
        openEditor('edit', user);
    } catch (error) {
        notice(error.message, true);
    }
}
```

## 逐行读懂

表中行号对照上方链接里的完成版 `users.js` 第 119～127 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 119～122 | id 从编辑按钮传进来。字符串拼接得到 /admin/user/7，request 默认 GET。 |
| 123 | 新查到的对象交给 openEditor，模式写 edit。 |
| 124～127 | 找不到该用户时只展示错误，不打开过期表单。 |

**把它放进这次操作里看**　点编辑发 GET，点保存才发 PUT。先查再改就是两个独立请求。

**对照出处**　[原项目与教学网页的分工](../01_CQWM对照与五个接口.md)

---

[上一课 · 根据动作切换弹窗内容](41_手写练习逐行精讲_users.js_根据动作切换弹窗内容.md) · **[下一课 · 把三个提交动作分给不同接口](43_手写练习逐行精讲_users.js_把三个提交动作分给不同接口.md)**
