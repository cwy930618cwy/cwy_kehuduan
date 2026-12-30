# login-demo.ps1 怎样启动完成版？

[回到小明登录案例](00_先跑通一次登录.md) · [查看完成版源码](../../../../login-demo.ps1)

[login-demo.cmd](login-demo.cmd.md) 调用这份脚本。小皮负责启动 MySQL，脚本只使用已经存在的库和表。

1. 读取环境变量 `CWY_XIAOPI_PASSWORD`。如果没有，就从 `%USERPROFILE%\.cwy-kehuduan\xiaopi\connection.properties` 取同名配置。密码留在本机。
2. 用小皮的 `mysql.exe` 以 `chenweiyu` 连接 `127.0.0.1:3306/cwy_mysql`，执行下面的查询。输出中 `user_count` 是 `0` 也表示查询成功。

```sql
SELECT DATABASE() AS db_name, @@port AS db_port, COUNT(*) AS user_count FROM cwy_mysql.user;
```

3. 加 `-DatabaseOnly` 就到此为止。单独使用 `-Users` 时，查询换成用户编号、账号、注册时间三列。
4. 默认继续用本地 Maven 缓存编译三个模块，加上 MySQL 驱动并启动 `com.sky.SkyApplication`。Java 按 [application.yml](sky-server/src/main/resources/application.yml.md) 建立自己的连接。启动步骤不会执行建库、建表或注册操作。
5. `-StopDemo` 会核对端口、项目路径、主类和脚本标记，仅停止本脚本启动的后端。MySQL 继续由小皮管理。

本机的客户端在 `D:\phpstudy_pro\Extensions\MySQL8.0.12\bin`。如果换了安装位置，可以用 `-MySqlHome` 指定包含 `bin` 的 MySQL 目录。
