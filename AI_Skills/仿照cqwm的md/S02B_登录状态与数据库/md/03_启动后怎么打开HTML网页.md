# 03　启动后怎么打开 HTML 网页？

**直接点击 [http://127.0.0.1:8081/](http://127.0.0.1:8081/) 打开注册登录页。**

## 1　已经在 IDEA 启动了，接下来点哪里？

1. 保持 IDEA 里的 `SkyApplication` 运行。控制台出现 `Started SkyApplication` 后，就可以打开网页了。
2. 在这台电脑上打开 Edge 或 Chrome，按 **Ctrl + L** 选中浏览器顶部的地址栏。
3. 复制下方这一整行，粘贴到地址栏，按 **Enter**。

```text
http://127.0.0.1:8081/
```

4. 看到 **账号注册与登录**、账号和密码输入框，以及 **后端返回的 JSON**，就打开对了。

第一次打开时，页面会自动询问后端「我登录了吗」。看到「请先登录」很正常。只想看页面，到这里就可以了。点「注册账号」并且注册成功后，数据库才会新增一行。

## 2　为什么地址里没写 index.html？

完成版的首页放在 [sky-server/src/main/resources/static/index.html](../../../../sky-server/src/main/resources/static/index.html)。Spring Boot 把这个文件作为默认首页，所以两个地址都能用。

| 浏览器地址 | 打开的内容 |
| --- | --- |
| [http://127.0.0.1:8081/](http://127.0.0.1:8081/) | 默认首页，平时记这个就够了 |
| [http://127.0.0.1:8081/index.html](http://127.0.0.1:8081/index.html) | 直接指定同一个 HTML 文件 |

打开 [application.yml](../../../../sky-server/src/main/resources/application.yml) 看最上面的 `server` 配置。`127.0.0.1` 表示本机，`8081` 是 Java 接收网页请求的端口。小皮的 `3306` 留给 Java 连接 MySQL。

## 3　如果打不开

- **地址栏以 `file:///` 开头**　你打开了硬盘上的文件。按 **Ctrl + L**，换成上面的网页地址。这样页面里的登录按钮才能把请求发给这个 Java 后端。
- **浏览器提示拒绝连接**　回到 IDEA 看运行窗口。若项目已停止，启动一次 `SkyApplication`，等控制台出现 `Started SkyApplication` 再刷新。
- **IDEA 提示 `Port 8081 is already in use`**　先打开上面的首页。如果已经看到「账号注册与登录」，就用正在运行的这一份，不用重复启动。

想知道点击按钮后发生了什么，可以接着看 [从点击按钮到操作 MySQL](02_从点击按钮到操作MySQL_接口是怎么连到数据库的.md)。
