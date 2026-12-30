# 04　CQWM 原项目有没有前端代码？

**你给的 `E:\kehuduan\cwy_java_cqwm` 这份项目里，有 Java 后端和接口文档，没找到管理后台网页、用户点餐小程序的源码，也没找到打包好的业务页面。**

你在 [上一课](03_启动后怎么打开HTML网页.md) 打开的「账号注册与登录」，来自练习项目 `cwy_kehuduan` 里的 [index.html](../../../../sky-server/src/main/resources/static/index.html)。这是为练习注册和登录单独写的页面。

## 1　打开 IDEA，先对照这两个目录

```text
E:\kehuduan
├─ cwy_kehuduan                         你学的练习项目
│  └─ sky-server\src\main\resources
│     ├─ static\index.html              输入框、按钮和发送请求的代码
│     ├─ mapper\UserMapper.xml          注册和登录的 SQL
│     └─ application.yml                网页服务端口 8081
│
└─ cwy_java_cqwm                        你指定的 CQWM 原项目
   └─ sky-server\src\main\resources
      ├─ mapper                         SQL 映射文件
      ├─ application.yml                后端默认端口 8080
      └─ application-dev.yml            开发环境配置
```

打开原项目的 [根 pom.xml](../../../../../cwy_java_cqwm/pom.xml)，第 16～18 行列出了三个 Maven 模块。

| 模块 | 放了什么 |
| --- | --- |
| `sky-common` | 公共工具、异常、统一返回结果等 |
| `sky-pojo` | 接收参数的 DTO、表示数据的实体类、返回给页面的 VO |
| `sky-server` | 接收请求的 Controller、处理业务的 Service、访问数据库的 Mapper |

这次还查了整个原项目的文件。当前 `main` 分支有 161 个受 Git 管理的文件。目录里没有找到 `index.html`、`.vue`、`.js`、`.css`、`package.json` 等网页工程文件，也没有找到 `.wxml`、`.wxss`、`app.json`、`project.config.json` 等微信小程序文件。

## 2　那为什么原项目里有 admin 和 user？

看原项目的 `sky-server\src\main\java\com\sky\controller`。这里按**谁来调用接口**分了目录。

| 目录 | 假设页面上有这个操作 | 原项目里对应的后端代码 |
| --- | --- | --- |
| `admin` | 员工输入账号密码，点登录 | [EmployeeController.java](../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/EmployeeController.java) 接收 `POST /admin/employee/login` |
| `user` | 顾客用微信登录 | [UserController.java](../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/user/UserController.java) 接收 `POST /user/user/login` |
| `user` | 顾客打开点餐首页，页面查询店铺是否营业 | [ShopController.java](../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/user/ShopController.java) 接收 `GET /user/shop/status` |

以员工登录为例，打开上表第一个文件，看第 26～27 行和第 43～47 行。

```text
@RequestMapping("/admin/employee")   这个类统一处理的地址前缀
@PostMapping("/login")              登录方法处理的请求方式和后半段地址
employeeService.login(...)          把收到的账号和密码交给业务层
```

这几行解决的是「有人发来登录请求，Java 该怎么处理」。至于「账号输入框画在哪里、登录按钮长什么样、点下去怎么发请求」，要去前端文件中找。练习版正好有这样的文件，打开 [index.html](../../../../sky-server/src/main/resources/static/index.html)，搜 `<button` 看按钮，搜 `fetch(` 看请求。

## 3　两个项目的登录地址一样，能把网页直接拿过去用吗？

看用户登录这个例子。两个项目都有 `POST /user/user/login`，但方法要接收的数据不同。

```text
练习版 8081
  index.html 输入网页账号和密码
      → 发送 username、password
      → UserController 调用 userService.login(...)
      → 按账号查询用户，核对密码

原项目 8080
  微信小程序取得临时登录凭证 code      ← 这一步的前端代码没有随本项目提供
      → 发送 code
      → UserController 调用 userService.wxLogin(...)
      → 后端用 code 获取微信用户标识 openid，再查询或创建用户
```

并排看两个同名文件最容易明白。

- [练习版 UserLoginDTO.java](../../../../sky-pojo/src/main/java/com/sky/dto/UserLoginDTO.java) 里有 `username`、`password` 两个字段。
- [原项目 UserLoginDTO.java](../../../../../cwy_java_cqwm/sky-pojo/src/main/java/com/sky/dto/UserLoginDTO.java) 里只有 `code`。再看 [原项目 UserServiceImpl.java 第 39～56 行](../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/impl/UserServiceImpl.java)，就能找到后端拿 `code` 做了什么。

所以只把网页端口从 `8081` 改成 `8080`，仍然缺少微信登录所需的 `code`。如果要给员工写账号密码登录页，应当对照 [EmployeeLoginDTO.java](../../../../../cwy_java_cqwm/sky-pojo/src/main/java/com/sky/dto/EmployeeLoginDTO.java) 和 `/admin/employee/login` 这个接口。

## 4　为什么又能看到一个 doc.html？

原项目的 [sky-server/pom.xml 第 86 行](../../../../../cwy_java_cqwm/sky-server/pom.xml) 引入了 `knife4j-spring-boot-starter`。这个依赖提供了展示接口文档的网页资源。

打开 [WebMvcConfiguration.java 第 79～81 行](../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/config/WebMvcConfiguration.java)，能看到 `/doc.html` 的资源映射。再看第 108 和 129 行，就能看到「管理端接口」和「用户端接口」两个分组。里面列的是开发时要查的请求地址、参数和返回值。

| 想看什么 | 对应地址和条件 |
| --- | --- |
| 自己练习用的注册登录网页 | 启动练习版后打开 [http://127.0.0.1:8081/](http://127.0.0.1:8081/) |
| CQWM 原项目的接口文档 | 原项目按[默认配置](../../../../../cwy_java_cqwm/sky-server/src/main/resources/application.yml)启动成功后，可尝试 [http://127.0.0.1:8080/doc.html](http://127.0.0.1:8080/doc.html) |
| 员工管理后台、顾客点餐页面 | 这份原项目里没有对应的页面文件，单独启动 Java 后端不会生成这些页面 |

**以后找前端时**，可以在配套资料中找管理端的 `package.json`、`src/views` 或已打包的 `index.html` 和资源目录。找微信小程序时，优先看 `project.config.json`、`app.json` 和 `pages`。这些是查找线索。这次只核对了指定项目，其他目录或仓库里是否另有配套前端还不能确定。
