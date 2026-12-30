# S03 · 35　先保存页面用到的几个值

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/users.js) · [文件说明](../sky-server/src/main/resources/static/users.js.md)

**用 JavaScript 接口请求驱动表格**　先把当前查看哪一页、登录人是谁、正在操作哪一条分开记。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\users.js
```

1. 在手写区展开 `sky-server → src → main → resources → static`。缺少哪一级目录就在它的上一级右击 **新建 → 目录**，只填缺少的名字。
2. 右击最后一级目录，选 **新建 → 文件**，输入 `users.js`。文件名要带扩展名。
3. 从文件第一行写起，后面几课顺序追加。编辑器自动补齐的闭合标签只保留一份。

## 这次只写这一段

```javascript
// 通过 id 找 HTML 元素。所有请求都发到当前页面所在的服务。
const el = id => document.getElementById(id);
// 管理端控制器的公共路径。
const api = '/admin/user';
// 当前搜索条件和分页参数。刷新列表时继续使用已提交的关键词。
const query = {username: '', page: 1, pageSize: 10};
// 当前登录人的编号，只用于页面提示，权限由服务器判断。
let currentId;
// 对话框正在处理的操作和选中行的编号。
let mode, selectedId;
// 新查询开始后，忽略较早返回的旧列表。
let version = 0;
```

## 逐行读懂

表中行号对照上方链接里的完成版 `users.js` 第 1～12 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 1～4 | el 根据 id 找元素，api 是管理控制器的路径前缀。 |
| 5～8 | query 的三个名字与查询 DTO 一致。currentId 来自 /user/user/me。 |
| 9～10 | mode 表示新增、编辑或删除，selectedId 表示目标用户。 |
| 11～12 | version 区分多次查询，让后发出的查询结果优先显示。 |

**把它放进这次操作里看**　登录人是 3，选中第 7 号用户点编辑时，currentId 为 3，selectedId 为 7。

**对照出处**　[原项目与教学网页的分工](../01_CQWM对照与五个接口.md)

---

[上一课 · 三个动作共用一个弹窗](34_手写练习逐行精讲_users.html_三个动作共用一个弹窗.md) · **[下一课 · 先让页面会显示提示和收起列表](36_手写练习逐行精讲_users.js_先让页面会显示提示和收起列表.md)**
