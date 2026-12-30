# S02 · 03　UserLoginDTO、User、UserLoginVO 有什么区别？代码怎么把它们连起来？

[回到课程目录](../00_账号密码注册登录.md) · [第 03 课 UserLoginVO](../从零开始/03_手写练习逐行精讲_UserLoginVO.java.md) · [下一课 Result](../从零开始/04_手写练习逐行精讲_Result.java.md)

**先看真正把两个对象连起来的那一行。** 在完成版 [UserController.java 第 73 行](../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java)，登录成功后执行了下面的代码。

```java
// 从查到的用户记录里取出账号，用这个账号创建返回对象。
UserLoginVO userLoginVO = new UserLoginVO(user.getUsername());
```

从右往左读，假设登录的是小明。

1. `user.getUsername()` 从 `User` 对象里读出字符串 `"xiaoming"`。
2. `new UserLoginVO("xiaoming")` 用这个字符串创建一个新对象。它只有账号这一个字段。
3. `UserLoginVO userLoginVO = ...` 用变量 `userLoginVO` 记住这个新对象，下一行就能把它交给 `Result.success(...)`。

**两个类里都写了 `username`，不会让它们自动同步。** 上面的代码明确选择了要传的值。密码摘要没有被传给 VO，因此也不会出现在这个 VO 的 JSON 里。

## 一、你写的三个文件各管哪一段？

在手写工程里打开 `sky-pojo/src/main/java/com/sky`。`dto`、`entity` 和 `vo` 是三个包，方便按用途查找类。点击下表的类名可以直接打开你写的文件。

| 类 | 它回答什么问题 | 对象里装了什么 | 谁创建它 |
| --- | --- | --- | --- |
| [UserLoginDTO](../../../../学习仿照cqwm项目/sky-pojo/src/main/java/com/sky/dto/UserLoginDTO.java) | 用户这次提交了什么？ | `username`、`password` | Spring MVC 处理请求时，交给 Jackson 根据 JSON 创建并填值。 |
| [User](../../../../学习仿照cqwm项目/sky-pojo/src/main/java/com/sky/entity/User.java) | 这个账号保存了什么？ | `username`、`passwordHash` | 注册时由 `UserServiceImpl` 创建。登录时由 `UserMapper` 根据已有记录重新创建。 |
| [UserLoginVO](../../../../学习仿照cqwm项目/sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java) | 登录成功后，客户端可以看到什么？ | `username` | `UserController` 在登录成功后调用 `new UserLoginVO(...)` 创建。 |

- **DTO** 是 Data Transfer Object，数据传输对象。本课用它接收请求。
- **Entity** 是实体。本课的实体类就叫 `User`，表示一条账号记录。这里用普通 Java 类表示数据，不依赖数据库。
- **VO** 在这个项目中指 View Object，展示对象。本课用它限定登录成功后返回的内容。

你现在写完的是这三种对象的定义。**它们之间没有继承关系，也没有互相调用。** 三个文件里看不到串起流程的代码很正常。手写版的 `sky-server` 目前只有启动类，下面我们借完成版预习后面几课会写的代码。代码块是分散在不同文件里的片段，读懂即可。

## 二、先看两张图。注册一次，再登录一次

### 注册时，创建并保存一条记录

```text
客户端第一次发请求                 POST /user/user/register
        ↓ JSON
UserLoginDTO                       username = "xiaoming"，password = 本次输入
        ↓ 业务层读取两个字段，再用 encode 处理密码
new User(username, passwordHash)    username = "xiaoming"，passwordHash = 生成的摘要
        ↓ UserMapper.insert(user)
本机文件                            键为账号，值为密码摘要
        ↓ 保存成功
Result.success()                   返回成功，data 为 null
```

**注册成功这条路没有创建 `UserLoginVO`。** 客户端此时只需要知道注册有没有成功。

### 登录时，把本次输入和以前的记录放在一起比对

```text
客户端再次发请求                   本机账号文件
POST /user/user/login              注册时写入的账号和密码摘要
        ↓                                  ↓ 按账号查询
新的 UserLoginDTO                  重新创建的 User
本次输入的 password                 保存的 passwordHash
        └──────────────┬───────────────────┘
                       ↓ matches(本次输入, 已存摘要)
                    是否匹配？
              ┌────────┴────────┐
             失败              成功
              ↓                 ↓
         返回错误提示     从 User 取出 username
                                ↓
                         new UserLoginVO(...)
                                ↓
                         Result.success(VO)
                                ↓
                         客户端收到 JSON
```

这里有两份独立的数据。登录 DTO 保存的是**这次输入**，用户记录保存的是**注册时的处理结果**。正因为两份数据分开，业务层才能判断这次密码输得对不对。跨越两次请求留下来的是文件里的账号和摘要，注册时那个 Java 对象无需一直留在内存中。

## 三、谁把客户端发来的 JSON 放进 DTO？

假设客户端发送下面这段练习数据。注册和登录的请求体格式相同，路径不同。

```json
{
  "username": "xiaoming",
  "password": "lesson-demo"
}
```

打开完成版 [UserController.java 第 34～56 行](../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java)。读登录入口时先认出这四处。

| 实际代码 | 作用 |
| --- | --- |
| `@RestController` | Spring MVC 把这个类当作请求入口来处理，方法返回值会被写入响应体。 |
| `@RequestMapping("/user/user")` | 类里两个接口共用的路径。 |
| `@PostMapping("/login")` | 这个方法接收 POST 请求，合起来就是 `/user/user/login`。 |
| `@RequestBody UserLoginDTO userLoginDTO` | 从请求体读数据，目标类型是 `UserLoginDTO`，方法里用变量名 `userLoginDTO` 取到它。 |

**Spring MVC** 负责选择控制器方法，并根据参数类型选择合适的消息转换器。收到 `application/json` 请求时，本项目使用的 `MappingJackson2HttpMessageConverter` 通过 Jackson 的 `ObjectMapper` 把 JSON 读成 Java 对象。这个过程叫反序列化。见 [Spring MVC 的 @RequestBody 说明](https://docs.spring.io/spring-framework/docs/5.3.22/reference/html/web.html#mvc-ann-requestbody) 和 [Jackson 消息转换器说明](https://docs.spring.io/spring-framework/docs/5.3.22/javadoc-api/org/springframework/http/converter/json/MappingJackson2HttpMessageConverter.html)。

把这次填值的效果翻译成普通 Java，大致相当于下面三行。它们是帮助理解的示意，控制器源码里只需要声明上面的参数。

```java
// 创建一份空的请求对象。
UserLoginDTO userLoginDTO = new UserLoginDTO();

// 根据 JSON 的 username 属性填写账号。
userLoginDTO.setUsername("xiaoming");

// 根据 JSON 的 password 属性填写本次输入的密码。
userLoginDTO.setPassword("lesson-demo");
```

这里有两个不同的动作。**Lombok 生成 `setUsername` 方法，Jackson 在处理这次请求时使用它填值。** 在这个 DTO 的默认配置下，JSON 属性 `username` 对应 Java 的 `setUsername(...)`。这个对应关系只解释了 JSON 怎么进入 DTO，后面从 DTO 到用户记录还得看业务代码。

## 四、注册时，谁把 DTO 里的值交给 User？

### 第一步　控制器把 DTO 传给业务层

[UserController.register 第 48 行](../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java) 调用了 `userService.register(userLoginDTO)`。对照 [UserService 接口第 15 行](../../../../../sky-server/src/main/java/com/sky/service/UserService.java) 看它接收的参数。

```java
// 控制器传入本次请求对象，业务层返回是否保存成功。文件读写失败会抛出 IOException。
boolean register(UserLoginDTO userLoginDTO) throws IOException;
```

第一个 `UserLoginDTO` 是类型，第二个 `userLoginDTO` 是参数名。Java 把指向同一个对象的引用值传进方法。控制器和业务方法都能读到刚才那份 DTO，方法参数也可以换一个名字。

### 第二步　业务层取出输入，创建一条用户记录

[UserServiceImpl.register 第 41～46 行](../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) 里的四行代码最关键。

```java
// ① 从 DTO 读账号，去掉首尾普通空格。
String username = userLoginDTO.getUsername().trim();

// ② 从 DTO 读本次输入的密码，交给编码器生成带盐的密码摘要。
String passwordHash = passwordEncoder.encode(userLoginDTO.getPassword());

// ③ 把两个处理后的值传给 User 的构造方法，创建新对象。
User user = new User(username, passwordHash);

// ④ 把这个新对象传给 Mapper，返回保存结果。
return userMapper.insert(user);
```

先看第 ③ 行。你在 `User.java` 上写的 `@AllArgsConstructor`，让 Lombok 根据字段声明顺序生成了相当于下面的构造方法。

```java
// 示意写法，按顺序接收账号和密码摘要，分别保存到新对象的两个字段。
public User(String username, String passwordHash) {
    this.username = username;
    this.passwordHash = passwordHash;
}
```

| 传给构造方法的值 | 传到哪个字段 | 为什么放这里 |
| --- | --- | --- |
| 第一个参数 `username` | `this.username` | 来自 DTO 里填写的账号，经过 `trim()` 处理。 |
| 第二个参数 `passwordHash` | `this.passwordHash` | 来自密码编码器的输出，用来核对以后的登录请求。 |

这也解释了 DTO 的字段叫 `password`，实体里的字段却叫 `passwordHash`。这两个值通过 `encode(...)` 关联起来。构造方法按参数位置接收结果，两个参数恰好都是 `String`，写反了也可能通过编译。

### 第三步　Mapper 把 User 的两个字段写进文件

在 [UserMapper.insert 第 53～69 行](../../../../../sky-server/src/main/java/com/sky/mapper/UserMapper.java)，代码先按账号查重。允许保存时，下面几行把 Java 对象里的值写成一个键值对。

```java
// 准备一份只装新记录的键值表。
Properties record = new Properties();

// 用账号作键，把摘要作为对应的值。
record.setProperty(user.getUsername(), user.getPasswordHash());

// 输出流 output 打开后，将这份键值表写入文件。
record.store(output, null);
```

这里摘出了保存部分，省略了目录创建和打开文件的代码。`Properties` 是 JDK 自带的类。文件位于 `%USERPROFILE%\.cwy-kehuduan\s02-users.properties`。真正写入的是账号和摘要这两个字符串。

## 五、登录时，User 从哪里来？为什么还要另建 VO？

### 第一步　控制器把这次的 DTO 交出去，等业务层返回 User

[UserController.login 第 62 行](../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java) 写的是下面这句。

```java
// 传进去的是本次的请求对象，接回来的是匹配成功的用户记录。登录失败时接到 null。
User user = userService.login(userLoginDTO);
```

这里的 `=` 很容易看错。右边要先执行 `login(...)`。它的返回值类型是 `User`，所以左边写 `User user`。这个方法可以接收一种类型、返回另一种类型。两种类型无需继承对方。

### 第二步　拿 DTO 中的账号去查以前存好的记录

[UserServiceImpl.login 第 53 行](../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) 先取出账号，交给 Mapper。

```java
// 从这次请求里读取账号，用处理过的账号查询原来的记录。
User user = userMapper.getByUsername(userLoginDTO.getUsername().trim());
```

假设读到 `"xiaoming"`，就相当于调用 `userMapper.getByUsername("xiaoming")`。在 [UserMapper.getByUsername 第 34～49 行](../../../../../sky-server/src/main/java/com/sky/mapper/UserMapper.java)，`users.load(input)` 先把文件里的键值对读出来，随后执行这两行。

```java
// 用账号作键，读取注册时保存的摘要。
String passwordHash = users.getProperty(username);

// 找不到就返回 null，找到就用账号和已存摘要重新创建一个 User。
return passwordHash == null ? null : new User(username, passwordHash);
```

上面的 `? :` 表示二选一。若 `passwordHash == null` 成立，就返回问号后的 `null`。否则返回冒号后的 `new User(...)`。

**对照两次 `new User(...)`**。注册时第二个参数来自 `encode`，登录时第二个参数来自文件。即使用户这次输错密码，文件里保存的摘要仍保持原样。

### 第三步　把两份数据拿到一起比对

回到 [UserServiceImpl.login 第 55～58 行](../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java)。

```java
// 用户不存在，或本次输入与已存摘要不匹配，就告诉控制器登录失败。
if (user == null || !passwordEncoder.matches(userLoginDTO.getPassword(), user.getPasswordHash())) {
    return null;
}
// 匹配成功，把 Mapper 查到的用户对象返回给控制器。
return user;
```

把 `matches` 的两个参数单独看，三个类之间的配合就很清楚了。

| 代码 | 从哪个对象来 | 值从哪里来 |
| --- | --- | --- |
| `userLoginDTO.getPassword()` | DTO | 本次登录时用户输入的密码 |
| `user.getPasswordHash()` | User | 注册时保存的密码摘要 |

`||` 表示“或者”。如果没查到用户，左边已经成立，Java 就跳过右边的调用。查到用户后才执行 `matches`。前面的 `!` 表示取反，所以不匹配时也会返回 `null`。

### 第四步　控制器创建 VO，只传需要展示的字段

继续读 [UserController.login 第 63～74 行](../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java)。登录失败时方法提前返回，下面的 VO 不会创建。成功时，控制器先在会话中记住账号，再组装响应。

```java
// 从已确认的用户对象读取账号，用一个参数构造 VO。
UserLoginVO userLoginVO = new UserLoginVO(user.getUsername());

// 交给统一结果类，作为 data 返回。
return Result.success(userLoginVO);
```

为什么这里只传一个值？打开 [UserLoginVO.java](../../../../学习仿照cqwm项目/sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java)。它只声明了 `username`，所以 `@AllArgsConstructor` 为它生成的构造方法只有一个参数。

```java
// 示意写法。调用方只传来账号，VO 只保存这个账号。
public UserLoginVO(String username) {
    this.username = username;
}
```

`User` 和 `UserLoginVO` 是两个对象。这里把账号这个值交给了新对象。VO 既没有 `passwordHash` 字段，也没有保存整个 `User` 对象。

### 第五步　VO 怎样变成客户端看到的 JSON？

在 [Result.java 第 31～36 行](../../../../../sky-common/src/main/java/com/sky/result/Result.java)，`Result.success(userLoginVO)` 调用了下面这个有参数的静态方法。

```java
// 调用者传来需要返回的数据，方法把它放到成功结果的 data 字段里。
public static <T> Result<T> success(T object) {
    // 先得到一个 code 为 1 的新结果。
    Result<T> result = success();
    // 这次 object 指向刚刚创建的 UserLoginVO。
    result.data = object;
    return result;
}
```

这次调用中，`T` 代表 `UserLoginVO`。`result.data = object` 把同一个 VO 交给了 `data` 字段。Spring MVC 处理 `@RestController` 的返回值时，再通过 Jackson 把 Java 对象写成 JSON，这个方向叫序列化。见 [Spring MVC 对响应体的说明](https://docs.spring.io/spring-framework/docs/5.3.22/reference/html/web.html#mvc-ann-responsebody)。

```json
{
  "code": 1,
  "msg": null,
  "data": {
    "username": "xiaoming"
  }
}
```

外层的 `code`、`msg`、`data` 来自 `Result`，内层的 `username` 来自 `UserLoginVO`。这里也能看出下一课为什么要写 `Result.java`。

## 六、哪些事情是框架做的，哪些是项目代码写的？

### 为什么 sky-server 能使用 sky-pojo 的类？

打开[手写工程的 sky-server/pom.xml](../../../../学习仿照cqwm项目/sky-server/pom.xml)。你在 S01 已经写过这一段。

```xml
<!-- 服务模块需要使用 sky-pojo 中定义的数据类。 -->
<dependency>
    <groupId>com.sky</groupId>
    <artifactId>sky-pojo</artifactId>
    <version>1.0-SNAPSHOT</version>
</dependency>
```

有了这个模块依赖，`sky-server` 就可以使用 `sky-pojo` 公开的类。然后在 Java 文件里用 `import com.sky.dto.UserLoginDTO;` 等语句引入类名。**知道类在哪里**由依赖和包名解决，**给哪个字段传什么值**由上面的 Java 代码决定。

### 控制器里没有 new UserServiceImpl，为什么能调用它？

[启动类 SkyApplication](../../../../../sky-server/src/main/java/com/sky/SkyApplication.java) 在 `com.sky` 包下。Spring Boot 启动时扫描这个包和下级包，能找到下面几个组件。

| 谁 | 代码标识 | 做什么 |
| --- | --- | --- |
| [UserController](../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java) | `@RestController` | 接收 HTTP 请求，调用业务方法，组织返回值。 |
| [UserServiceImpl](../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) | `@Service`、`implements UserService` | 实现 [UserService 接口](../../../../../sky-server/src/main/java/com/sky/service/UserService.java) 约定的注册、登录方法。 |
| [UserMapper](../../../../../sky-server/src/main/java/com/sky/mapper/UserMapper.java) | `@Repository` | 负责按账号读取和写入本地记录。 |

控制器的 `@Autowired private UserService userService;` 由 Spring 填入实现对象。业务类里的 `@Autowired private UserMapper userMapper;` 也由 Spring 填入。这叫**依赖注入**。这里 Spring 连接了负责干活的组件。DTO、User、VO 则是本次请求中传来传去的数据对象。见 [Spring 的 @Autowired 说明](https://docs.spring.io/spring-framework/docs/5.3.22/reference/html/core.html#beans-autowired-annotation)。

### 用到哪些库？从哪里引入？

| 名字 | 从哪里来 | 这次具体负责什么 |
| --- | --- | --- |
| Lombok `1.18.30` | [sky-pojo/pom.xml](../../../../学习仿照cqwm项目/sky-pojo/pom.xml) | 编译时生成读写方法和构造方法。`User`、VO 的字段是 `final`，在构造时给值。 |
| Spring MVC `5.3.22` | `spring-boot-starter-web` | 按请求路径找到方法，处理 `@RequestBody` 和方法的返回值。 |
| Jackson Databind `2.13.3` | Web 启动器引入 `spring-boot-starter-json`，再带入 `jackson-databind` | 负责请求 JSON 到 DTO、结果对象到响应 JSON 两个方向。 |
| Spring 容器 | Spring Boot 启动时创建 | 管理控制器、业务实现和 Mapper，为标了 `@Autowired` 的字段提供对象。 |
| Spring Security Crypto `5.5.8` | [完成版 sky-server/pom.xml](../../../../../sky-server/pom.xml)，第 05 课引入 | `Pbkdf2PasswordEncoder` 负责 `encode` 和 `matches`。 |
| JDK 自带的 `Properties`、`Files` | Java 自带 | 在 Mapper 中读写本地账号文件。 |
| 项目自己的 Java 代码 | `UserServiceImpl`、`UserMapper`、`UserController`、`Result` | 决定该读哪些值、该创建哪个对象、要把哪个对象返回。 |

本课没有额外使用对象映射库。把一个对象里的值取出来，处理后再交给另一个对象，用到的就是普通 Java 的**方法调用、传参、构造方法和返回值**。

> **和 CQWM 对照。** 原项目的 [UserController](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/user/UserController.java) 调用 `userService.wxLogin(userLoginDTO)`，再用 `UserLoginVO.builder()` 选择返回字段。[原业务实现](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) 按微信身份查询用户。本课用本地账号，显式区分注册和登录，用 `new UserLoginVO(...)` 传入账号。两边都由控制器决定客户端最终能看到什么。

## 七、再回头读三行，抓住它们的关系

| 读到哪一句 | 先问自己什么 | 这次的答案 |
| --- | --- | --- |
| `userService.login(userLoginDTO)` | 谁把对象传给谁？ | 控制器把本次请求的 DTO 传给业务层。 |
| `new User(username, passwordHash)` | 这两个值从哪来？ | 注册时取账号、处理密码。登录时用账号查询已经保存的摘要。 |
| `new UserLoginVO(user.getUsername())` | 新对象拿到了哪些数据？ | 只拿到用户记录中的账号。 |

**如果三个类都已经写好了，却没有控制器、业务层和 Mapper，会怎样？** 你有了三种可以存数据的对象，但还没有代码去接收登录请求、查找账号、比对密码和组装响应。后面几课会把这些调用逐个补齐。

[下一步 · 第 04 课，写 Result.java，让注册和登录共用一份返回格式](../从零开始/04_手写练习逐行精讲_Result.java.md)
