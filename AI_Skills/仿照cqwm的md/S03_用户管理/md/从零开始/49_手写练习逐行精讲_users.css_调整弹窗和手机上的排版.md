# S03 · 49　调整弹窗和手机上的排版

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/users.css) · [文件说明](../sky-server/src/main/resources/static/users.css.md)

**调整桌面和手机排版**　最后把删除确认和普通保存区分开，并让小屏幕还能看到表单。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\users.css
```

1. 展开 `sky-server → src → main → resources → static`，双击 `users.css`。
2. 接着上一课，在同一个文件末尾继续写。上一段的最后一行是 `footer button { padding: 5px 12px }`。保留已有代码，按本课缩进接着写。

## 这次只写这一段

```css
/* 弹窗里只强调当前操作，删除前单独显示红色确认按钮。 */
dialog { color: inherit; width: min(440px,94%); padding: 0; overflow: auto }
dialog::backdrop { background: #0e294866 }
label { display: block; font-weight: 600; margin-top: 16px }
label input { display: block; margin-top: 6px; width: 100%; font-weight: 400 }
#error { min-height: 36px; margin-top: 10px }
dialog .actions { justify-content: flex-end }
.danger { background: #b33429; color: white; border-color: #b33429 }
.danger:hover { background: #8e281c }
@media (max-width: 620px) {
  main { margin: 18px auto }
  #access, #search, footer, #editForm { padding: 16px }
  #keyword { width: 100% }
  code { overflow-wrap: anywhere }
}
```

## 逐行读懂

表中行号对照上方链接里的完成版 `users.css` 第 42～56 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 42～46 | 弹窗自适应窗口宽度，背景变暗，标签和输入框分行。 |
| 47～50 | 错误区域留高度，危险按钮用红色。真正的删除确认仍由 JS 处理。 |
| 51～56 | 小于等于 620 像素时缩小间距，搜索框占满一行，长配置名可以换行。 |

**把它放进这次操作里看**　到这里，按用户表格的一行回看整个过程。编辑先取详情，保存才执行修改，删除要点确认。

**对照出处**　[原项目与教学网页的分工](../01_CQWM对照与五个接口.md)

---

[上一课 · 把搜索和列表排进同一张表](48_手写练习逐行精讲_users.css_把搜索和列表排进同一张表.md) · **[回看五个接口如何串起来](../01_CQWM对照与五个接口.md)**
