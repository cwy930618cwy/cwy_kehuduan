# S02B · 05　写数据库连接地址，告诉 Java 去哪里查

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/resources/application.yml) · [小皮版完整配置](../数据库/小皮从零开始/08_让Java连接小皮.md) · [文件说明](../sky-server/src/main/resources/application.yml.md)

**这一课把 IDEA 右侧的数据源换成 Java 能读懂的 YAML。** 连接目标与 `mysql练习` 相同。网页上的小明账号稍后才会用到。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\resources\application.yml
```

1. 找到第 04 课最后一行 `same-site: strict`，在末尾按两次 Enter。
2. 把光标退回第 1 列，`spring:` 和 `server:` 对齐。若以前写过旧的 `spring:` 段，用下方这段替换，无需再建一个同名段。
3. `datasource:` 前面两个空格，三项设置前面各四个空格。URL 一行写完。

## 在 server 段下面新增 spring 段

```yaml
spring:
  datasource:
    # 依次写主机、MySQL 端口、库名、字符编码和时区。
    url: "jdbc:mysql://127.0.0.1:3306/cwy_mysql?characterEncoding=UTF-8&serverTimezone=Asia/Shanghai"
    # 这里对应小皮的「用户」列。
    username: chenweiyu
    # 保留这一行原样，实际密码由本机运行配置的同名环境变量提供。
    password: ${CWY_XIAOPI_PASSWORD}
```

## 逐行读懂

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1 | `spring:` | 从行首开始，这是 Spring Boot 的配置组。 |
| 2 | `datasource:` | 数据源负责把连接提供给后面执行 SQL 的代码。 |
| 3～4 | `url:` | 指明 MySQL 的主机、端口和库名。最后两项是编码和时区。 |
| 5～6 | `username: chenweiyu` | 对应小皮「用户」一栏。IDEA 里连接的显示名 `mysql练习` 不用写进来。 |
| 7～8 | `password: ${CWY_XIAOPI_PASSWORD}` | 美元符和花括号照写。这个位置只保留变量名。 |

### 把这一长串地址分开

| 写下的片段 | 说的是谁 |
| --- | --- |
| `jdbc:mysql://` | 第 02 课引入的 MySQL 驱动认识的连接格式 |
| `127.0.0.1:3306` | 这台电脑上的练习数据库。8081 是浏览器访问后端的端口 |
| `/cwy_mysql` | 库名，里面放第 03 课的 user 表 |
| `?characterEncoding=UTF-8` | 连接使用的字符编码 |
| `&serverTimezone=Asia/Shanghai` | 驱动使用的时区 |

密码由本机环境变量 `CWY_XIAOPI_PASSWORD` 提供，与 IDEA 右侧连接 `chenweiyu` 的密码相同。手写练习只写以上内容。完成版的 [配置示例](../数据库/小皮从零开始/08_让Java连接小皮.md) 用相同的数据库参数，文件名为 `xiaopi.yml`。

---

[上一课 · 把网页端口改成 8081，接着写会话配置](04_手写练习逐行精讲_application.yml_会话.md) · **[下一课 · 让 MyBatis 找到 XML，认出下划线字段](06_手写练习逐行精讲_application.yml_映射文件.md)**
