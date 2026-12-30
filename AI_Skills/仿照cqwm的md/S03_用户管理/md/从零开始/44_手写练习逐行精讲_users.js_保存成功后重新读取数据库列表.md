# S03 · 44　保存成功后重新读取数据库列表

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/users.js) · [文件说明](../sky-server/src/main/resources/static/users.js.md)

**用 JavaScript 接口请求驱动表格**　页面先等后端成功，再重新查询。账号重复时，用户还需要留在弹窗里改输入。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\users.js
```

1. 展开 `sky-server → src → main → resources → static`，双击 `users.js`。
2. 接着上一课，在同一个文件末尾继续写。上一段的最后一行是 `}`。保留已有代码，按本课缩进接着写。

## 这次只写这一段

```javascript
        // 新用户排在最前面，添加成功后清除过滤条件，回到首页。
        if (mode === 'add') {
            query.username = el('keyword').value = '';
            query.page = 1;
        }
        el('editor').close();
        await loadPage({add: '已新增用户', edit: '已保存修改', delete: '已删除用户'}[mode]);
    } catch (error) {
        if (el('editor').open) el('error').textContent = error.message;
        else notice(error.message, true);
    } finally {
        el('save').disabled = el('cancel').disabled = false;
    }
};
```

## 逐行读懂

表中行号对照上方链接里的完成版 `users.js` 第 144～157 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 144～148 | 新增成功清空搜索条件并回到第 1 页，和按编号倒序配合。 |
| 149～150 | 关闭窗口，按当前模式选择成功消息，用 loadPage 取最新数据。 |
| 151～153 | 失败时，窗口仍打开就在窗口内提示，否则显示在页面顶部。 |
| 154～157 | finally 恢复按钮，结束整个提交事件。 |

**把它放进这次操作里看**　例如只看 xiao，改成 ming 后，这行可能从搜索结果消失。重置搜索即可再找到它。

**对照出处**　[原项目与教学网页的分工](../01_CQWM对照与五个接口.md)

---

[上一课 · 把三个提交动作分给不同接口](43_手写练习逐行精讲_users.js_把三个提交动作分给不同接口.md) · **[下一课 · 把搜索翻页和取消按钮连起来](45_手写练习逐行精讲_users.js_把搜索翻页和取消按钮连起来.md)**
