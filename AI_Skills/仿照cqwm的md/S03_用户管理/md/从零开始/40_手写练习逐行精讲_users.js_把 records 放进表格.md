# S03 · 40　把 records 放进表格

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/users.js) · [文件说明](../sky-server/src/main/resources/static/users.js.md)

**用 JavaScript 接口请求驱动表格**　接着上一课的 try。分页数据已经在 data 中，页面要按它更新每个区域。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\users.js
```

1. 展开 `sky-server → src → main → resources → static`，双击 `users.js`。
2. 接着上一课，在同一个文件末尾继续写。上一段的最后一行是 `}`。保留已有代码，按本课缩进接着写。

## 这次只写这一段

```javascript
        // 清掉上一页，再把 records 中每条记录画成一行。
        el('rows').replaceChildren();
        data.records.forEach(renderRow);
        el('total').textContent = '共 ' + data.total + ' 条';
        el('page').textContent = query.page + ' / ' + pages;
        el('prev').disabled = query.page <= 1;
        el('next').disabled = query.page >= pages;
        el('empty').hidden = data.records.length > 0;
        el('access').hidden = true;
        el('add').hidden = el('list').hidden = false;
        notice(message);
    } catch (error) {
        if (ticket === version || !el('access').hidden) {
            el('rows').replaceChildren();
            notice(error.message, true);
        }
    }
}
```

## 逐行读懂

表中行号对照上方链接里的完成版 `users.js` 第 81～98 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 81～83 | 先移除旧行，再把每条公开资料传给 renderRow。 |
| 84～88 | 用 total 显示总数，更新当前页和两个按钮状态，没有记录才显示空提示。 |
| 89～91 | 请求成功后才显示管理区，显示本次操作的反馈。 |
| 92～98 | 失败时清除旧数据并提示原因，结束 try 和 loadPage。 |

**把它放进这次操作里看**　第 3 页有 3 条时，表格只有 3 行，底部仍能显示共 23 条。

**对照出处**　[原项目与教学网页的分工](../01_CQWM对照与五个接口.md)

---

[上一课 · 发出分页查询并算最后一页](39_手写练习逐行精讲_users.js_发出分页查询并算最后一页.md) · **[下一课 · 根据动作切换弹窗内容](41_手写练习逐行精讲_users.js_根据动作切换弹窗内容.md)**
