# S03 · 19　区分登录人和管理员

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/interceptor/AdminSessionInterceptor.java) · [文件说明](../sky-server/src/main/java/com/sky/interceptor/AdminSessionInterceptor.java.md)

**只允许指定账号访问管理接口**　S02B 登录成功会保存 userId。管理页还要知道这个编号是不是本机允许的管理员。管理判断统一写在拦截器里。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\interceptor\AdminSessionInterceptor.java
```

1. 在手写区展开 `sky-server → src → main → java → com → sky → interceptor`。缺少哪一级目录就在它的上一级右击 **新建 → 目录**，只填缺少的名字。
2. 右击最后一级目录，选 **新建 → 文件**，输入 `AdminSessionInterceptor.java`。如果用「新建 → Java 类」，只保留一份 package、类声明和最后的大括号。
3. 写下面的包名、导入和类骨架。最后单独一行的 `}` 是类结尾，后续方法都写在它前面。

## 这次只写这一段

```java
// 管理端接口统一在这里判断身份。
package com.sky.interceptor;

// 复用 Spring Boot 配置好的 JSON 转换器。
import com.fasterxml.jackson.databind.ObjectMapper;
// 和控制器使用同一个返回格式。
import com.sky.result.Result;
// 注入 JSON 转换器。
import org.springframework.beans.factory.annotation.Autowired;
// 从本机配置读取允许管理用户的编号。
import org.springframework.beans.factory.annotation.Value;
// 注册成 Spring 组件。
import org.springframework.stereotype.Component;
// Spring MVC 在进入控制器之前调用拦截器。
import org.springframework.web.servlet.HandlerInterceptor;
// 读取浏览器对应的会话。
import javax.servlet.http.HttpServletRequest;
// 返回状态码和提示。
import javax.servlet.http.HttpServletResponse;
// 读取上节课登录时保存的 userId。
import javax.servlet.http.HttpSession;
// 写响应失败时交给容器处理。
import java.io.IOException;

// CQWM 在管理端核对员工令牌，本机练习沿用 S02B 的 Session。
@Component
public class AdminSessionInterceptor implements HandlerInterceptor {

    // 只允许本机明确指定的现有用户，默认 0 表示尚未授权。
    @Value("${CWY_ADMIN_USER_ID:0}")
    private long adminUserId;

    // 把拒绝原因写成与其他接口一致的 JSON。
    @Autowired
    private ObjectMapper objectMapper;
}
```

## 逐行读懂

表中行号对照上方链接里的完成版 `AdminSessionInterceptor.java` 第 1～35 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 1～9 | interceptor 是拦截器包。ObjectMapper 把拒绝原因写成 JSON，Result 沿用上一课。 |
| 10～23 | @Value 读配置，HandlerInterceptor 定义拦截位置。request 用来找会话，response 用来给浏览器答复。 |
| 25～27 | @Component 让 Spring 创建它。CQWM 使用员工令牌，这里适配上一课的 Session。 |
| 29～31 | CWY_ADMIN_USER_ID 是本机选定的已有编号。冒号后的 0 是没有配置时的默认值，此时没有人能访问管理接口。 |
| 33～35 | 注入已有的 JSON 转换器，免去自己拼字符串。 |

**把它放进这次操作里看**　假设你已登录的 ID 为 3，准备编辑小明的 ID 为 7。管理员设置里填 3，编辑表单里传 7。这里仅讲代码，授权操作见完成版首页。

**对照出处**　[JwtTokenAdminInterceptor.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/interceptor/JwtTokenAdminInterceptor.java)

---

[上一课 · 把删除行数翻译成成功或失败](18_手写练习逐行精讲_UserServiceImpl.java_把删除行数翻译成成功或失败.md) · **[下一课 · 进管理接口前先判断身份](20_手写练习逐行精讲_AdminSessionInterceptor.java_进管理接口前先判断身份.md)**
