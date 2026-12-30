# S03 · 39　发出分页查询并算最后一页

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/users.js) · [文件说明](../sky-server/src/main/resources/static/users.js.md)

**用 JavaScript 接口请求驱动表格**　一个列表有 11 人，每页 10 条。假如最后一个人被删除，原来的第 2 页就空了，要回到第 1 页。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\users.js
```

1. 展开 `sky-server → src → main → resources → static`，双击 `users.js`。
2. 接着上一课，在同一个文件末尾继续写。上一段的最后一行是 `}`。保留已有代码，按本课缩进接着写。

## 这次只写这一段

```javascript
// 读取当前页。删除末页最后一条时，自动回到最后一个有效页。
async function loadPage(message = '') {
    // 记住这次查询的序号。
    const ticket = ++version;
    el('prev').disabled = el('next').disabled = true;
    try {
        // 地址中的三个参数与 UserPageQueryDTO 同名。
        const data = await request(api + '/page?' + new URLSearchParams(query));
        if (ticket !== version) return;
        const pages = Math.max(1, Math.ceil(data.total / query.pageSize));
        if (query.page > pages) {
            query.page = pages;
            return loadPage(message);
        }
```

## 逐行读懂

表中行号对照上方链接里的完成版 `users.js` 第 67～80 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 67～71 | 给这次请求分配 ticket，暂时禁用翻页按钮，避免反复点击。 |
| 72～75 | 把 query 编成 URL 参数，取回 data。旧请求迟到时直接退出。 |
| 76 | 总条数除以每页条数，向上取整，空表也显示 1 页。 |
| 77～80 | 请求页超出最后一页时先纠正页码再重新查询。 |

**把它放进这次操作里看**　这里的 loadPage 和 try 还没写完。紧接着写下一课的显示部分，最后再关大括号。

**对照出处**　[原项目与教学网页的分工](../01_CQWM对照与五个接口.md)

---

[上一课 · 把一条资料画成一行](38_手写练习逐行精讲_users.js_把一条资料画成一行.md) · **[下一课 · 把 records 放进表格](40_手写练习逐行精讲_users.js_把 records 放进表格.md)**
