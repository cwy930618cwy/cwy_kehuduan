# 双击 login-demo.cmd 后做了什么？

[回到小明登录案例](00_先跑通一次登录.md) · [查看完成版源码](../../../../login-demo.cmd)

先在小皮首页启动 MySQL。双击完成版根目录的 `login-demo.cmd`，Windows 会进入项目目录，调用 [login-demo.ps1](login-demo.ps1.md)。窗口出现 `Started SkyApplication` 后，打开 [登录页](http://127.0.0.1:8081/)。启动不会添加用户。

在完成版根目录打开 PowerShell，可以选择下列命令。

| 命令 | 用途 |
| --- | --- |
| `.\login-demo.cmd` | 只读检查小皮的库和表，再编译并启动完成版 |
| `.\login-demo.cmd -DatabaseOnly` | 只显示当前库名、端口和用户总数 |
| `.\login-demo.cmd -Users` | 查看用户编号、网页账号、注册时间 |
| `.\login-demo.cmd -StopDemo` | 仅停止本脚本启动的 8081 后端 |
| `.\login-demo.cmd -StopDatabase` | 提示到小皮管理 MySQL，保留服务运行 |

也可以直接 [在 IDEA 运行 SkyApplication](数据库/小皮从零开始/09_用新配置启动网页.md)。两个入口共用 `8081`，选一个启动即可。
