# 从零重建 `cwy_kehuduan` · CQWM 项目重建总规则

**开发项目是 `cwy_kehuduan`，唯一的项目对照是本机 `cwy_java_cqwm`（下称 CQWM）。** 后续每次开发先读本规则，再打开 CQWM 对应文件。只在开发项目中写代码和文档，参考项目保持只读。

目标是让初学者能从零搭起项目，沿着一次请求讲清每个文件的作用。**教学从简单到复杂，代码、命名和目录始终与 CQWM 一一对应。**

从 [学习目录](../仿照cqwm的md/00_学习目录.md) 进入各阶段。第一阶段的[基础后端](../仿照cqwm的md/S01_基础后端/md/00_新建基础后端.md)已建立，可以直接打开[开发项目的根 POM](../../pom.xml)运行和学习。教学示例与开发项目中的文件保持同步。

**手写练习**单独放在 [AI_Skills/学习仿照cqwm项目](../学习仿照cqwm项目/pom.xml)，对应 Nexus 的 `AI_Skills/学习仿照lyra项目`。以练习目录为根，沿用 CQWM 的相对路径。课件和文件说明仍在 `仿照cqwm的md` 下。收到“下一步”时，按第 17 条直接讲解下一段代码。完成版不随手写练习改动。

## 一、对照环境

| 项目 | 值 | 核对位置 |
| --- | --- | --- |
| 开发项目 | `E:\客户端开发\cwy_kehuduan` | 后续文件写入这里 |
| 参考项目 | `E:\客户端开发\cwy_java_cqwm` | 查阅原始实现 |
| 规则来源 | `E:\ue5\game_design\code\Nexus\AI_Skills\重建规则\00_Lyra项目重建规则.md` | 沿用十六条规则及文档归档方式 |
| 开发环境 | TencentKona-17.0.18、IntelliJ IDEA | CQWM 的 `README.md` |
| 构建方式 | Maven 多模块，父工程坐标为 `com.sky:sky-take-out:1.0-SNAPSHOT` | 根目录 `pom.xml` |
| 主要版本 | Spring Boot `2.7.3`、MyBatis Spring Boot Starter `2.2.0`、Lombok `1.18.30` | 根目录 `pom.xml` |
| 启动入口 | `com.sky.SkyApplication.main` | `sky-server/src/main/java/com/sky/SkyApplication.java` |

以上版本来自参考项目的记录。实际开发时再核对本机安装情况。下文路径均从各自项目根目录算起。

## 二、每次重建都遵守的十九条规则

1. **代码一比一对照 CQWM。** 写之前先打开本机原文件，逐项核对包名、父类、接口、注解、字段、方法签名、依赖注入、初始化和调用顺序。工程命名按第 14 至 16 条处理。
2. **从简到难。** 每一课只解决一个主问题。同一个文件可以分几次讲，保留原有职责和依赖关系。不能为了少讲几个文件，就把原本分开的控制器、业务逻辑和数据库操作写进同一个类。
3. **按入门顺序教学。** 先讲如何在 IDEA 中打开根 `pom.xml`、识别三个模块和找到启动类，再从简单接口讲到完整业务。每一步写清打开哪个文件、在哪里操作、参数从哪里来、完成后能看到什么。
4. **每个引入的元素必须有出处。** 类、方法、注解、依赖、配置键、接口路径、SQL 和 Redis 键都要能追溯到 CQWM 的真实文件，框架行为核对项目所用版本的定义。找不到依据时写明缺什么，查清后再实现，禁止虚构接口、表结构和替代逻辑。
5. **每个文件都有单独的解释 MD。** 新建或修改的每个项目文件都要有对应说明。父子 `pom.xml`、Java 接口与实现类、Mapper 接口与 XML、各份 YAML 配置都分开记录。文件改动时同步更新说明。
6. **解释 MD 和代码分开放。** 参照 Nexus 的 `AI_Skills/仿照lyra的md/`，课程归入 `AI_Skills/仿照cqwm的md/阶段目录/md/`，每个文件的说明按项目相对路径分层。模块源码和资源目录中不夹放教学 MD。
7. **框架按 CQWM 设计。** `sky-common` 放公共结果、异常、常量和工具等，`sky-pojo` 放 DTO、实体和 VO，`sky-server` 依赖前两者，承载启动、配置、接口、业务与数据访问。组件由谁创建、何时注入、请求经过哪些层，都回原项目核对。
8. **文件夹和文件一一对应。** 保留模块、包和资源的职责归属。管理端、用户端、回调入口分别留在 `controller/admin`、`controller/user`、`controller/notify`。同名控制器也不能合并。Mapper 接口和映射 XML 各自保留原位置。
9. **互相引用或配套的文件在同一步建齐。** 动手前先列出引用关系，按实际依赖建齐接口、实现、数据类型、映射、配置及构建依赖，逐个写解释 MD。讲解可以有先后，不能留下缺失的类型、实现或 SQL 映射。
10. **教学只用最简单的例子。** 从 CQWM 选出能讲清问题的最短调用流程，先交代前提，再摘录必要片段。示例不额外堆校验、日志或打印。项目实现保留原有的必要判断、异常处理和调用顺序。
11. **每个代码元素和方法上方都写中文注释。** 类、接口、枚举及枚举值、常量、字段、局部变量、方法声明和实现都逐项说明。有注解时写在注解上方。变量说明存什么、值从哪里来，方法说明谁调用、做什么、各项入参、出参、返回值和异常。教学示例同样遵守。
12. **遇到的英文注释全部译成中文。** 引入代码、摘录到 MD 或讲解时，文件说明、块注释、行内注释、参数说明和注意事项都保留原意。类名、方法名、参数名、配置键等标识符保留原文。
13. **严格沿用 CQWM 的封装和复用方式。** 先查公共逻辑放在哪里、由谁调用、差异在哪里配置。原项目通过 `Result`、`PageResult`、拦截器、工具类或切面复用的逻辑，继续使用原有实现。禁止复制到各个控制器，也不另造一套封装。
14. **命名与 CQWM 完全一致。** 保留 `com.sky`、`SkyApplication`、`EmployeeServiceImpl` 等原名。模块、类、方法、变量、Bean 名、请求路径、配置键、数据库字段和映射标识均沿用原写法，禁止批量改成 `cwy` 前缀。
15. **目录结构和文件名与 CQWM 完全一致。** 从两个项目根目录往下对照，相对路径、层级、大小写、文件名和扩展名逐字一致。例如员工控制器固定为 `sky-server/src/main/java/com/sky/controller/admin/EmployeeController.java`。课程编号只用于教学文档目录。
16. **仅工程名称使用 `cwy_kehuduan`。** 开发项目根目录和工程展示名使用 `cwy_kehuduan`。Maven 父工程仍为 `sky-take-out`，子模块仍为 `sky-common`、`sky-pojo`、`sky-server`，父子引用、依赖坐标和 Java 包名保持原样。教学文档中也使用这些原名，方便直接搜索。
17. **手写练习只讲代码，不做验证和测试。** 每次只讲当前这段代码写在哪里、怎么写、为什么这样写。跳过学习目录和课件中的验证、测试步骤，不要求提供运行结果，直接继续下一步。
18. **测试结束后关闭 AI 启动的项目，留给用户在 IDEA 里自行启动。** 除非用户明确要求保持运行，AI 每次为测试启动后端时都要记下进程和端口。无论测试成功、失败或中断，结束时都要停止自己启动的测试进程，确认它已释放端口。保留用户自己启动的程序和小皮 MySQL。若端口仍被其他进程占用，告知用户，不擅自关闭。
19. **手写练习只学后端，沿用已有的后台管理系统。** 跳过 `AI_Skills/学习仿照cqwm项目/sky-server/src/main/resources/static`。不在该目录新建或修改网页代码，不安排 HTML、CSS、JavaScript 手写课。用户说“下一步”时直接进入下一节后端内容。需要对接时只讲后端接口、参数、返回值和权限，保留已有页面及历史讲义。

## 三、教学顺序和实际依赖怎么兼顾

| 教学顺序 | 这一课先回答什么 | 本机 CQWM 对照文件 |
| --- | --- | --- |
| 1. 工程与启动 | 三个模块怎么关联，程序从哪里启动？ | `pom.xml`、`sky-common/pom.xml`、`sky-pojo/pom.xml`、`sky-server/pom.xml`、`sky-server/src/main/java/com/sky/SkyApplication.java` |
| 2. 查询店铺营业状态 | 用户端怎样读取 Redis 中的状态并返回给调用方？ | `sky-server/src/main/java/com/sky/controller/user/ShopController.java`、`sky-server/src/main/java/com/sky/config/RedisConfiguration.java`、`sky-common/src/main/java/com/sky/result/Result.java` |
| 3. 员工登录 | 请求怎样从控制器到达数据库，谁校验员工信息，谁生成令牌？ | `sky-server/src/main/java/com/sky/controller/admin/EmployeeController.java`、`sky-server/src/main/java/com/sky/service/EmployeeService.java`、`sky-server/src/main/java/com/sky/service/impl/EmployeeServiceImpl.java` |
| 4. 员工分页 | 页码和每页条数从哪里来，查询结果怎样封装？ | `sky-pojo/src/main/java/com/sky/dto/EmployeePageQueryDTO.java`、`sky-server/src/main/java/com/sky/mapper/EmployeeMapper.java`、`sky-server/src/main/resources/mapper/EmployeeMapper.xml`、`sky-common/src/main/java/com/sky/result/PageResult.java` |

**教学顺序只决定先讲什么。** 表中列的是阅读入口。比如讲员工登录时，如果引入的 `EmployeeService` 已声明分页方法，就要同时补齐该方法所引用的类型和配套实现，分页细节留到下一课展开。

### 实际调用示例一：店铺营业状态

- 管理端 `sky-server/src/main/java/com/sky/controller/admin/ShopController.java` 的 `setStatus` 通过 `PUT /admin/shop/{status}` 把营业状态写入 Redis，键名为 `SHOP_STATUS`。
- 用户端 `sky-server/src/main/java/com/sky/controller/user/ShopController.java` 的 `getStatus` 处理 `GET /user/shop/status`，直接用 `RedisTemplate` 读取同一个键，调用 `Result.success(status)` 返回结果。这里沿用原项目的直接调用，不额外添加 Service 或 Mapper。
- 两个类都叫 `ShopController`，Bean 名分别是 `adminShopController` 和 `userShopController`。核对 `sky-server/src/main/java/com/sky/config/WebMvcConfiguration.java` 可见，用户端拦截器排除了 `/user/shop/status`。
- 验证时，若管理端已将状态设为 `1`，用户端查询成功后应看到 `code` 为 `1`、`data` 为 `1`。前者表示请求成功，后者表示营业中。

### 实际调用示例二：员工登录与 Mapper 配套关系

`POST /admin/employee/login` 的请求体由 `EmployeeLoginDTO` 接收。`EmployeeController.login` 调用 `EmployeeService.login`，实际由 `EmployeeServiceImpl.login` 查询并校验员工。校验通过后，控制器调用 `JwtUtil.createJWT` 生成令牌，组装 `EmployeeLoginVO`，通过 `Result.success` 返回。

| 对照文件 | 需要一起核对的内容 |
| --- | --- |
| `sky-server/src/main/java/com/sky/mapper/EmployeeMapper.java` | `getByUsername` 使用 `@Param("username")` 指定查询参数，返回 `Employee` |
| `sky-server/src/main/resources/mapper/EmployeeMapper.xml` | `namespace` 为 `com.sky.mapper.EmployeeMapper`，查询 `id` 为 `getByUsername`，SQL 用 `#{username}` 取值，结果类型为 `com.sky.entity.Employee` |
| `sky-server/src/main/resources/application.yml` | `mybatis.mapper-locations` 指向 `classpath:mapper/*.xml` |
| `sky-pojo/src/main/java/com/sky/entity/Employee.java` | 定义查询结果对应的员工实体 |

重建时同时核对接口全名与 `namespace`、方法名与查询 `id`、参数名与 SQL 占位符。Java 接口和 XML 在同一步建立，各写一份说明。

## 四、解释 MD 如何归档

本总规则放在 `cwy_kehuduan/AI_Skills/重建规则/00_CQWM项目重建规则.md`。课程统一归入 `cwy_kehuduan/AI_Skills/仿照cqwm的md/`，按 Nexus 的学习目录分层。

- **学习目录**用 `00_学习目录.md` 串起各阶段的操作首页、逐课讲解和答疑。
- **阶段目录**按 `S01_基础后端/` 的方式命名，每个阶段有自己的 `md/`。操作首页放在其中，文件名以 `00_` 开头。
- **逐课讲解**放在该阶段的 `md/从零开始/`，按“课号＋问题＋文件名”命名。对应答疑放在 `md/答疑/` 下，沿用课号。
- **单文件说明**从该阶段的 `md/` 开始，完整保留项目文件的相对路径和扩展名，再追加 `.md`。不要在项目根目录另建一套 `md/`。

下表右栏相对于所属阶段目录。例如第一阶段的 `md/pom.xml.md` 完整路径为 `AI_Skills/仿照cqwm的md/S01_基础后端/md/pom.xml.md`。

| 项目文件的相对路径 | 对应的说明路径 |
| --- | --- |
| `pom.xml` | `md/pom.xml.md` |
| `sky-common/src/main/java/com/sky/result/Result.java` | `md/sky-common/src/main/java/com/sky/result/Result.java.md` |
| `sky-pojo/src/main/java/com/sky/dto/EmployeeLoginDTO.java` | `md/sky-pojo/src/main/java/com/sky/dto/EmployeeLoginDTO.java.md` |
| `sky-server/src/main/java/com/sky/mapper/EmployeeMapper.java` | `md/sky-server/src/main/java/com/sky/mapper/EmployeeMapper.java.md` |
| `sky-server/src/main/resources/mapper/EmployeeMapper.xml` | `md/sky-server/src/main/resources/mapper/EmployeeMapper.xml.md` |
| `sky-server/src/main/resources/application.yml` | `md/sky-server/src/main/resources/application.yml.md` |

每份解释 MD 至少让初学者能回答以下五个问题。

1. **对应谁？** 写出两个项目共用的相对路径和 CQWM 中的原名，方便打开原文件逐项比较。
2. **负责什么？** 说明这个文件解决什么问题、由谁创建或加载、何时运行。
3. **和谁连接？** 列出谁调用它、它又依赖谁，并链接到各自的解释 MD。涉及 MyBatis 时写清 Java 方法和 SQL 映射如何对应。
4. **值从哪里来？** 逐项解释关键字段、入参、出参、默认值和返回值，区分请求传入、框架注入、配置读取、代码赋值、数据库或 Redis 返回。涉及密码和密钥时只说明配置键与来源，不记录真实值。
5. **实际怎么操作？** 按顺序写清 IDEA 操作入口、所需环境、请求方式、路径、参数和可观察的结果。纯代码文件给出调用入口与阅读顺序。
