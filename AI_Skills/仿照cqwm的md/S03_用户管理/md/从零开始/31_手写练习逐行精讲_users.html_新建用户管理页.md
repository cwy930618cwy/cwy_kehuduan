# S03 · 31　新建用户管理页

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/users.html) · [文件说明](../sky-server/src/main/resources/static/users.html.md)

**在网页上摆放按钮、表格和弹窗**　本机 CQWM 只提供后端，这个 HTML 是练习用的操作界面。先写页面标题和入口。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\users.html
```

1. 在手写区展开 `sky-server → src → main → resources → static`。缺少哪一级目录就在它的上一级右击 **新建 → 目录**，只填缺少的名字。
2. 右击最后一级目录，选 **新建 → 文件**，输入 `users.html`。文件名要带扩展名。
3. 从文件第一行写起，后面几课顺序追加。编辑器自动补齐的闭合标签只保留一份。

## 这次只写这一段

```html
<!doctype html>
<html lang="zh-CN">
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>用户管理 · S03</title>
  <!-- HTML 负责结构，CSS 负责显示，JS 负责调用管理接口。 -->
  <link rel="stylesheet" href="/users.css">
  <script src="/users.js" defer></script>
</head>
<body>
<main>
  <!-- 保留回到上一课登录页的入口。 -->
  <nav><a href="/">← 注册与登录</a><span id="identity">正在读取会话…</span></nav>
  <header>
    <div><small>S03 / 管理端</small><h1>用户管理</h1></div>
    <button id="add" class="primary" hidden>＋ 新增用户</button>
  </header>
```

## 逐行读懂

表中行号对照上方链接里的完成版 `users.html` 第 1～18 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 1～6 | 声明 HTML、中文、字符编码、移动端宽度和标签页标题。 |
| 7～10 | link 加载样式，script 的 defer 让浏览器等文档解析后再执行脚本。 |
| 11～14 | main 放主要内容，/ 回到登录页，identity 留给当前账号。 |
| 15～18 | 新增按钮先放 hidden，管理请求成功后再显示。 |

**把它放进这次操作里看**　三个同级文件分工明确。users.html 定位置，users.js 决定何时发请求，users.css 控制外观。

**对照出处**　[原项目与教学网页的分工](../01_CQWM对照与五个接口.md)

---

[上一课 · 给登录页加一个入口](30_手写练习逐行精讲_index.html_给登录页加一个入口.md) · **[下一课 · 准备权限说明和搜索框](32_手写练习逐行精讲_users.html_准备权限说明和搜索框.md)**
