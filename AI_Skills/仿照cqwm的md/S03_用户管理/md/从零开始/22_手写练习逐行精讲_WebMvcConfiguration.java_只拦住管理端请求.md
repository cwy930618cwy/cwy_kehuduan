# S03 · 22　只拦住管理端请求

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/config/WebMvcConfiguration.java) · [文件说明](../sky-server/src/main/java/com/sky/config/WebMvcConfiguration.java.md)

**只允许指定账号访问管理接口**　写完拦截器还要告诉 Spring，它应该处理哪些路径。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\config\WebMvcConfiguration.java
```

1. 在手写区展开 `sky-server → src → main → java → com → sky → config`。缺少哪一级目录就在它的上一级右击 **新建 → 目录**，只填缺少的名字。
2. 右击最后一级目录，选 **新建 → 文件**，输入 `WebMvcConfiguration.java`。如果用「新建 → Java 类」，只保留一份 package、类声明和最后的大括号。
3. 把下面这份完整文件写进去。

## 这次只写这一段

```java
// MVC 配置放在 config 包。
package com.sky.config;

// 复用已经交给 Spring 管理的管理端拦截器。
import com.sky.interceptor.AdminSessionInterceptor;
// 让 Spring 注入拦截器。
import org.springframework.beans.factory.annotation.Autowired;
// 启动时加载此配置。
import org.springframework.context.annotation.Configuration;
// 用注册表指定拦截范围。
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
// 保留 Spring Boot 默认的静态页面映射。
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// 为管理接口添加身份判断，登录页和用户端接口仍按上一课运行。
@Configuration
public class WebMvcConfiguration implements WebMvcConfigurer {

    // Spring 提供已读入管理员编号的实例。
    @Autowired
    private AdminSessionInterceptor adminSessionInterceptor;

    // MVC 启动时注册一次，请求到达 /admin/ 下的接口时执行。
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(adminSessionInterceptor).addPathPatterns("/admin/**");
    }
}
```

## 逐行读懂

表中行号对照上方链接里的完成版 `WebMvcConfiguration.java` 第 1～28 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 1～13 | 引入管理拦截器和 Spring MVC 的注册工具。 |
| 15～17 | @Configuration 标记配置类。实现 WebMvcConfigurer 以保留 S02B 默认静态首页。 |
| 19～21 | 注入上一步的拦截器。 |
| 23～28 | 注册一次，/admin/** 覆盖管理接口。S02B 通过 /user/user/login 登录，不需要把它从管理路径排除。 |

**把它放进这次操作里看**　/admin/user/page 会检查权限，/user/user/login 仍能先登录。即使用户直接请求删除接口也要经过这一步。

**对照出处**　[WebMvcConfiguration.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/config/WebMvcConfiguration.java)

---

[上一课 · 把拒绝原因交给网页](21_手写练习逐行精讲_AdminSessionInterceptor.java_把拒绝原因交给网页.md) · **[下一课 · 在 admin 包另建 UserController](23_手写练习逐行精讲_UserController.java_在 admin 包另建 UserController.md)**
