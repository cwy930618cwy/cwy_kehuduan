# S03 · 33　先把表头和翻页位置写好

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/users.html) · [文件说明](../sky-server/src/main/resources/static/users.html.md)

**在网页上摆放按钮、表格和弹窗**　服务器返回的账号数量不固定，HTML 只先写四个固定的表头。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\users.html
```

1. 展开 `sky-server → src → main → resources → static`，双击 `users.html`。
2. 接着上一课，在同一个文件末尾继续写。上一段的最后一行是 `</form>`。保留已有代码，按本课缩进接着写。

## 这次只写这一段

```html
    <!-- 用户输入通过 JS 的 textContent 放进单元格。 -->
    <div class="scroll">
      <table aria-label="用户列表">
        <thead><tr><th>用户 ID</th><th>账号</th><th>注册时间</th><th>操作</th></tr></thead>
        <tbody id="rows"></tbody>
      </table>
    </div>
    <p id="empty" hidden>没有匹配的账号，请更换关键词或重置查询。</p>
    <!-- 统计数据由后端分页结果提供。 -->
    <footer>
      <span id="total"></span>
      <div class="actions">
        <button id="prev">上一页</button><span id="page"></span><button id="next">下一页</button>
      </div>
    </footer>
  </section>
</main>
```

## 逐行读懂

表中行号对照上方链接里的完成版 `users.html` 第 35～51 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 35～38 | 表格包在可横向滚动的容器里，四列依次展示编号、账号、时间和操作。 |
| 39～42 | tbody 的 id 为 rows，暂时不放示例数据。empty 在没有记录时显示。 |
| 43～49 | total 展示总条数，prev 和 next 绑定翻页，page 展示当前页和总页数。 |
| 50～51 | 关闭 list 和 main，对话框写在 main 外面。 |

**把它放进这次操作里看**　一页有 3 条记录，JS 就在 rows 里面创建 3 个 tr。无需手动在 HTML 里写死 3 个账号。

**对照出处**　[原项目与教学网页的分工](../01_CQWM对照与五个接口.md)

---

[上一课 · 准备权限说明和搜索框](32_手写练习逐行精讲_users.html_准备权限说明和搜索框.md) · **[下一课 · 三个动作共用一个弹窗](34_手写练习逐行精讲_users.html_三个动作共用一个弹窗.md)**
