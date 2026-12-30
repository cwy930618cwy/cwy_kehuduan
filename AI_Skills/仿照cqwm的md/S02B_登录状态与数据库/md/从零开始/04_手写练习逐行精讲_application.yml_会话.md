# S02B · 04　把网页端口改成 8081，接着写会话配置

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/resources/application.yml) · [小皮版完整配置](../数据库/小皮从零开始/08_让Java连接小皮.md) · [文件说明](../sky-server/src/main/resources/application.yml.md)

这节继续写手写版 `application.yml`。之前的基础课用 `8080`，本节把网页端口统一为 `8081`，小皮的数据库端口仍用 `3306`。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\application.yml
```

1. 在手写版 `sky-server → src → main → resources` 直接打开 `application.yml`，它与刚建的 db 目录同级。
2. 把 `server` 下面原有的 `port` 值改成 `8081`，只保留一个 `port: 8081`。在这行末尾按 Enter。
3. 按下面的缩进逐行向下写。用空格缩进，`address` 和 `servlet` 要与原来的 `port` 左侧对齐。

## 接在 port 下方写这 10 行

```yaml
  # 登录练习只在本机开放。
  address: 127.0.0.1
  servlet:
    session:
      # 30 分钟没有请求后，此次登录失效。
      timeout: 30m
      cookie:
        name: CWY_XIAOPI_SESSION
        http-only: true
        same-site: strict
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～2 | `address: 127.0.0.1` | 前面 2 个空格，仍然属于 server。让这个后端只监听本机。 |
| 3 | `servlet:` | 2 个空格。开始写 Web 容器的设置，下一行往右缩进。 |
| 4 | `session:` | 4 个空格。配置后端在多次请求之间保存的会话。 |
| 5～6 | `timeout: 30m` | 6 个空格。会话连续 30 分钟没有访问就会过期。m 表示分钟。 |
| 7 | `cookie:` | 6 个空格。下面三项配置浏览器带回会话编号时用到的 Cookie。 |
| 8 | `name: CWY_XIAOPI_SESSION` | 指定这个项目使用的会话 Cookie 名。 |
| 9 | `http-only: true` | 8 个空格，浏览器可自动发送这个 Cookie，页面脚本不能直接读它。 |
| 10 | `same-site: strict` | 8 个空格，与上一行对齐。跨站请求不会随意带上这枚 Strict Cookie。 |

### 为什么先写会话配置？

小明以后点登录，Java 会把编号 7 存到 Session 里。这里决定这种会话可以空闲多久。`30m` 不会改变用户表里的注册时间。

```text
server
  ├─ port
  ├─ address
  └─ servlet
       └─ session
            ├─ timeout
            └─ cookie
```

树形图只用来看层级。下一课回到最左边写和 server 平级的配置。

---

[上一课 · 新建 login.sql，给小明的账号建一张表](03_手写练习逐行精讲_login.sql.md) · **[下一课 · 写数据库连接地址，告诉 Java 去哪里查](05_手写练习逐行精讲_application.yml_连接数据库.md)**
