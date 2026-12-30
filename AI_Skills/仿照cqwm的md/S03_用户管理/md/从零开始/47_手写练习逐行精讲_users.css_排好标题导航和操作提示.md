# S03 · 47　排好标题导航和操作提示

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/users.css) · [文件说明](../sky-server/src/main/resources/static/users.css.md)

**调整桌面和手机排版**　HTML 已经决定显示什么，CSS 从页面最外层开始决定怎么排。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\users.css
```

1. 在手写区展开 `sky-server → src → main → resources → static`。缺少哪一级目录就在它的上一级右击 **新建 → 目录**，只填缺少的名字。
2. 右击最后一级目录，选 **新建 → 文件**，输入 `users.css`。文件名要带扩展名。
3. 从文件第一行写起，后面几课顺序追加。编辑器自动补齐的闭合标签只保留一份。

## 这次只写这一段

```css
/* 页面沿用登录课的浅灰底、深蓝文字和绿色主按钮。 */
* { box-sizing: border-box }
[hidden] { display: none !important }
body { margin: 0; background: #f3f5f8; color: #182c41; font: 16px/1.6 system-ui,"Microsoft YaHei",sans-serif }
main { width: min(1040px,92%); margin: 32px auto }
a, small, #notice { color: #006854 }
a { font-weight: 600; text-underline-offset: 4px }
nav, header, footer, #search, .actions { display: flex; align-items: center; gap: 12px; flex-wrap: wrap }
nav, header, footer { justify-content: space-between }
nav, footer, #detail { color: #53697d; font-size: 14px }
header { margin-top: 32px }
small { font-weight: 700; letter-spacing: 1px }
h1, h2, p { margin: 0 }
h1 { font-size: 32px }
h2 { font-size: 22px }
p { overflow-wrap: anywhere }
#notice { min-height: 36px; margin: 4px 0 8px }
#notice.failure, #error, .remove { color: #ae3528 }
```

## 逐行读懂

表中行号对照上方链接里的完成版 `users.css` 第 1～18 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 1～5 | 让元素宽度包含内边距，保留 hidden 的隐藏效果，限制页面最大宽度。 |
| 6～10 | 入口链接、头部与底部统一配色和 flex 排列，空间不足自动换行。 |
| 11～16 | 设置标题、正文的间隔和换行。 |
| 17～18 | 提示区域预留高度，错误和删除使用单独的颜色。 |

**把它放进这次操作里看**　hidden 的规则放在这里，防止后面写的 flex 意外把应隐藏的内容显示出来。

**对照出处**　[原项目与教学网页的分工](../01_CQWM对照与五个接口.md)

---

[上一课 · 页面刚打开时从哪里开始](46_手写练习逐行精讲_users.js_页面刚打开时从哪里开始.md) · **[下一课 · 把搜索和列表排进同一张表](48_手写练习逐行精讲_users.css_把搜索和列表排进同一张表.md)**
