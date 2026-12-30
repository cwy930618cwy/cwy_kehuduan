# 02　网页点一下「注册账号」，MySQL 里怎么就多了一行？

[连接配置速查](01_Java是怎么连上MySQL的.md) · [看完成版网页源码](../../../../sky-server/src/main/resources/static/index.html) · [看真正执行的 SQL](../../../../sky-server/src/main/resources/mapper/UserMapper.xml)

假设小明在网页上输入 `xiaoming`，先点「注册账号」，再点「登录」。**同一个输入框，同一个账号，为什么第一次新增一行，第二次只读这一行？**

因为两个按钮发往不同的地址，Java 会执行不同的方法。看到 `userMapper.insert(user)`，就知道接下来要写入。看到 `userMapper.getByUsername(...)`，就知道接下来要查询。

本文沿着根目录的完成版读代码。小明、编号 `7`、时间和返回结果都是举例。只想弄懂原理，跟着读就够了，不用启动或注册。

## 1　先看一张图，分清两次连接

```text
浏览器里的 index.html
    │
    │ HTTP 请求  POST /user/user/register
    ▼
Java 后端  127.0.0.1:8081
    │
    ├─ UserController.register()      接收网页发来的账号和密码
    ├─ UserServiceImpl.register()     处理密码，把要保存的值放进 User
    ├─ UserMapper.insert(user)        选中一条 SQL
    └─ UserMapper.xml                写着 INSERT INTO `user` ...
    │
    │ MyBatis 绑定参数，MySQL 驱动通过 JDBC 连接发送 SQL
    ▼
小皮的 MySQL  127.0.0.1:3306
    └─ cwy_mysql 库
         └─ user 表  ◀──── IDEA 右侧的「mysql练习」也能查看这张表
```

- **`8081` 给浏览器找 Java。** 你打开的是 `http://127.0.0.1:8081/`。点按钮时，浏览器把输入框里的值发给 Java。
- **`3306` 给 Java 找 MySQL。** 后端用数据库账号 `chenweiyu` 建立连接，再访问 `cwy_mysql` 库。
- **`xiaoming` 是网页账号。** 它会作为一条记录的 `username` 存在 `user` 表里。以后小红来注册，Java 仍然用 `chenweiyu` 连接 MySQL。

IDEA 右边的数据库面板也有一条自己的连接。关掉这个面板，Java 仍可通过自己的连接访问 MySQL。面板能打开表，只说明 IDEA 这一路连通了。

## 2　Java 是在哪儿连上 MySQL 的？

### 第一步　启动时，让 Spring Boot 读取配置

打开 [SkyApplication.java 第 40 行](../../../../sky-server/src/main/java/com/sky/SkyApplication.java)。`main` 里有这一句。

```java
// 以 SkyApplication 为入口启动 Spring Boot，读取项目配置，创建需要的对象。
SpringApplication.run(SkyApplication.class, args);
```

接着看 [application.yml 第 17～36 行](../../../../sky-server/src/main/resources/application.yml)。下面只摘出连接和 SQL 映射有关的配置。

```yaml
spring:
  config:
    # 从当前 Windows 用户的个人目录加载本机配置。
    import: "optional:file:${user.home}/.cwy-kehuduan/xiaopi/connection.properties"
  datasource:
    # 依次指定主机、端口、库名，再指定编码和时区。
    url: "jdbc:mysql://127.0.0.1:3306/cwy_mysql?characterEncoding=UTF-8&serverTimezone=Asia/Shanghai"
    # Java 用这个 MySQL 账号连接。
    username: chenweiyu
    # 启动时读取这个名字对应的值，密码留在本机。
    password: ${CWY_XIAOPI_PASSWORD}
  sql:
    init:
      # 启动时跳过 SQL 初始化脚本，使用你已经建好的表。
      mode: never

mybatis:
  # 在项目资源目录的 mapper 文件夹里找 SQL 映射文件。
  mapper-locations: classpath:mapper/*.xml
  configuration:
    # 查询结果里的 create_time 对应 Java 对象的 createTime。
    map-underscore-to-camel-case: true
```

把 `url` 截到问号前面，最重要的就是这一段。

```text
jdbc:mysql://127.0.0.1:3306/cwy_mysql
             └─ 本机    └端口 └─ 默认使用的数据库
```

你会发现地址里没有 `user`。**库名由连接配置决定，表名由 SQL 决定。** 所以后面 SQL 只写 `` FROM `user` ``，这次连接就会去查 `cwy_mysql` 里的 `user` 表。

这台电脑的密码放在 `%USERPROFILE%\.cwy-kehuduan\xiaopi\connection.properties`，通过 `CWY_XIAOPI_PASSWORD` 取值。如果在 IDEA 运行配置里设置了同名环境变量，优先使用环境变量。沿用旧的 `SkyApplication-小皮` 配置时，[xiaopi.yml](../../../../sky-server/src/main/resources/xiaopi.yml) 也会导入这份 `application.yml`。

### 第二步　谁去建立连接，为什么没有看到自己写的连接代码？

对照 [sky-server/pom.xml 第 36～58 行](../../../../sky-server/pom.xml)。这个项目把下面几件事交给了现成的组件。

| 你在代码里看到的东西 | 背后谁在做 | 它在这个例子里做什么 |
| --- | --- | --- |
| `@PostMapping`、`@RequestBody` | `spring-boot-starter-web` 引入的 Spring MVC 和 JSON 转换组件 | 根据请求方式和地址找到 Java 方法，把 JSON 转成对象 |
| `spring.datasource` | Spring Boot 配置的 `DataSource` 数据源 | 保存连接设置，通过连接池提供可用连接 |
| `userMapper.insert(user)` | `mybatis-spring-boot-starter` 接入的 MyBatis | 按方法找到 XML 里的 SQL，取出参数并交给 JDBC |
| `jdbc:mysql://...` | `mysql-connector-java` 提供的 MySQL 驱动 | 按 JDBC 这套 Java 标准接口与 MySQL 通信，把执行结果带回来 |

可以把「准备数据源」和「执行一条 SQL」分开理解。启动时，Spring Boot 先按配置准备好数据源。需要执行 SQL 时，MyBatis 通过数据源取得连接。连接池有可用连接就复用，需要新连接时才由驱动去连接 MySQL。用完后，连接通常会还给连接池。

这就解释了两个现象。`UserController` 里用不着每次都填写数据库密码。看到 `Started SkyApplication` 只能说明应用启动了，能否读到 `user` 表还要看实际的查询。

## 3　小明点了「注册账号」，浏览器究竟发了什么？

### 第一步　按钮把 register 交给 send

打开 [index.html 第 57～58、143～145 行](../../../../sky-server/src/main/resources/static/index.html)。这两个按钮共用一张表单。

```html
<!-- 点登录，提交按钮的 value 是 login。 -->
<button type="submit" class="primary" value="login">登录</button>
<!-- 点注册账号，提交按钮的 value 是 register。 -->
<button type="submit" value="register">注册账号</button>
```

```javascript
// 读取这次点的是哪个按钮，把它的 value 传给 send。没取到值时默认登录。
send(event.submitter?.value || 'login');
```

所以点「注册账号」相当于调用 `send('register')`。回到同一文件第 98～113 行，沿着 `action` 往下看。下面摘出关键语句。

```javascript
// 这一次 action 是 register，所以 method 取 POST。
const method = action === 'me' ? 'GET' : 'POST';
// 前缀加上按钮值，得到 /user/user/register。
const path = '/user/user/' + action;
// 准备请求选项，允许浏览器携带同源会话 Cookie。
const options = {method, credentials: 'same-origin', cache: 'no-store'};
// 仅注册和登录需要把两个输入框发过去。
if (action === 'register' || action === 'login') {
    // 告诉后端，下面的内容是 JSON。
    options.headers = {'Content-Type': 'application/json'};
    // 取出输入框的值，转成 JSON 字符串。
    options.body = JSON.stringify({username: el('username').value, password: el('password').value});
}
// 直到 fetch 这一行，浏览器才真正发出请求。
const response = await fetch(path, options);
```

### 第二步　把这次请求摊开看

**调用一个网页接口，就是按后端约定的方式，向指定地址发送它需要的数据。** 这里 `path` 以 `/` 开头，浏览器沿用打开网页时的主机和端口。

| 请求的哪一部分 | 这次的值 | 从哪里来 |
| --- | --- | --- |
| 请求方式 | `POST` | `method` |
| 完整地址 | `http://127.0.0.1:8081/user/user/register` | 网页所在的地址加 `path` |
| 请求体格式 | `application/json` | `options.headers` |
| 请求体 | 下方两项 | `options.body` |

```json
{
  "username": "xiaoming",
  "password": "小明自己填写的网页密码"
}
```

这段 JSON 只包含网页账号和网页密码。浏览器不需要知道数据库口令，也不用自己编写 SQL。直接在地址栏输入注册地址会发出 `GET`，项目给注册定义的是 `POST`，所以这样不能注册。

## 4　请求到了 Java，哪几行让它真正写进表？

### 第一步　Spring 根据地址找到 Controller

打开 [UserController.java 第 34～54 行](../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java)。把类上方和方法上方的两段路径拼起来看。

```text
类上方     @RequestMapping("/user/user")   这一组接口共用的前缀
方法上方   @PostMapping("/register")       这一个方法处理的请求
合起来     POST /user/user/register        正好和 fetch 发来的一样
```

```java
// 接收注册请求。这里只摘出方法开头，下面还有参数判断和业务调用。
@PostMapping("/register")
public Result<Void> register(@RequestBody UserLoginDTO userLoginDTO) {
```

`@RequestBody` 告诉 Spring MVC 从请求体读取内容。JSON 转换组件按字段名把值放入 [UserLoginDTO.java](../../../../sky-pojo/src/main/java/com/sky/dto/UserLoginDTO.java) 定义的对象里。DTO 在这里专门接收网页输入。

| 网页 JSON | 在 Java 里怎么取 | 取到什么 |
| --- | --- | --- |
| `username` | `userLoginDTO.getUsername()` | `xiaoming` |
| `password` | `userLoginDTO.getPassword()` | 小明输入的网页密码 |

到这里，信息还在 Java 对象里。账号或密码为空时，Controller 直接返回错误，根本走不到数据库。

### 第二步　Controller 把这个对象交给 Service

继续看同一个方法的第 51～54 行。

```java
// 先执行 register，再对返回的布尔值取反。注册重名会返回 false。
if (!userService.register(userLoginDTO)) {
    return Result.error("账号已存在");
}
// 注册成功，只告诉网页操作成功。
return Result.success();
```

这里有两个都叫 `register` 的方法。可以看**点号前面的对象**来区分。

- `UserController.register(...)` 接收 HTTP 请求。
- `userService.register(...)` 是 Java 对象之间的一次方法调用。它把刚才的 DTO 交给业务层，不会再发一次 HTTP 请求。

[UserService.java](../../../../sky-server/src/main/java/com/sky/service/UserService.java) 声明了 `boolean register(UserLoginDTO userLoginDTO)`。[UserServiceImpl.java 第 22～27 行](../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) 通过 `implements UserService` 实现它，`@Service` 让 Spring 管理这个实现。Controller 里的 `@Autowired` 让 Spring 把可用的实现注入 `userService` 字段。

所以想知道「注册到底做了什么」，直接看 `UserServiceImpl.java` 第 39～54 行。

### 第三步　把输入整理成准备保存的 User

```java
// 取账号并去掉两端空格，小明的账号得到 xiaoming。
String username = userLoginDTO.getUsername().trim();
// 用密码编码器生成密码摘要，后面只把摘要交给数据库。
String passwordHash = passwordEncoder.encode(userLoginDTO.getPassword());
// 创建一个代表用户记录的 Java 对象。
User user = new User();
// 给这个对象的 username 属性赋值。
user.setUsername(username);
// 给这个对象的 passwordHash 属性赋值。
user.setPasswordHash(passwordHash);
// 调用 Mapper，执行插入。这里省略了原方法处理重名的 try/catch。
userMapper.insert(user);
```

**最关键的分界在最后一行。** `new User()` 和两个 `set...` 只改变 Java 内存中的对象。假如方法在 `setPasswordHash(...)` 后就结束，MySQL 一行也不会增加。执行到 `userMapper.insert(user)`，程序才让 MyBatis 去执行写入。

### 第四步　UserMapper 只有一个方法声明，怎么就能执行 SQL？

先看 [UserMapper.java 第 12～16 行](../../../../sky-server/src/main/java/com/sky/mapper/UserMapper.java)。

```java
// 标记这是交给 MyBatis 处理的 Mapper 接口。
@Mapper
public interface UserMapper {
    // 接收上一步准备好的 User。其余查询方法在此省略。
    void insert(User user);
}
```

这里和 `UserService` 有一个关键区别。业务逻辑由项目里的 `UserServiceImpl` 编写。对于 `@Mapper` 接口，MyBatis 在运行时提供一个能接收方法调用的对象，也叫**代理对象**。因此项目里找不到手写的 `UserMapperImpl.java`。

这个对象收到 `insert(user)` 后，按「接口完整名称 + 方法名」找到 [UserMapper.xml 第 4～10 行](../../../../sky-server/src/main/resources/mapper/UserMapper.xml)。

```xml
<!-- namespace 对应 Java 接口的包名和接口名。 -->
<mapper namespace="com.sky.mapper.UserMapper">
    <!-- id 对应接口里的方法名 insert。 -->
    <insert id="insert">
        INSERT INTO `user` (username, password_hash)
        VALUES (#{username}, #{passwordHash})
    </insert>
    <!-- 此处省略登录和刷新对应的两条查询。 -->
</mapper>
```

把相同名字连起来，就能看出是哪一条语句拿到了哪一个值。

```text
Java                                         XML

com.sky.mapper.UserMapper       ───────────▶ namespace="com.sky.mapper.UserMapper"
                  insert(user)  ───────────▶ <insert id="insert">
                         │
                         ├─ getUsername()   ─▶ #{username}      ─▶ username 列
                         └─ getPasswordHash() ─▶ #{passwordHash}  ─▶ password_hash 列
```

此处的 `id="insert"` 是 SQL 语句的名字，表格第一列的 `id` 才是用户编号。`#{passwordHash}` 写的是 [User.java](../../../../sky-pojo/src/main/java/com/sky/entity/User.java) 的属性名，`password_hash` 写的是 MySQL 的列名。

### 第五步　MySQL 收到什么，表里又会多什么？

可以把 MyBatis 交给 JDBC 的内容分成「语句」和「参数」两部分理解。

```text
语句    INSERT INTO `user` (username, password_hash) VALUES (?, ?)
第 1 个问号    绑定 xiaoming
第 2 个问号    绑定上一步算出的密码摘要
```

这两个问号是参数位置。MyBatis 负责绑定值，MySQL 驱动负责和数据库通信，MySQL 执行插入。假设这次成功分到编号 `7`，表里就会多出下面这一行。

| id | username | password_hash | create_time |
| --- | --- | --- | --- |
| 7 | xiaoming | 密码摘要，示意省略 | 2026-12-30 14:00:00 |

**明明 SQL 只传了两项，另外两项是谁填的？** 打开 [建表文件 login.sql 第 3～8 行](../../../../sky-server/src/main/resources/db/login.sql)。`id` 定义了 `AUTO_INCREMENT`，MySQL 自动分配编号。`create_time` 定义了 `DEFAULT CURRENT_TIMESTAMP`，没传时 MySQL 填入当前时间。

表里的 `username` 还有唯一约束。再次用同名账号注册时，MySQL 拒绝重复插入，Service 捕获 `DuplicateKeyException` 并返回 `false`，Controller 返回「账号已存在」。

### 第六步　表里新增了用户，为什么网页的 data 却是 null？

```text
MySQL 插入成功
  → UserServiceImpl.register() 返回 true
  → UserController.register() 返回 Result.success()
  → Spring MVC 把 Result 转成 JSON
  → index.html 通过 response.json() 读到结果
```

```json
{"code":1,"msg":null,"data":null}
```

[Result.java 第 23～35 行](../../../../sky-common/src/main/java/com/sky/result/Result.java) 有两个 `success` 方法。注册用的是无参数的 `success()`，只设置 `code = 1`，没有把用户资料放到 `data` 里。**这次注册已经写入，但没有自动登录。**

## 5　还是这个账号，点「登录」时为什么只查询？

小明输入同样的账号和密码，这次按钮的 `value` 是 `login`。网页仍发送那两个字段，变化从请求地址开始。

| 顺序 | 刚才点「注册账号」 | 现在点「登录」 |
| --- | --- | --- |
| 浏览器请求 | `POST /user/user/register` | `POST /user/user/login` |
| Controller 接收 | `register(...)` | `login(...)` |
| Service 处理 | 算出摘要，准备一条新记录 | 按账号取回记录，再核对密码 |
| Mapper 方法 | `insert(user)` | `getByUsername("xiaoming")` |
| MySQL 操作 | `INSERT INTO` 新增一行 | `SELECT ... WHERE` 查已有的一行 |
| 成功后 | 返回操作结果 | 记住登录状态，返回用户资料 |

### 第一步　用账号找到这一行

看 [UserServiceImpl.java 第 61 行](../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java)。

```java
// 取出输入的账号，按账号查出用户。这里传给 Mapper 的只有 xiaoming。
User user = userMapper.getByUsername(userLoginDTO.getUsername().trim());
```

对照 [UserMapper.java 第 19 行](../../../../sky-server/src/main/java/com/sky/mapper/UserMapper.java) 和 [UserMapper.xml 第 13～16 行](../../../../sky-server/src/main/resources/mapper/UserMapper.xml)。

```java
// 给传进来的字符串起名 username，供 XML 引用。
User getByUsername(@Param("username") String username);
```

```xml
<!-- 查询结果的一行数据装进 com.sky.entity.User 对象。 -->
<select id="getByUsername" resultType="com.sky.entity.User">
    SELECT id, username, password_hash, create_time
    FROM `user` WHERE username = #{username}
</select>
```

这里的 `WHERE username = #{username}` 读成「找出表里账号等于小明输入值的那一行」。等号左边是数据库列名，右边是 `@Param("username")` 指定的参数。MyBatis 把 `xiaoming` 绑定到这个位置。

### 第二步　哪几项会从数据库回到网页？

`resultType` 指定把查询结果装进 `User`。第 2 节里的 `map-underscore-to-camel-case: true` 让 MyBatis 读查询结果时把下划线列名对应到 Java 驼峰属性。

| MySQL 查出的列 | Java 的 User 属性 | 网页最后收到的 data |
| --- | --- | --- |
| `id` | `id` | `id` |
| `username` | `username` | `username` |
| `password_hash` | `passwordHash` | 留给后端核对密码 |
| `create_time` | `createTime` | `createTime` |

在 `UserServiceImpl.login()` 第 63 行，查不到用户时直接返回 `null`。查到后，`passwordEncoder.matches(...)` 用小明刚输入的密码和数据库里的摘要进行比对。密码不匹配也返回 `null`，Controller 会给网页返回「账号或密码错误」。

密码匹配时，看 [UserController.java 第 70～73、107～108 行](../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java)。

```java
// 取得当前浏览器对应的服务端会话。还没有时创建一个。
HttpSession session = request.getSession();
// 登录成功后换一个会话编号。
request.changeSessionId();
// 后端在这个会话里记住用户编号，举例为 7。
session.setAttribute("userId", user.getId());
// 挑出给网页看的资料，放进 Result 的 data。
return Result.success(toVO(user));
```

`toVO(user)` 里真正挑字段的是下面这行。对照 [UserLoginVO.java](../../../../sky-pojo/src/main/java/com/sky/vo/UserLoginVO.java)，它只接收三项。

```java
// 只取编号、账号和注册时间，密码摘要留在后端。
return new UserLoginVO(user.getId(), user.getUsername(), user.getCreateTime());
```

所以登录成功时，网页会收到类似下面的结果。

```json
{
  "code": 1,
  "msg": null,
  "data": {
    "id": 7,
    "username": "xiaoming",
    "createTime": "2026-12-30T14:00:00"
  }
}
```

回到 [index.html 第 113～116 行](../../../../sky-server/src/main/resources/static/index.html)。`response.json()` 读取后端返回的 JSON，`showUser(result.data)` 把资料显示出来。页面上你看见的 `xiaoming`，这次是从 MySQL 查回来的。

## 6　调用了接口，就一定操作数据库吗？

用页面上的四个动作判断。先看 Java 有没有走到 Mapper，再看对应的 SQL 具体做什么。

| 网页动作 | 发出的 HTTP 请求 | 后端做什么 | 对 user 表的影响 |
| --- | --- | --- | --- |
| 注册账号 | `POST /user/user/register` | 输入通过检查后调用 `insert` | 成功才新增一行 |
| 登录 | `POST /user/user/login` | 输入通过检查后调用 `getByUsername` | 只查询 |
| 打开网页、按 F5、点查询当前用户 | `GET /user/user/me` | 先从 Session 取 `userId`，取到才调用 `getById` | 有编号才查询，无编号时不查表 |
| 退出登录 | `POST /user/user/logout` | 让当前 Session 失效 | 不查表，也不删除账号 |

**拿按 F5 举例。** 网页最后一行 `send('me')` 会让浏览器调用 [查询当前用户接口](http://127.0.0.1:8081/user/user/me)。这个地址只在你自己启动完成版后可用。它是 `GET` 请求，浏览器会按规则带上已有的会话 Cookie。

```text
UserController.me() 通过会话找 userId
    ├─ 没找到 → 直接返回「请先登录」 → 到此结束
    └─ 找到 7 → userService.getById(7)
                 → userMapper.getById(7)
                 → SELECT id, username, create_time FROM `user` WHERE id = ?
                 → 将 7 绑定到问号位置，查到后再返回三项资料
```

所以刚打开页面时看到「请先登录」，仅凭这句话还不能判断数据库能不能连上。退出登录后用户记录还在，因为退出方法只清掉了这次会话。

## 7　以后碰到新接口，按这个顺序读

1. **先看网页发的请求。** 在 `index.html` 搜 `fetch(`，找出请求方式、地址和传了哪些字段。
2. **按地址找 Controller。** 把类上的 `@RequestMapping` 和方法上的 `@PostMapping` 或 `@GetMapping` 拼起来，看看它调用了哪个 Service 方法。
3. **进 impl 看调用条件。** 找 `userMapper.`，留意前面有没有提前 `return`。这能解释为什么有时收到响应，数据库却没有动静。
4. **拿方法名找 XML。** 先对 `namespace`，再对 `id`，最后看 SQL 里的表名和 `#{...}`。读到这里，就知道哪个输入值传给了哪一列。
5. **沿着 return 往回读。** 看 Service 返回了什么，Controller 给 `Result.success(...)` 传了什么，最后看网页怎么使用 `result.data`。

还想把两处容易混淆的关系拆开看，可以接着读 [为什么新建 UserMapper.xml](答疑/10_为什么要新建UserMapper.xml.md) 和 [UserService 与 impl 分别在什么时候用](答疑/13_UserService和UserServiceImpl什么时候用_为什么要拆impl.md)。
