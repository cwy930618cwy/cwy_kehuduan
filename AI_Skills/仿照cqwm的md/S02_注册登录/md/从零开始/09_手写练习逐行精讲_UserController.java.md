# S02 · 09　两个 POST 请求是怎样走到业务层的？

[课程目录](../00_账号密码注册登录.md) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java) · [文件说明](../sky-server/src/main/java/com/sky/controller/user/UserController.java.md)

还记得 S01 的启动类在 `com.sky` 包吗？Spring Boot 启动后会扫描下面的包，发现这个控制器。Spring MVC 根据 HTTP 方法和路径选择要调用的 Java 方法。

| 类上的公共路径 | 方法上的路径 | 合在一起 |
| --- | --- | --- |
| `/user/user` | `/register` | `POST /user/user/register` |
| `/user/user` | `/login` | `POST /user/user/login` |

第一个 `user` 对应用户端，第二个 `user` 对应用户这个业务。沿用 CQWM 用户端的公共路径。

## 在 IDEA 里写在哪里

沿用 S01 的手写项目 `AI_Skills/学习仿照cqwm项目`，本课新建 `sky-server/src/main/java/com/sky/controller/user/UserController.java`。

1. 在手写项目里展开 `sky-server → src → main → java`。缺少目录时，先在模块下按层级新建目录 `src/main/java`。
2. 右击 `java`，选择 **新建 → 包**，输入 `com.sky.controller.user`。已有这个包时直接打开。
3. 右击 `com.sky.controller.user`，选择 **新建 → Java 类**，输入 `UserController`，类型选 **类（Class）**。IDEA 自动生成的 `package` 和类声明各保留一份。

## 这个文件的完整写法

```java
// 用户端的请求入口放在 controller.user 包。
package com.sky.controller.user;

// 接收请求中的账号和密码。
import com.sky.dto.UserLoginDTO;
// 获取登录成功后的用户记录。
import com.sky.entity.User;
// 统一封装成功和失败的结果。
import com.sky.result.Result;
// 调用注册和登录业务。
import com.sky.service.UserService;
// 只向客户端展示账号。
import com.sky.vo.UserLoginVO;
// 让 Spring 注入业务对象。
import org.springframework.beans.factory.annotation.Autowired;
// 判断输入是否有实际内容。
import org.springframework.util.StringUtils;
// 指定方法接收 POST 请求。
import org.springframework.web.bind.annotation.PostMapping;
// 让 Spring MVC 把请求体转换为 Java 对象。
import org.springframework.web.bind.annotation.RequestBody;
// 声明两个接口共用的路径。
import org.springframework.web.bind.annotation.RequestMapping;
// 声明控制器，并把方法的返回值写入响应体。
import org.springframework.web.bind.annotation.RestController;
// 通过本次 HTTP 请求取得会话。
import javax.servlet.http.HttpServletRequest;
// 在服务端记录这次登录的账号。
import javax.servlet.http.HttpSession;
// 文件读写失败时把异常交给 Spring MVC 处理。
import java.io.IOException;

// 沿用 CQWM 用户端路径，完整地址由类路径和方法路径拼成。
@RestController
@RequestMapping("/user/user")
public class UserController {

    // Spring 注入 UserService 的实现对象 UserServiceImpl。
    @Autowired
    private UserService userService;

    // Spring MVC 传入注册表单。返回成功、空值或重名提示，读写失败抛出 IOException。
    @PostMapping("/register")
    public Result<Void> register(@RequestBody UserLoginDTO userLoginDTO) throws IOException {
        if (isMissing(userLoginDTO)) {
            return Result.error("账号和密码不能为空");
        }
        if (!userService.register(userLoginDTO)) {
            return Result.error("账号已存在");
        }
        return Result.success();
    }

    // Spring MVC 传入登录表单和当前请求。返回账号或失败提示，读取失败抛出 IOException。
    @PostMapping("/login")
    public Result<UserLoginVO> login(@RequestBody UserLoginDTO userLoginDTO, HttpServletRequest request) throws IOException {
        if (isMissing(userLoginDTO)) {
            return Result.error("账号和密码不能为空");
        }

        // 业务层返回通过密码比对的用户，失败时返回 null。
        User user = userService.login(userLoginDTO);
        if (user == null) {
            return Result.error("账号或密码错误");
        }

        // 登录成功后取得会话，更新会话编号，再记住当前账号。
        HttpSession session = request.getSession();
        request.changeSessionId();
        session.setAttribute("username", user.getUsername());

        // 响应中只放可展示的账号。
        UserLoginVO userLoginVO = new UserLoginVO(user.getUsername());
        return Result.success(userLoginVO);
    }

    // 注册和登录共用这个判断。传入请求对象，任一字段为空或全是空白时返回 true。
    private boolean isMissing(UserLoginDTO userLoginDTO) {
        return !StringUtils.hasText(userLoginDTO.getUsername()) || !StringUtils.hasText(userLoginDTO.getPassword());
    }
}
```

## 逐行读懂

行号从上面文件最上面的包说明注释开始，空行也计入。IDEA 折叠了导入语句时，点 `import` 旁的省略号即可展开。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～31 | `package`、`import` | 先引入前几课写好的类，再引入 Spring MVC 和会话类型。项目使用 Spring Boot 2.7.3，这里用 `javax.servlet.http`。 |
| 33～36 | `@RestController`、`@RequestMapping` | 前者让 Spring MVC 识别请求入口并把结果写到响应体，后者声明整个类的公共路径。 |
| 38～40 | `@Autowired` | 字段写成接口类型 `UserService`，Spring 找到能实现它的 `UserServiceImpl` 对象并注入。 |
| 42～44 | `@PostMapping`、`@RequestBody` | 收到注册 POST 后，Spring MVC 将请求体中的 JSON 转换为 `UserLoginDTO`，然后调用 `register`。 |
| 45～47 | `isMissing` | 有字段为空就立即返回错误结果。方法体在文件末尾，注册和登录共用。 |
| 48～52 | `!userService.register(...)` | 业务层返回 `false` 表示重名，前面加 `!` 后进入错误分支。写入成功则调用无参 `Result.success()`。 |
| 54～59 | `login` 的两个参数 | 第一个参数装着 JSON 的账号密码，第二个参数是 Spring MVC 提供的当前 HTTP 请求。客户端只需要填写前两个字段。 |
| 61～65 | `userService.login(...)` | 调用业务层。得到 `null` 就返回统一提示，后面的会话代码不会执行。 |
| 67～68 | `request.getSession()` | 取得当前会话，还没有时由服务器创建。会话可以把同一客户端前后的请求关联起来。 |
| 69～70 | `changeSessionId`、`setAttribute` | 登录成功时更新会话编号。服务端以 `username` 为键，把已确认的账号存入会话，客户端通过 `JSESSIONID` Cookie 携带编号。 |
| 72～75 | `new UserLoginVO` | 从已匹配的用户中只拿账号，交给有参的 `Result.success`，最终出现在 `data.username`。 |
| 77～81 | `StringUtils.hasText` | 值为 `null`、空串或全是空白时返回 `false`。取反后用逻辑或连接，任一字段缺少内容就返回 `true`。 |

### 把小明的一次登录从头读到尾

1. JSON 里的 `username` 和 `password` 进入 `UserLoginDTO`。
2. 控制器调用 `userService.login(...)`，实际执行 `UserServiceImpl.login`。
3. 实现类把 `xiaoming` 交给 `UserMapper.getByUsername`。Mapper 读出账号和摘要，组装成 `User`。
4. `matches` 判断密码是否匹配。失败时业务层返回 `null`，控制器返回错误提示。
5. 匹配成功后控制器把账号放进会话，再创建只含账号的 `UserLoginVO`。
6. `Result.success(userLoginVO)` 把 VO 放到 `data`，Spring MVC 把整个结果写回 JSON。

账号文件和会话的寿命不同。前者保存在本机，重启后账号依然存在。默认会话保存在这次运行的服务器内存中，重启后需要重新登录。

**[第 10 课 · 沿着同一个账号读懂注册、登录和 14 个文件的引用代码](../10_注册登录数据流_14个文件的关联和引用代码.md)**

---

[上一课 · 注册怎么保存密码，登录又怎么比对？](08_手写练习逐行精讲_UserServiceImpl.java.md) · **[回到 S02 课程首页](../00_账号密码注册登录.md)**
