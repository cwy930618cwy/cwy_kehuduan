# 08　Java 怎么连接你在小皮建好的库？

[课程目录](00_从这里开始.md) · [上一课](07_打开表看数据.md)

**完成版已经配好。** 你在 IDEA 右侧查表用的是 `mysql练习`，Java 运行时用的是 `application.yml` 里的数据源。两边都指向同一张表。

```text
IDEA 右侧「mysql练习」 ── 你手动查表 ──┐
                                         ├→ 127.0.0.1:3306 → cwy_mysql → user
Java 读取 application.yml ── 注册或登录 ─┘
```

按你现在的进度，`mysql练习 → cwy_mysql → 表 → user` 已经能打开。上图的两条连接相互独立，表格里的 0 行表示还没有注册记录。

## 1　先选对项目

按 **Alt + 1** 看 IDEA 左边。打开的是 `E:\kehuduan\cwy_kehuduan`，直接展开跟 `AI_Skills` 同级的 **sky-server**。这里用已有注册登录网页的完成版，手写练习区保留原样。

```text
cwy_kehuduan
├─ AI_Skills
│  └─ 学习仿照cqwm项目       这里留给你后面自己复刻
└─ sky-server               这一次展开这里
   └─ src → main → resources
      ├─ application.yml    在这里看数据库和网页端口
      ├─ db → login.sql     刚才建表的来源
      ├─ mapper → UserMapper.xml
      ├─ static → index.html
      └─ xiaopi.yml         兼容之前的 IDEA 运行配置
```

双击 [application.yml](../../../../../../sky-server/src/main/resources/application.yml)，按 **Ctrl + F** 搜 `datasource`。文件位置如下。

```text
E:\kehuduan\cwy_kehuduan\sky-server\src\main\resources\application.yml
```

## 2　对照现有配置

下方按用途整理了同一份配置。看 `url`、`username`、`password` 就能找到 Java 的连接信息。

```yaml
# 浏览器通过本机 8081 访问登录页。
server:
  address: 127.0.0.1
  port: 8081
  servlet:
    session:
      # 连续 30 分钟没有请求，这次会话就会过期。
      timeout: 30m
      cookie:
        # 给这次练习单独取一个会话 Cookie 名。
        name: CWY_XIAOPI_SESSION
        http-only: true
        same-site: strict

# Java 使用小皮里创建的账号连接练习库。
spring:
  config:
    # 从当前 Windows 用户的个人目录读取密码。
    import: "optional:file:${user.home}/.cwy-kehuduan/xiaopi/connection.properties"
  datasource:
    # 依次写主机、MySQL 端口、库名、字符编码和时区。
    url: "jdbc:mysql://127.0.0.1:3306/cwy_mysql?characterEncoding=UTF-8&serverTimezone=Asia/Shanghai"
    # 这里对应小皮的「用户」列。
    username: chenweiyu
    # 保留占位符，实际密码留在本机。
    password: ${CWY_XIAOPI_PASSWORD}
  sql:
    init:
      # 保留你之前手动建好的表和数据。
      mode: never

# 复用完成版的 SQL 和字段映射。
mybatis:
  mapper-locations: classpath:mapper/*.xml
  configuration:
    # 把数据库的 create_time 对应到 Java 的 createTime。
    map-underscore-to-camel-case: true
```

## 3　这几行和刚才的操作怎么对应？

| 文件里写的内容 | 对应的操作 |
| --- | --- |
| `server.port` 写 `8081` | 下一课浏览器地址里的端口 |
| `url` 里的 `127.0.0.1:3306` | 第 04 课 IDEA 填的主机和端口 |
| `url` 里的 `/cwy_mysql` | 第 02 课在小皮新建的库，决定 Mapper 会读哪个库里的 `user` |
| `username` 写 `chenweiyu` | 对应小皮的「用户」列。连接地址里保留库名 `cwy_mysql` |
| `${CWY_XIAOPI_PASSWORD}` | 读取同名环境变量，未设置时用上面导入的个人配置文件 |
| `spring.sql.init.mode` 写 `never` | Spring Boot 启动时不执行初始化 SQL |
| `mapper-locations` | 指向 [UserMapper.xml](../../../../../../sky-server/src/main/resources/mapper/UserMapper.xml) 等文件，注册和登录的 SQL 在里面 |

如果以前给 IDEA 设置过 `SPRING_CONFIG_NAME=xiaopi`，[xiaopi.yml](../../sky-server/src/main/resources/xiaopi.yml.md) 会导入这份配置。两个入口都使用你已建好的 `cwy_mysql.user`。

---

**[下一步 · 09　在 IDEA 启动登录页](09_用新配置启动网页.md)**
