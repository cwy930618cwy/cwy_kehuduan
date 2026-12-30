# 04　新建 MySQL 连接，填写地址、端口和库名

[数据库目录](00_打开数据库从这里开始.md) · [上一课](03_在IDEA打开数据库面板.md)

**数据源就是 IDEA 保存的一份连接信息。** MySQL 里已经有了练习库，这一步只是告诉 IDEA 到哪里找它。

## 第一步　点数据库面板左上角的加号

1. 在标题为 **数据库 / Database** 的面板里点 **＋**。
2. 选 **数据源 / Data Source**。
3. 在数据库类型里选 **MySQL**。即使看见其他 MySQL 连接，也可以为这个练习单独取一个名字。
4. 在弹出的 **数据源和驱动程序 / Data Sources and Drivers** 窗口中，选中左边刚添加的 MySQL 连接，右边点 **常规 / General**。

## 第二步　逐格填写

| 窗口里的字段 | 你填什么 | 这格代表什么 |
| --- | --- | --- |
| 名称 Name | `mysql练习` | 给自己认的名字，可以改 |
| 主机 Host | `127.0.0.1` | 当前电脑 |
| 端口 Port | **`3306`** | 保持 MySQL 端口 3306 |
| 身份验证 Authentication | 用户和密码 / User & Password | 使用小皮创建的数据库账号 |
| 用户 User | `chenweiyu` | Java 后端使用的 MySQL 账号 |
| 密码 Password | 暂时留空 | 下一课只从本机取 |
| 数据库 Database | `cwy_mysql` | 保存用户表的库名 |

## 第三步　只看一眼 URL

按上面的字段填写后，IDEA 通常会生成类似的地址。已经自动生成就不用再手输。

```text
jdbc:mysql://127.0.0.1:3306/cwy_mysql
```

- `8081` 用来打开网页。这里填 `3306`，只填数字。
- `cwy_mysql` 是数据库，`user` 是这个库里的表。不要在 Database 一格填 `user`。
- `xiaoming` 是网页里的登录账号。IDEA 连接数据库使用 `chenweiyu`。

先保留这个窗口，下一课回来填密码。字段位置可对照 [JetBrains 的 MySQL 连接说明](https://www.jetbrains.com/help/idea/mysql.html)。

---

**[下一步 · 使用 chenweiyu 的数据库密码，填到 IDEA 里](05_找到数据库密码.md)**
