# 第 02 课答疑 · sky-common、sky-pojo 和 sky-server 分别做什么？为什么分开写？

[学习目录](../../../00_学习目录.md) · [第 02 课手写版](../从零开始/02_手写练习逐行精讲_sky-common.pom.xml.md) · [根 POM 说明](../pom.xml.md)

**这三个目录是同一个后端工程里的三个 Maven 子模块，每个目录都有自己的 `pom.xml`。** 在这个项目里，只需要运行 `sky-server` 中的 `SkyApplication.main`。它可以直接使用另外两个模块里的 Java 类。

## 一、先看你电脑里的三个目录

```text
E:\kehuduan\cwy_kehuduan\
├── pom.xml           根工程，组织下面三个模块，管理共用的版本
├── sky-common\       公共返回结果、常量、异常、工具
│   └── pom.xml
├── sky-pojo\         定义输入、输出和数据库对象有哪些字段
│   └── pom.xml
└── sky-server\       启动后端、接收请求、处理业务、访问数据库
    ├── pom.xml
    └── src\main\
        ├── java\com\sky\SkyApplication.java
        └── resources\application.yml
```

**现在点开前两个模块，为什么没看到业务类？** 你当前的 S01 完成版刚搭好基础框架，`sky-common` 和 `sky-pojo` 的源码目录还是空的。`sky-server` 已经有[启动类](../../../../../sky-server/src/main/java/com/sky/SkyApplication.java)和[端口配置](../../../../../sky-server/src/main/resources/application.yml)。下面用本机参考工程 `cwy_java_cqwm` 已有的员工登录功能，说明以后每段代码放在哪里。

## 二、用一行真实代码认出三个模块

先看 CQWM 的 [EmployeeController.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/EmployeeController.java)。下面是员工登录方法的开头和结尾，中间的业务处理暂时省略。

```java
// 控制器接收前端提交的登录信息，成功后返回包装好的登录结果。
public Result<EmployeeLoginVO> login(@RequestBody EmployeeLoginDTO employeeLoginDTO) {
    // 此处省略查询员工、判断能否登录、生成令牌和组装返回数据的代码。

    // 将本次登录的数据放进所有接口都能使用的返回格式。
    return Result.success(employeeLoginVO);
}
```

这几行在同一个 Java 文件里，却同时用到了三个模块的内容。

| 从上面的代码里找 | 属于哪个模块 | 它回答什么问题？ |
| --- | --- | --- |
| `EmployeeLoginDTO`、`EmployeeLoginVO` | `sky-pojo` | 登录时传进来哪些数据？成功后返回哪些数据？ |
| `Result`、`Result.success(...)` | `sky-common` | 不同接口怎样统一表示请求成功、失败和返回数据？ |
| `EmployeeController` 里的 `login(...)` 方法 | `sky-server` | 收到登录请求后，谁去查询员工、做判断、组织返回结果？ |

### 1. sky-common　多个功能都需要的代码放在这里

`common` 的意思是“公共的”。想象一下，员工登录成功后要返回员工信息，顾客查询店铺状态时要返回营业状态。这两个接口返回的数据不同，却都要告诉前端“请求是否成功”。

CQWM 把共同的部分写进 [Result.java](../../../../../../cwy_java_cqwm/sky-common/src/main/java/com/sky/result/Result.java)。它有三个字段。

| 字段 | 存放什么 | 员工登录成功时 | 查询店铺状态成功时 |
| --- | --- | --- | --- |
| `code` | 请求结果的编码 | `1`，请求成功 | `1`，请求成功 |
| `msg` | 出错时的提示文字 | 成功时没有错误提示 | 成功时没有错误提示 |
| `data` | 这个接口实际返回的数据 | 员工登录结果 | 店铺状态，例如 `1` 表示营业中 |

因此员工控制器调用 `Result.success(employeeLoginVO)`，[用户端店铺控制器](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/user/ShopController.java)调用 `Result.success(status)`。同一个方法可以包装不同的数据。

再看开头的 `Result<EmployeeLoginVO>`。外面的 `Result` 决定统一的返回格式，尖括号里的 `EmployeeLoginVO` 说明这一次 `data` 放的是员工登录结果。这就能看出公共格式和具体业务数据为什么可以分开放。

参考工程的 `sky-common` 里还包括 `constant`（公共常量）、`exception`（异常类）、`utils`（工具类）和 `properties`（配置属性类）等目录。

### 2. sky-pojo　把不同用途的数据分开定义

POJO 是 Plain Old Java Object 的缩写，通常指普通的 Java 对象。这个项目把描述数据的类集中放在 `sky-pojo`。同一个员工登录过程里，就有三份用途不同的数据。

| 目录 | CQWM 中的类 | 哪个环节用？ | 里面有什么？ |
| --- | --- | --- | --- |
| `dto` | [EmployeeLoginDTO](../../../../../../cwy_java_cqwm/sky-pojo/src/main/java/com/sky/dto/EmployeeLoginDTO.java) | 接收登录请求 | `username`、`password` |
| `entity` | [Employee](../../../../../../cwy_java_cqwm/sky-pojo/src/main/java/com/sky/entity/Employee.java) | 接住数据库查到的员工记录 | 员工编号、用户名、密码、账号状态等 |
| `vo` | [EmployeeLoginVO](../../../../../../cwy_java_cqwm/sky-pojo/src/main/java/com/sky/vo/EmployeeLoginVO.java) | 组织登录成功后返回给前端的数据 | `id`、`userName`、`name`、`token` |

**为什么不直接用一份员工数据从头传到尾？** 登录时用户只需要填用户名和密码。后端要额外读取账号状态，才能判断这个账号能不能登录。登录成功后，前端需要登录令牌，返回字段里不包含密码。三个环节需要的信息不同，分开定义后，打开类就能看清每一步使用哪些字段。

### 3. sky-server　把一次请求从头处理到尾

`server` 指服务端。浏览器发来 `POST /admin/employee/login`，运行中的后端在这里接收请求。下面沿着调用顺序读。

1. [EmployeeController.login](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/controller/admin/EmployeeController.java) 接收请求。Spring MVC 把请求体中的用户名和密码放进 `EmployeeLoginDTO`，传给登录方法。
2. 控制器调用 `employeeService.login(...)`，由 [EmployeeServiceImpl.login](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/service/impl/EmployeeServiceImpl.java) 处理登录业务。
3. 业务方法调用 [EmployeeMapper.getByUsername](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/mapper/EmployeeMapper.java)，通过[对应的 SQL 映射](../../../../../../cwy_java_cqwm/sky-server/src/main/resources/mapper/EmployeeMapper.xml)按用户名查询员工，查询结果用 `Employee` 表示。
4. 业务方法判断员工是否存在、密码是否匹配、账号是否停用。通过后把员工对象返回给控制器。
5. 控制器调用公共工具 `JwtUtil` 生成令牌，组装 `EmployeeLoginVO`，最后调用 `Result.success(employeeLoginVO)` 返回。

这整个过程都由 `sky-server` 中的代码组织。`sky-pojo` 提供数据类型，`sky-common` 提供可以复用的类和方法。**三个模块在同一个后端进程里协作，模块之间无需再发 HTTP 请求。**

## 三、为什么分开写？全部放到 sky-server 可以吗？

可以。一个 Java 工程也能用不同的包组织这些代码。CQWM 进一步拆成三个 Maven 模块，主要有三个实际好处。

| 如果接下来要做这件事 | 从哪里开始改 | 分开后的好处 |
| --- | --- | --- |
| 多个接口都要沿用相同的成功返回格式 | `sky-common` 的 `Result` | 多个控制器共用一个实现，少写重复代码。 |
| 员工登录成功后要多返回一个字段 | 先在 `sky-pojo` 的 `EmployeeLoginVO` 定义字段，再由 `sky-server` 的控制器赋值 | 字段有哪些、值从哪里来，各有明确位置。 |
| 调整账号停用时的登录处理 | `sky-server` 的 `EmployeeServiceImpl.login` | 只要输入输出字段不变，就可以单独改业务判断。 |

**分成 Maven 模块还有一个作用。** 每个模块在自己的 POM 里声明需要哪些库。比如 `sky-server` 需要 Spring Web 来接收请求，而定义员工姓名、编号等字段的 `sky-pojo` 可以独立于控制器代码。以后要复用数据类型，也不必连同整套后端服务一起引入。

## 四、三个模块怎么连起来？为什么只运行一个？

看两份不同位置的 POM，就能分清“放在一起构建”和“代码可以互相使用”。

**第一份是[根 pom.xml](../../../../../pom.xml) 的第 23～27 行。** `<modules>` 里列出三个目录，让 Maven 从根工程出发找到各个模块。它回答“这次一起构建哪些模块”。

**第二份是 [sky-server/pom.xml](../../../../../sky-server/pom.xml) 的第 17～28 行。** 它在 `<dependencies>` 里声明需要 `sky-common` 和 `sky-pojo`，两者的组名都是 `com.sky`，版本都是 `1.0-SNAPSHOT`。它回答“服务模块需要使用谁的代码”。

```text
箭头表示左边的模块依赖右边的模块

sky-server ──→ sky-common    使用 Result、公共常量、工具类等
           └→ sky-pojo      使用 EmployeeLoginDTO、Employee、EmployeeLoginVO 等
```

在当前完成版中，`sky-common` 和 `sky-pojo` 没有反过来依赖 `sky-server`，它们之间也没有互相引用。只要运行 `sky-server` 中的 `SkyApplication.main`，Java 就能从运行时的类路径里找到它所需要的库和模块。

## 五、回到现在的手写练习

现在只学第一个子模块 `sky-common`。以后遇到一个类不知道放在哪里，先看它解决什么问题。

- **很多接口都要用的公共功能**，例如统一返回结果，放在 `sky-common`。
- **描述输入、输出或数据库记录的字段**，例如员工登录参数，放在 `sky-pojo`。
- **处理请求、执行业务判断或访问数据库**，例如员工能否登录，放在 `sky-server`。

[继续第 02 课 · 手写 sky-common/pom.xml](../从零开始/02_手写练习逐行精讲_sky-common.pom.xml.md)
