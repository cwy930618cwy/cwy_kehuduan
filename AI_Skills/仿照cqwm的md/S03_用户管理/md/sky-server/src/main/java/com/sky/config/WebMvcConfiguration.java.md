# S03 · WebMvcConfiguration.java 怎样参与用户管理？

[完成版入口](../../../../../../../00_用户管理.md) · [打开项目源码](../../../../../../../../../../../sky-server/src/main/java/com/sky/config/WebMvcConfiguration.java) · [手写目录](../../../../../../../从零开始/00_手写练习目录.md)

`sky-server/src/main/java/com/sky/config/WebMvcConfiguration.java`

告诉 Spring MVC 哪些请求先交给管理拦截器。配置类只注册一次，请求每次都会检查。

## 对照 CQWM

[WebMvcConfiguration.java](../../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/config/WebMvcConfiguration.java)

参考 WebMvcConfiguration 的 addInterceptors 和 /admin/**。原工程还放行员工登录。本课登录在 /user/user/login，并保留默认静态文件映射。

## 从哪里进入

在 IDEA 中使用「导航 → 文件」，按上面的模块路径打开 `WebMvcConfiguration.java`。浏览器打开 /users.html 时可以取得页面结构。随后加载数据要请求 /admin/user/page，此时才检查管理权限。

**关联文件**　[AdminSessionInterceptor.java](../interceptor/AdminSessionInterceptor.java.md) → [UserController.java](../controller/admin/UserController.java.md) → [users.html](../../../../resources/static/users.html.md)

## 按代码顺序读

### [22　只拦住管理端请求](../../../../../../../从零开始/22_手写练习逐行精讲_WebMvcConfiguration.java_只拦住管理端请求.md)

写完拦截器还要告诉 Spring，它应该处理哪些路径。

- 第 1～13 行　引入管理拦截器和 Spring MVC 的注册工具。
- 第 15～17 行　@Configuration 标记配置类。实现 WebMvcConfigurer 以保留 S02B 默认静态首页。
- 第 19～21 行　注入上一步的拦截器。
- 第 23～28 行　注册一次，/admin/** 覆盖管理接口。S02B 通过 /user/user/login 登录，不需要把它从管理路径排除。

/admin/user/page 会检查权限，/user/user/login 仍能先登录。即使用户直接请求删除接口也要经过这一步。
