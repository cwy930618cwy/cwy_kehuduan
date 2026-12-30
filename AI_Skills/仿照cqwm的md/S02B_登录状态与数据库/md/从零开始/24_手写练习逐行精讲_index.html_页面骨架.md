# S02B · 24　新建一个网页，留出表单和脚本的位置

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/index.html) · [文件说明](../sky-server/src/main/resources/static/index.html.md)

选学网页从这里开始。先留出样式、表单、资料和脚本的位置。这一课只写一份 HTML 文件的外框。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\index.html
```

1. 展开手写版 `sky-server → src → main → resources`，与 db、mapper 同一级新建目录 `static`。
2. 右击 **static → 新建 → 文件**，输入 `index.html`。IDEA 自动生成的默认 HTML 外框可以用本课的内容统一替换，只保留一份。
3. 先写 html 里的 head 和 body，再往 body 里加 main。`<style>` 和 `<script>` 的开始与结束标签先挨着写，后面再往里填内容。

## 先写网页骨架

```html
<!doctype html>
<html lang="zh-CN">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width,initial-scale=1">
<title>账号登录练习 · S02</title>
<style>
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
    </section>
  </div>
  <footer>登录后按 F5 刷新，再退出并刷新一次。观察两次查询中 data 的变化。</footer>
</main>
<script>
</script>
</body>
</html>
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～3 | `doctype、html、head` | 声明 HTML 文档，语言用简体中文。head 放页面设置。 |
| 4～6 | `meta、title` | 指定 UTF-8、适配屏幕宽度，并设置浏览器标签页标题。 |
| 7～9 | `style` | 在 head 内留出样式区。第 31 课填入 CSS。 |
| 10～12 | `body、main、header` | 进入页面可见部分，先放页头。 |
| 13～15 | `h1、state` | 输出主标题和状态栏。状态暂时写“查询中”，后面由 JavaScript 更新。 |
| 16～19 | `grid、section、title、hint` | 建立左右区域的容器，左侧先放标题和提示。 |
| 20～21 | `两个结束标签` | 前一个结束左侧 section，后一个结束 grid。下一课表单要放在 section 内。 |
| 22～23 | `footer、/main` | 页脚写页面提示文字，结束主体。 |
| 24～27 | `script、/body、/html` | 给 JavaScript 留位置，再关掉正文和文档。 |

### 四处插入位置

| 接下来写什么 | 写在哪里 |
| --- | --- |
| 输入框和用户资料 | `</section>` 前 |
| 右侧返回内容 | `</section>` 和后面的 `</div>` 之间 |
| JavaScript | `<script>` 与 `</script>` 之间 |
| CSS | `<style>` 与 `</style>` 之间 |

这些标签都是写给浏览器看的。第 23 课的控制器不用再改。

---

[上一课 · 写 logout，只结束这次登录](23_手写练习逐行精讲_UserController.java_退出.md) · **[下一课 · 手写两个输入框和两个提交按钮](25_手写练习逐行精讲_index.html_账号密码.md)**
