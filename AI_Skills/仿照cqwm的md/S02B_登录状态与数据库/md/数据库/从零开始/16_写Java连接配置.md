# 16　给完成版写 xiaopi.yml

[独立安装目录](00_从一台空白电脑开始.md) · [上一课](15_Java项目的准备.md) · [逐步讲解](../小皮从零开始/08_让Java连接小皮.md)

小皮和独立安装两种方式在这里汇合。完成版打开根目录的 **sky-server → src → main → resources**，右击 **新建 → 文件**，输入 `xiaopi.yml`。如果第 08 课已经写过，沿用同一份文件。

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
  datasource:
    # 依次写主机、MySQL 端口、库名、字符编码和时区。
    url: "jdbc:mysql://127.0.0.1:3306/cwy_mysql?characterEncoding=UTF-8&serverTimezone=Asia/Shanghai"
    # 这里对应小皮的「用户」列。
    username: chenweiyu
    # 保留这一行原样，实际密码由下一课的运行配置提供。
    password: ${CWY_XIAOPI_PASSWORD}

# 复用完成版的 SQL 和字段映射。
mybatis:
  mapper-locations: classpath:mapper/*.xml
  configuration:
    # 把数据库的 create_time 对应到 Java 的 createTime。
    map-underscore-to-camel-case: true
```

本机小皮用 `127.0.0.1:3306`、库 `cwy_mysql`、用户 `chenweiyu`。如果在独立安装时选择了别的 MySQL 端口，仅调整 URL 中的 `3306`。网页端口保持 `8081`。

数据库密码留给运行配置的 `CWY_XIAOPI_PASSWORD`。下一课通过 `SPRING_CONFIG_NAME=xiaopi` 指定读取这份文件。保留 [原来的 application.yml](../../../../../../sky-server/src/main/resources/application.yml)，这份小皮配置独立使用。

[下一步 · 用自己的库注册登录](17_用自己的库注册登录.md)
