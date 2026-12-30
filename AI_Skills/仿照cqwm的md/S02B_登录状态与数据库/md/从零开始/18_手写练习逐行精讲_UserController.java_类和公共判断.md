# S02B · 18　搭好控制器，保留账号密码的空值判断

[手写目录](00_手写练习目录.md) · [你的手写文件](../../../../学习仿照cqwm项目/sky-server/src/main/java/com/sky/controller/user/UserController.java) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/controller/user/UserController.java) · [文件说明](../sky-server/src/main/java/com/sky/controller/user/UserController.java.md)

现在回到手写版的用户控制器。先保留控制器入口、注入的业务对象和两个请求共用的空值判断。后面的方法全部写在字段与 `isMissing` 之间。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\controller\user\UserController.java
```

1. 打开手写版 `sky-server → src → main → java → com.sky → controller → user → UserController.java`。
2. 你原来的手写文件开头有一行 Markdown 的代码围栏。Java 文件里从中文注释和 package 开始，前后的代码框标记都不用写进去。
3. 去掉旧的 IOException 导入，补上 `GetMapping`。HttpServletRequest 和 HttpSession 仍然从 javax.servlet.http 导入。
4. 这次分段重写这个手写文件。先按下面内容留好外框，旧的 register 和 login 接下来分别重写。类名不要出现两份。

## 先写类头、业务字段和 isMissing

```java
// 用户端的请求入口放在 controller.user 包。
package com.sky.controller.user;

// 接收账号和密码。
import com.sky.dto.UserLoginDTO;
// 表示查到的用户记录。
import com.sky.entity.User;
// 统一封装成功和失败的结果。
import com.sky.result.Result;
// 调用注册、登录和查询业务。
import com.sky.service.UserService;
// 只把允许展示的三个字段交给浏览器。
import com.sky.vo.UserLoginVO;
// 让 Spring 注入业务对象。
import org.springframework.beans.factory.annotation.Autowired;
// 判断输入是否有实际内容。
import org.springframework.util.StringUtils;
// 接收查询当前用户的 GET 请求。
import org.springframework.web.bind.annotation.GetMapping;
// 接收注册、登录和退出的 POST 请求。
import org.springframework.web.bind.annotation.PostMapping;
// 让 Spring MVC 把 JSON 转换为 Java 对象。
import org.springframework.web.bind.annotation.RequestBody;
// 声明四个接口共用的路径。
import org.springframework.web.bind.annotation.RequestMapping;
// 把方法返回的结果写入响应体。
import org.springframework.web.bind.annotation.RestController;
// 根据浏览器带来的会话编号查找会话。
import javax.servlet.http.HttpServletRequest;
// 在服务器上记住当前用户编号。
import javax.servlet.http.HttpSession;

// 完整地址由类路径和方法路径拼成。
@RestController
@RequestMapping("/user/user")
public class UserController {

    // Spring 注入 UserService 的实现对象 UserServiceImpl。
    @Autowired
    private UserService userService;

    // 接收注册或登录表单，任一字段为空或全是空白时返回 true。
    private boolean isMissing(UserLoginDTO userLoginDTO) {
        return !StringUtils.hasText(userLoginDTO.getUsername()) || !StringUtils.hasText(userLoginDTO.getPassword());
    }
}
```

## 逐行读懂

行号从上面这段代码的第一行算起，空行也计入。

| 行 | 看哪里 | 为什么这样写 |
| --- | --- | --- |
| 1～2 | `package com.sky.controller.user` | 与目录对应，专门放用户端控制器。 |
| 4～13 | `五个 com.sky 导入` | 依次引用 DTO、User、Result、UserService、UserLoginVO。Result 和 DTO 继续用 S02 的文件。 |
| 14～17 | `Autowired、StringUtils` | 注入业务对象，判断输入是否包含实际文字。 |
| 18～21 | `GetMapping、PostMapping` | 新增 GET 查询，保留注册、登录、退出使用的 POST。 |
| 22～27 | `RequestBody、RequestMapping、RestController` | 读取请求体，定义公共路径，让方法能直接返回 JSON。 |
| 28～31 | `HttpServletRequest、HttpSession` | 通过请求取得会话。本工程使用 javax.servlet.http。 |
| 33～36 | `@RequestMapping("/user/user")` | 这里写公共路径，两段 user 都要保留。下一课方法上再加 /register。 |
| 38～40 | `private UserService userService` | 声明成接口类型，执行时用上节课的实现对象。 |
| 42～45 | `private boolean isMissing` | 两个字段里只要有一个没有实际文字就返回 true。注册和登录都可使用。 |
| 46 | `}` | 这是控制器最外面的结束符，后面的代码必须放在它里面。 |

### 以后怎么找到插入位置？

```text
public class UserController {
    业务字段 userService
    ↓ 从这里开始补方法
    已写好的 isMissing
}
```

上面只是位置示意。下一课先把注册方法放到这个空位。

---

[上一课 · 把会话里的编号交给 Mapper](17_手写练习逐行精讲_UserServiceImpl.java_按编号查.md) · **[下一课 · 写注册接口，处理成功和重名](19_手写练习逐行精讲_UserController.java_注册.md)**
