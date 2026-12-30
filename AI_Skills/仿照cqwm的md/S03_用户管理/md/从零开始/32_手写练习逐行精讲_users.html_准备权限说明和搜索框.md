# S03 · 32　准备权限说明和搜索框

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/users.html) · [文件说明](../sky-server/src/main/resources/static/users.html.md)

**在网页上摆放按钮、表格和弹窗**　没登录的人也能下载静态文件。真正的用户资料只有管理接口成功后才返回。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\users.html
```

1. 展开 `sky-server → src → main → resources → static`，双击 `users.html`。
2. 接着上一课，在同一个文件末尾继续写。上一段的最后一行是 `</header>`。保留已有代码，按本课缩进接着写。

## 这次只写这一段

```html
  <!-- 未登录、未授权或接口失败时给出说明。 -->
  <p id="notice" role="status">正在加载用户…</p>
  <section id="access" hidden>
    <h2>如何进入用户管理</h2>
    <p>用自己的账号<a href="/">登录</a>，在个人资料中查看用户 ID。</p>
    <p>仅在自己的电脑上，把 IDEA 的 SkyApplication 环境变量
      <code>CWY_ADMIN_USER_ID</code> 设为本人已有的用户 ID，重启后重新登录。</p>
    <p>当前账号没有授权时，管理接口不会返回用户列表。</p>
  </section>
  <!-- 先隐藏数据区，接口确认权限后再显示。 -->
  <section id="list" hidden>
    <form id="search">
      <input type="search" id="keyword" aria-label="账号关键词" placeholder="按账号搜索" maxlength="64">
      <button class="primary">查询</button>
      <button type="reset">重置</button>
    </form>
```

## 逐行读懂

表中行号对照上方链接里的完成版 `users.html` 第 19～34 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 19～20 | notice 用来显示进度和操作结果，role 方便辅助工具读取提示。 |
| 21～27 | access 是登录或授权说明，默认折叠。 |
| 28～29 | list 是数据区，默认也隐藏，等后面脚本控制。 |
| 30～34 | keyword 存放搜索词，普通按钮提交，reset 按钮让搜索框复原。 |

**把它放进这次操作里看**　权限不足时只展示说明和回登录页的链接。搜索框传的是账号片段，用户编号由行按钮提供。

**对照出处**　[原项目与教学网页的分工](../01_CQWM对照与五个接口.md)

---

[上一课 · 新建用户管理页](31_手写练习逐行精讲_users.html_新建用户管理页.md) · **[下一课 · 先把表头和翻页位置写好](33_手写练习逐行精讲_users.html_先把表头和翻页位置写好.md)**
