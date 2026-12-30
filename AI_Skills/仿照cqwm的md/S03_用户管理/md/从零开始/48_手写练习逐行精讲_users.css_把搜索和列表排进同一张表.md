# S03 · 48　把搜索和列表排进同一张表

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/users.css) · [文件说明](../sky-server/src/main/resources/static/users.css.md)

**调整桌面和手机排版**　账号最长可以到 64 个字符，整行还要留出时间和按钮的位置。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\users.css
```

1. 展开 `sky-server → src → main → resources → static`，双击 `users.css`。
2. 接着上一课，在同一个文件末尾继续写。上一段的最后一行是 `#notice.failure, #error, .remove { color: #ae3528 }`。保留已有代码，按本课缩进接着写。

## 这次只写这一段

```css
/* 搜索栏和表格在同一块白色区域内。 */
section, dialog { background: white; border: 1px solid #dce4ec; border-radius: 16px; overflow: hidden }
#access, #search, footer, #editForm { padding: 24px }
#access p, #detail { margin-top: 10px }
input, button { font: inherit; color: inherit; background: white; border: 1px solid #bfccd7; border-radius: 8px; padding: 8px 15px }
button { cursor: pointer; font-weight: 600; color: #155854 }
button:hover { background: #eef7f6 }
button:disabled { opacity: .48; cursor: not-allowed }
:focus-visible { outline: 3px solid #5bbcb4; outline-offset: 2px }
.primary { background: #007561; border-color: #007561; color: white }
.primary:hover { background: #005a4c }
#keyword { width: min(340px,100%); background: #fbfcfe }
.scroll { overflow-x: auto }
table { border-collapse: collapse; width: 100%; min-width: 660px; text-align: left }
th, td { padding: 14px 22px; border-bottom: 1px solid #e2e9ef; white-space: nowrap }
th { font-size: 14px; color: #48627b; background: #edf3f8 }
td:nth-child(2) { font-weight: 600; max-width: 320px; white-space: normal; overflow-wrap: anywhere }
td:last-child, th:last-child { text-align: right }
td button { padding: 4px 8px; border: none; font-size: 14px }
#empty { text-align: center; color: #53697d; padding: 36px 16px }
footer button { padding: 5px 12px }
```

## 逐行读懂

表中行号对照上方链接里的完成版 `users.css` 第 20～40 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 20～23 | 白底和圆角围出查询区域，统一内部间距。 |
| 24～31 | 输入框和按钮保持同样高度，补上悬停、禁用、键盘焦点样式。 |
| 32～36 | 窄屏时只在表格内部横向滚动。第二列允许长账号换行。 |
| 37～40 | 最右一列对齐操作按钮，列表为空时展示提示。 |

**把它放进这次操作里看**　表格横向滚动只发生在 scroll 容器里。页面外层不会因为一个长账号被无限撑宽。

**对照出处**　[原项目与教学网页的分工](../01_CQWM对照与五个接口.md)

---

[上一课 · 排好标题导航和操作提示](47_手写练习逐行精讲_users.css_排好标题导航和操作提示.md) · **[下一课 · 调整弹窗和手机上的排版](49_手写练习逐行精讲_users.css_调整弹窗和手机上的排版.md)**
