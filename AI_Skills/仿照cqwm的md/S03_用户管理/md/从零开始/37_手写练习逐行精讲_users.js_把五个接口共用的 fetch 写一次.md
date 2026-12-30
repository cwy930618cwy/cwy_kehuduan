# S03 · 37　把五个接口共用的 fetch 写一次

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/users.js) · [文件说明](../sky-server/src/main/resources/static/users.js.md)

**用 JavaScript 接口请求驱动表格**　五个接口都要发请求并读 Result。路径、方式、请求体是变化的部分，可以作为函数参数。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\users.js
```

1. 展开 `sky-server → src → main → resources → static`，双击 `users.js`。
2. 接着上一课，在同一个文件末尾继续写。上一段的最后一行是 `}`。保留已有代码，按本课缩进接着写。

## 这次只写这一段

```javascript
// 按给定方式访问接口，成功返回 Result.data，失败交给页面显示。
async function request(path, method = 'GET', body) {
    // 沿用登录页的同源会话，不缓存用户资料。
    const options = {method, credentials: 'same-origin', cache: 'no-store'};
    if (body) {
        options.headers = {'Content-Type': 'application/json'};
        options.body = JSON.stringify(body);
    }
    // 等待 HTTP 响应，再读业务结果。
    const response = await fetch(path, options);
    if (response.status === 401 || response.status === 403) lockList();
    const result = await response.json();
    if (!response.ok || result.code !== 1) {
        throw Error(result.msg || '操作失败，请确认后端和 MySQL 已启动');
    }
    return result.data;
}
```

## 逐行读懂

表中行号对照上方链接里的完成版 `users.js` 第 29～45 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 29～32 | method 默认 GET。same-origin 带上同源会话，no-store 避免缓存用户资料。 |
| 33～36 | 只有传了 body 才设置 JSON 请求头并序列化。 |
| 37～40 | await 等待响应。401 和 403 先收起管理区，再读后端提示。 |
| 41～45 | HTTP 失败或业务 code 不是 1 都抛出错误。成功时只返回 result.data。 |

**把它放进这次操作里看**　调用 request(api + "/7") 拿到的是用户对象，直接读 user.username。外面不需要再写一次 .data。

**对照出处**　[原项目与教学网页的分工](../01_CQWM对照与五个接口.md)

---

[上一课 · 先让页面会显示提示和收起列表](36_手写练习逐行精讲_users.js_先让页面会显示提示和收起列表.md) · **[下一课 · 把一条资料画成一行](38_手写练习逐行精讲_users.js_把一条资料画成一行.md)**
