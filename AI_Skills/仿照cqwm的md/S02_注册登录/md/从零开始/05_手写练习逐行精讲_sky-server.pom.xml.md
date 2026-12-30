# S02 · 05　密码处理工具从哪里来？

[课程目录](../00_账号密码注册登录.md) · [完成版源码](../../../../../sky-server/pom.xml) · [文件说明](../sky-server/pom.xml.md)

注册时用 `encode` 得到可以保存的字符串，登录时用 `matches` 判断输入是否匹配。这两个方法由 Spring Security 的密码处理库提供。第 08 课的业务实现要调用它们，所以这次只动 `sky-server/pom.xml`。

## 在 IDEA 里写在哪里

沿用 S01 的手写项目 `AI_Skills/学习仿照cqwm项目`，本课修改 `sky-server/pom.xml`。

1. 在手写项目里展开 `sky-server`，打开它自己的 `pom.xml`。
2. 在 `<dependencies>` 里找到 `spring-boot-starter-web`，移到它对应的 `</dependency>` 之后。
3. 在下一段 Lombok 依赖前插入下方 6 行。保留文件里原有的其他内容。

## 只追加下面这一段

```xml
        <!-- 本地账号注册和登录用密码编码器，使用本机 Maven 仓库已有的版本。 -->
        <dependency>
            <groupId>org.springframework.security</groupId>
            <artifactId>spring-security-crypto</artifactId>
            <version>5.5.8</version>
        </dependency>
```

## 逐行读懂

行号从上面新增片段的第一行开始，空行也计入。IDEA 折叠了导入语句时，点 `import` 旁的省略号即可展开。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1 | `<!-- ... -->` | 写给人看的说明，说明这个依赖用在哪里。 |
| 2 | `<dependency>` | 开始声明一个需要实际引入的库，和 Web 启动器的 `dependency` 平级。 |
| 3 | `org.springframework.security` | 这组库的 Maven 组名。 |
| 4 | `spring-security-crypto` | 指定包含 `Pbkdf2PasswordEncoder` 的库。注册和登录的路径仍由第 09 课的控制器提供。 |
| 5 | `5.5.8` | 本机 Maven 仓库里已有这个版本，因此这里显式指定。这个版本号和 JDK 17、Spring Boot 2.7.3 各自独立。 |
| 6 | `</dependency>` | 结束这一个依赖。后面的 Lombok、Redis 等内容保持原样。 |

### 为什么加在这里？

`sky-pojo` 只声明字段，`sky-common` 只包装结果。真正执行 `passwordEncoder.encode(...)` 的文件在 `sky-server`。这个模块需要把库放入自己的编译和运行类路径。

S01 里父 POM 的 `dependencyManagement` 用来约定版本。这里在子模块的 `dependencies` 中直接声明使用。写完可点 IDEA 的“加载 Maven 更改”，让编辑器认识新引入的类。

---

[上一课 · 注册和登录怎样共用一份返回格式？](04_手写练习逐行精讲_Result.java.md) · **[下一课 · 账号保存在哪里，怎样按名字查找？](06_手写练习逐行精讲_UserMapper.java.md)**
