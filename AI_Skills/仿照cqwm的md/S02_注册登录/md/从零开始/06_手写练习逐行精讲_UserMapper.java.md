# S02 · 06　账号保存在哪里，怎样按名字查找？

[课程目录](../00_账号密码注册登录.md) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/mapper/UserMapper.java) · [文件说明](../sky-server/src/main/java/com/sky/mapper/UserMapper.java.md)

假设小明注册了账号 `xiaoming`。程序需要保存一对数据，左边用来找人，右边供登录时核对。

| 键 | 值 |
| --- | --- |
| `xiaoming` | 注册时生成的密码摘要 |
| `xiaohong` | 另一个账号的密码摘要 |

Java 自带的 `Properties` 可以保存这种字符串键值对。把读写集中在这一个类里，业务层只用知道“按账号查”和“保存新用户”这两个操作。

## 在 IDEA 里写在哪里

沿用 S01 的手写项目 `AI_Skills/学习仿照cqwm项目`，本课新建 `sky-server/src/main/java/com/sky/mapper/UserMapper.java`。

1. 在手写项目里展开 `sky-server → src → main → java`。缺少目录时，先在模块下按层级新建目录 `src/main/java`。
2. 右击 `java`，选择 **新建 → 包**，输入 `com.sky.mapper`。已有这个包时直接打开。
3. 右击 `com.sky.mapper`，选择 **新建 → Java 类**，输入 `UserMapper`，类型选 **类（Class）**。IDEA 自动生成的 `package` 和类声明各保留一份。

## 这个文件的完整写法

```java
// mapper 包负责保存和查找数据。
package com.sky.mapper;

// 用 User 表示一条账号记录。
import com.sky.entity.User;
// 把这个类交给 Spring 创建，供业务层使用。
import org.springframework.stereotype.Repository;

// 读写本地文件失败时，把异常交给调用方。
import java.io.IOException;
// 用输入流读取账号文件。
import java.io.InputStream;
// 用输出流追加一条新记录。
import java.io.OutputStream;
// 提供创建目录、打开文件等操作。
import java.nio.file.Files;
// 用 Path 表示文件位置。
import java.nio.file.Path;
// 根据用户主目录和固定文件名拼出路径。
import java.nio.file.Paths;
// 文件不存在时创建，已有文件只在末尾追加。
import java.nio.file.StandardOpenOption;
// 用键值对保存账号和密码摘要。
import java.util.Properties;

// S02 用本地文件演示数据访问。Spring 默认只创建一个 UserMapper。
@Repository
public class UserMapper {

    // 文件放在当前系统用户的主目录下，重启程序仍能读到。
    private final Path file = Paths.get(System.getProperty("user.home"), ".cwy-kehuduan", "s02-users.properties");

    // 登录和注册都按账号查询。查不到返回 null，读取失败抛出 IOException。
    public synchronized User getByUsername(String username) throws IOException {
        // 第一次注册之前还没有文件。
        if (Files.notExists(file)) {
            return null;
        }

        // 临时保存从文件读取的所有账号记录。
        Properties users = new Properties();
        // 从文件加载键值对，离开大括号时自动关闭输入流。
        try (InputStream input = Files.newInputStream(file)) {
            users.load(input);
        }

        // 用账号取出注册时保存的摘要，键不存在时得到 null。
        String passwordHash = users.getProperty(username);
        return passwordHash == null ? null : new User(username, passwordHash);
    }

    // 注册时传入新用户。重名返回 false，写入成功返回 true，读写失败抛出 IOException。
    public synchronized boolean insert(User user) throws IOException {
        // 检查和写入放在同一个同步方法里，避免同一进程重复注册。
        if (getByUsername(user.getUsername()) != null) {
            return false;
        }

        // 本次只追加一个账号，已有账号保持原样。
        Properties record = new Properties();
        record.setProperty(user.getUsername(), user.getPasswordHash());
        // 第一次保存时创建文件所在目录。
        Files.createDirectories(file.getParent());
        // 追加写入新记录，离开大括号时自动关闭输出流。
        try (OutputStream output = Files.newOutputStream(file, StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            record.store(output, null);
        }
        return true;
    }
}
```

## 逐行读懂

行号从上面文件最上面的包说明注释开始，空行也计入。IDEA 折叠了导入语句时，点 `import` 旁的省略号即可展开。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～24 | `package` 和 `import` | `User` 表示记录，`@Repository` 交给 Spring 管理。`java.io` 和 `java.nio.file` 负责文件操作，`Properties` 处理键值对。 |
| 26～28 | `@Repository` | 启动类从 `com.sky` 向下扫描，发现这个数据访问类，创建好对象供业务层注入。 |
| 30～31 | `Path file` | `user.home` 是 Java 取得的当前用户主目录。`Paths.get` 拼出固定目录和文件名。账号本身只当键，不用来拼路径。 |
| 33～34 | `getByUsername(String username)` | 调用方传账号。返回类型 `User` 表示找到后给出一条记录。`throws IOException` 说明文件读取出错时交给上层处理。 |
| 35～38 | `Files.notExists(file)` | 第一次运行时还没有账号文件，此时返回 `null`，表示没找到账号。 |
| 40～45 | `new Properties()`、`load` | 先准备一份空的键值表，再用输入流把文件内容装进表。`try (...)` 结束后自动关闭流。 |
| 47～50 | `getProperty`、`? :` | 用传进来的账号取值。问号前是判断，成立返回 `null`，否则把账号和取出的摘要装进 `User`。 |
| 52～57 | `insert(User user)` | 传入一条新记录，先调用刚写好的查询方法。只要已存在就返回 `false`，下面的保存代码不再执行。 |
| 59～63 | `setProperty` | 创建只包含新账号的键值表，再创建文件所在目录。`file.getParent()` 就是 `.cwy-kehuduan` 这个目录。 |
| 64～67 | `CREATE`、`APPEND`、`store` | 第一次写时创建文件，之后在文件末尾追加本次记录。`store` 的第二个参数用于附加注释，这里传 `null`。 |
| 68～70 | `return true` | 新记录已经写入并且输出流已关闭，告诉调用方注册成功。 |

### 为什么两个方法都有 synchronized？

假设两次注册几乎同时到达。Spring 默认只创建一个 `UserMapper` 对象，两个同步方法会使用这个对象的同一把锁。第一个请求从查重到写完都占用这把锁，第二个请求要等它结束后再查。一个线程在 `insert` 里调用自己的 `getByUsername` 时可以再次进入。

这适合本机只开一份后端、只有少量练习账号的场景。每次查找都会读取文件，不能靠这把锁协调多份独立运行的程序。

---

[上一课 · 密码处理工具从哪里来？](05_手写练习逐行精讲_sky-server.pom.xml.md) · **[下一课 · 控制器怎么知道业务层提供哪些方法？](07_手写练习逐行精讲_UserService.java.md)**
