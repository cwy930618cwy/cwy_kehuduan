# S02B · 01　在 sky-server 里加上 MyBatis

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/pom.xml) · [完成版源码](../../../../../sky-server/pom.xml) · [文件说明](../sky-server/pom.xml.md)

上次你把账号保存进了 `s02-users.properties`。接下来要把这部分改成 MySQL。**今天第一步只在原来的 pom 里插入 6 行。** 先让后面准备写的 `@Mapper` 有出处。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\pom.xml
```

1. 按 **Alt + 1**，展开 `AI_Skills → 学习仿照cqwm项目 → sky-server`，打开里面的 `pom.xml`。根目录和 sky-pojo 的同名文件都保留原样。
2. 按 **Ctrl + F** 搜 `spring-boot-starter-web`，找到下面的 `<scope>compile</scope>`。
3. 再往下一行，找到结束这段依赖的 `</dependency>`。把光标放在这一行末尾，按 Enter。
4. 在新空行写下面的 6 行。它的下方应该还是你上节课写的 `spring-security-crypto` 那段，连同上面的中文注释一起保留。

## 只在 Web 依赖下面插入这一段

```xml
        <!-- MyBatis 负责把 Mapper 接口方法和 XML 里的 SQL 对应起来。 -->
        <dependency>
            <groupId>org.mybatis.spring.boot</groupId>
            <artifactId>mybatis-spring-boot-starter</artifactId>
            <version>2.2.0</version>
        </dependency>
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1 | `<!-- ... -->` | 这句写给你自己看，标明未来的 Java 方法要配合 XML 中的 SQL 使用。 |
| 2 | `<dependency>` | 新开一个与 Web 依赖平级的依赖块。仍在原来的 `<dependencies>` 里面。 |
| 3 | `org.mybatis.spring.boot` | 组名，指向 MyBatis 与 Spring Boot 集成的这组构件。 |
| 4 | `mybatis-spring-boot-starter` | 要引入的启动器。它把 MyBatis 和在 Spring 中使用它需要的相关库一起带进来。 |
| 5 | `2.2.0` | 本课选用的启动器版本。数字属于上面这份依赖。 |
| 6 | `</dependency>` | 到这里第一个库写完。下一份依赖要从这个结束标签之后开始。 |

### 为什么这一步先写它？

S02 的 `UserMapper` 自己用文件流读数据。接下来你会写一个只有方法声明的接口，再把 SQL 写在 XML 里。MyBatis 把这两处对应起来。

```text
原来的 spring-boot-starter-web
你刚写的 mybatis-spring-boot-starter    ← 这次只多了这里
原来的 spring-security-crypto
原来的 lombok
```

现在把光标留在新写的 `</dependency>` 后面。下一课还在这个文件里写。

---

[上一课 · S02 手写控制器](../../../S02_注册登录/md/从零开始/09_手写练习逐行精讲_UserController.java.md) · **[下一课 · 再加一段依赖，让 Java 能连接 MySQL](02_手写练习逐行精讲_sky-server.pom.xml_引入MySQL驱动.md)**
