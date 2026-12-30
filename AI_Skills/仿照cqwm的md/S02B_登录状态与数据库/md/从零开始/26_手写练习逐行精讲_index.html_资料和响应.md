# S02B · 26　留出用户资料和 JSON 的显示位置

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/resources/static/index.html) · [文件说明](../sky-server/src/main/resources/static/index.html.md)

左边放用户资料，右边放接口返回的结果。两块内容分别写在 section 里面和外面，注意中间那行已有的结束标签。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\static\index.html
```

1. 在上节的 `</form>` 下方，找到紧接着的 `</section>`。
2. 把原来的这一行 `</section>` 替换为下方整段。第 12 行已经替你把它写回去了，避免出现两个结束标签。
3. 保留下方原有的 `</div>` 和 footer。它们属于更外层的区域。

## 用整段替换原来的 section 结束行

```html
      <div id="profile" hidden>
        <dl>
          <dt>用户 ID</dt><dd id="uid"></dd>
          <dt>账号</dt><dd id="account"></dd>
          <dt>注册时间</dt><dd id="created"></dd>
        </dl>
        <div class="actions">
          <button id="refresh" class="primary">查询当前用户</button>
          <button id="logout">退出登录</button>
        </div>
      </div>
    </section>
    <aside>
      <h2>后端返回的 JSON</h2>
      <code id="route"></code>
      <pre id="json" aria-live="polite"></pre>
      <p id="explain"></p>
    </aside>
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1 | `id="profile" hidden` | 建立资料区，刚打开时先隐藏。登录后显示它。 |
| 2～6 | `dl、dt、dd` | dt 放资料名称，dd 留出具体值。三个 id 分别是 uid、account 和 created。 |
| 7～10 | `refresh、logout` | 给查询和退出按钮起名字。它们位于表单外，后面绑定各自的点击事件。 |
| 11～12 | `/div、/section` | 先结束资料区，再结束左侧区域。 |
| 13～14 | `aside` | 开始右边的说明区，写入标题。 |
| 15 | `id="route"` | 留出请求方法与路径的位置。 |
| 16 | `id="json"` | pre 能保留文字中的换行和空格，方便阅读 JSON。 |
| 17～18 | `id="explain"` | 放针对这次返回的白话解释，随后关掉右栏。 |

### 三个 id 怎么取值？

`uid` 接第 08 课 VO 里的 id，`account` 接 username，`created` 接 createTime。HTML 的 id 可以自己取名字，下一课会亲手写出这三组对应关系。

---

[上一课 · 手写两个输入框和两个提交按钮](25_手写练习逐行精讲_index.html_账号密码.md) · **[下一课 · 写 showUser，把 data 填到页面上](27_手写练习逐行精讲_index.html_显示用户.md)**
