# 第 13～14 课答疑 · 已经有 UserService，为什么还要有 impl？

[手写目录](../从零开始/00_手写练习目录.md) · [第 13 课](../从零开始/13_手写练习逐行精讲_UserService.java.md) · [第 14 课](../从零开始/14_手写练习逐行精讲_UserServiceImpl.java_类和依赖.md)

**先想一个问题。小明输入的账号存在，但密码填错了，应该去哪一个文件找判断密码的代码？**

答案是 `UserServiceImpl.java`。想知道「登录需要传什么、会返回什么」，看 `UserService.java`。想知道「登录时到底怎么查用户、怎么判断密码」，看 `UserServiceImpl.java`。

## 1　你打开的 service 下面只有两个文件

```text
sky-server/src/main/java/com/sky/
├─ controller/user/UserController.java    接到网页请求，调用业务方法
├─ service/
│  ├─ UserService.java                    接口，声明可以调用哪些方法
│  └─ impl/
│     └─ UserServiceImpl.java             实现类，写每个方法具体做什么
└─ mapper/UserMapper.java                 调用数据库查询或插入
```

`impl` 是 `implementation` 的缩写，中文叫「实现」。这里有两个不同的拆分。

- **为什么有两个 Java 文件？** 一个写对外提供的方法，一个写具体步骤。
- **为什么还建一个 impl 文件夹？** 把实现类集中放在一个子包里，打开 `service` 就能先看到接口。这个包名只是项目的整理习惯。

点开你写的 [UserService.java](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/service/UserService.java)，先看这三个方法。

```java
// 注册。传来表单，返回是否注册成功。
boolean register(UserLoginDTO userLoginDTO);

// 登录。传来表单，密码正确返回用户，失败返回 null。
User login(UserLoginDTO userLoginDTO);

// 查询当前用户。传来用户编号，返回查到的用户，找不到返回 null。
User getById(Long id);
```

你写到每一行的分号就结束了。这里没有 `if`，也没有查询数据库的代码。下面用中间的 `login` 看看那些代码到底放到了哪里。

## 2　同一个 login，为什么在三个文件里都能看见？

### 第一处　Controller 发起调用

在你的 [UserController.java](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/controller/user/UserController.java) 里搜 `userService.login(`。

```java
// 把小明刚填的账号和密码交给用户业务层，接住它返回的结果。
User user = userService.login(userLoginDTO);
```

读成一句话就是「帮我判断小明能不能登录，能的话把这个用户交给我」。这一行要等右边的方法执行完，左边的 `user` 才拿到值。

### 第二处　接口告诉 Java 这行怎么写

在 [UserService.java](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/service/UserService.java) 里看这行。

```java
// 接收一份登录表单，返回 User 类型的结果。
User login(UserLoginDTO userLoginDTO);
```

| 接口这一行 | Controller 如何使用它 |
| --- | --- |
| `login` | 知道可以写 `userService.login(...)` |
| `UserLoginDTO userLoginDTO` | 括号里传入一份登录表单 |
| 开头的 `User` | 左边可以用 `User user` 接收，登录失败时值可以是 `null` |

到这里，Java 已经知道调用的写法是否符合接口。**这个以分号结尾的声明没有方法体，点登录时不会先在这里判断一遍密码。**

### 第三处　实现类实际处理登录

你手写的 [UserServiceImpl.java](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) 目前只写到第 14 课。下面提前看 [完成版 UserServiceImpl.java](../../../../../sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) 里的方法，第 16 课才轮到你写。

```java
// 对应接口里的 login 方法。由控制器传入表单，成功返回用户，失败返回 null。
@Override
public User login(UserLoginDTO userLoginDTO) {
    // 第一步，按小明输入的账号去数据库查人。
    User user = userMapper.getByUsername(userLoginDTO.getUsername().trim());

    // 第二步，查不到人，或者输入的密码与数据库中的摘要不匹配，就返回 null。
    if (user == null || !passwordEncoder.matches(userLoginDTO.getPassword(), user.getPasswordHash())) {
        return null;
    }

    // 第三步，账号和密码都对，把查到的用户交回控制器。
    return user;
}
```

假设 `cwy_mysql.user` 中已经有小明，账号叫 `xiaoming01`，编号是 7。小明输入同一个账号，两次尝试的区别在这里。

| 发生了什么 | 密码填错 | 密码填对 |
| --- | --- | --- |
| Mapper 按账号查表 | 找到编号 7 | 找到编号 7 |
| 实现类调用 `matches(...)` | 返回 `false` | 返回 `true` |
| 实现类的 `login` 交回什么 | `null` | 小明的 `User` 对象 |
| 完成版 Controller 怎么处理 | 返回「账号或密码错误」 | 在 Session 中记住编号 7，返回编号、账号、注册时间 |

**两次都能从数据库查到小明，只有一次允许登录。** 查到哪行数据由 Mapper 负责，查到以后是否允许登录由 Service 决定。这个判断正是业务逻辑。

## 3　Controller 只写了 UserService，怎么就用上了 UserServiceImpl？

先把你两个文件里的四个关键字找出来。

```java
// UserController.java 里的成员变量。请 Spring 提供一个能完成 UserService 这些方法的对象。
@Autowired
private UserService userService;
```

```java
// UserServiceImpl.java 的类声明。告诉 Spring 管理这个类，告诉 Java 它实现了 UserService。
@Service
public class UserServiceImpl implements UserService {
    // 这里省略成员、构造方法和三个业务方法。
}
```

| 写法 | 它解决什么问题 |
| --- | --- |
| `implements UserService` | Java 允许用 `UserService` 类型的变量引用这个实现类的对象。这个具体类也要实现接口要求的三个方法 |
| `@Service` | 本项目的启动类在 `com.sky`，Spring 扫描其子包时能发现并管理这个实现类 |
| `@Autowired` | Spring 为 Controller 的 `userService` 字段提供符合类型的对象。这个项目里只有一个对应实现 |
| `@Override` | 写在实现方法上，方便编译器检查方法名和参数等有没有写错 |

**分两个时间看就清楚了。** 下面是第 15～17 课都补完以后，程序正常启动和使用时的情形。

```text
后端启动时
  Spring 创建并管理 UserServiceImpl 对象
    ├─ 调用 UserServiceImpl() 构造方法，设置密码处理算法
    ├─ 给它的 userMapper 字段注入 MyBatis 提供的对象
    └─ 给 Controller 的 userService 字段提供这个服务

小明点击登录时
  UserController 里的 userService.login(表单)
                ↓ 直接执行对应的实现方法
  UserServiceImpl.login(表单)
                ↓ userMapper.getByUsername(账号)
  UserMapper.xml 里 id="getByUsername" 的查询
                ↓ 从 cwy_mysql.user 取回记录
  UserServiceImpl 判断密码
                ↓ 返回 User 或 null
  UserController 决定给网页什么结果
```

你在第 14 课看到的 `public UserServiceImpl()` 和类同名，是**构造方法**，创建对象时才调用。以后每点一次登录，执行的是 `login(...)`。平时多个人登录会复用这个服务对象，每次的表单和查询结果都放在各自的方法参数和局部变量里。

## 4　其他按钮什么时候用到这两个文件？

| 网页动作 | Controller 调用哪个业务方法 | 实现类里面做什么 | 对应手写课 |
| --- | --- | --- | --- |
| 点击「注册账号」 | `userService.register(dto)` | 生成密码摘要，组装 `User`，调用 `userMapper.insert(user)`。成功返回 `true`，重名返回 `false` | [15 注册](../从零开始/15_手写练习逐行精讲_UserServiceImpl.java_注册.md) |
| 点击「登录」 | `userService.login(dto)` | 按账号查人，核对密码，返回 `User` 或 `null` | [16 登录](../从零开始/16_手写练习逐行精讲_UserServiceImpl.java_登录.md) |
| 登录后按 F5 或点「查询当前用户」 | `userService.getById(userId)` | 用会话里取到的编号查最新资料，不再比对密码 | [17 按编号查](../从零开始/17_手写练习逐行精讲_UserServiceImpl.java_按编号查.md) |
| 点击「退出登录」 | 本例没有调用 Service | Controller 让当前会话失效，数据库里的账号保留 | [23 退出](../从零开始/23_手写练习逐行精讲_UserController.java_退出.md) |

没有有效会话时，刷新请求在 Controller 就会收到「请先登录」，也不会继续调用 `getById`。上面用 `dto` 简写表单参数，项目里实际叫 `userLoginDTO`。

## 5　能不能只写一个类？为什么咱们还是拆开？

**可以只写一个类。** 小项目可以把三个方法写在一个带 `@Service` 的具体类里，让 Controller 直接使用它。Java 和 Spring 都没有强制每个业务类必须配一个 `Impl`，也没有要求文件夹必须叫 `impl`。

拿你刚学过的两版项目比较，就能看到拆分的用途。

| 对照位置 | S02 文件版 | S02B 数据库版 |
| --- | --- | --- |
| Controller 判断注册是否成功 | `if (!userService.register(userLoginDTO))` | 这行调用保持相同 |
| 注册方法内部 | 保存到本地文件，根据写入结果返回 | 写入 MySQL，捕获重名异常后返回 `false` |
| 数据保存位置 | `s02-users.properties` | `cwy_mysql.user` |

当参数和返回约定保持稳定时，Controller 可以继续使用相同的调用方式。至于怎样处理重复账号、怎样保存，去实现类和 Mapper 里改。这次还从接口上去掉了文件读写的 `throws IOException`，后面会一起整理控制器。

本课沿用 CQWM 把接口和实现分开的习惯。原项目用户登录叫 `wxLogin`，我们练习的是本地账号密码。**把文件放进 `impl` 子包是为了整理目录，真正让它们关联起来的是 `implements` 和 Spring 的注入。**

### 第 10 课的 Mapper 也是接口，为什么没写 UserMapperImpl？

- `UserMapper` 要执行的查询和插入已经写在 [UserMapper.xml](../../../../学习仿照cqwm项目/sky-server/src/main/resources/mapper/UserMapper.xml) 里。MyBatis 能根据映射提供执行这些 SQL 的对象。
- `UserService` 要决定密码不对怎么办、账号重复怎么办。这些是项目自己的规则，需要你把方法体写进 `UserServiceImpl.java`。

## 6　回到你现在写到的地方

你第 13 课的接口已经声明了三个方法。第 14 课先准备 `userMapper`、`passwordEncoder` 和构造方法。现在实现类还缺三个方法体，写到第 17 课才会齐。

**先处理一个复制时的小问题。** 这次查看时，[手写 UserServiceImpl.java](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java) 和 [手写 UserController.java](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/controller/user/UserController.java) 的第一行都多了三个反引号和单词 java。那是 Markdown 代码块标记，删掉这一行，保留下面的中文注释和 `package` 声明。这个问题和三个方法尚未写完是两件事。

**[下一步 · 第 15 课，在构造方法下面、类的最后一个右花括号前写 register](../从零开始/15_手写练习逐行精讲_UserServiceImpl.java_注册.md)**

想回头查框架原理，可以看 [Spring 对组件扫描的说明](https://docs.spring.io/spring-framework/docs/5.3.x/reference/html/core.html#beans-classpath-scanning) 和 [MyBatis 的 Mapper 接口说明](https://mybatis.org/spring/mappers.html)。
