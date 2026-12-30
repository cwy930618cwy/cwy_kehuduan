# S03 · AdminSessionInterceptor.java 怎样参与用户管理？

[完成版入口](../../../../../../../00_用户管理.md) · [打开项目源码](../../../../../../../../../../../sky-server/src/main/java/com/sky/interceptor/AdminSessionInterceptor.java) · [手写目录](../../../../../../../从零开始/00_手写练习目录.md)

`sky-server/src/main/java/com/sky/interceptor/AdminSessionInterceptor.java`

每次访问管理接口时，Spring MVC 先调用 `preHandle`。本机默认检查登录会话和账号是否存在。开启 `CWY_REQUIRE_ADMIN_ID` 后才会核对管理员编号。

## 对照 CQWM

[JwtTokenAdminInterceptor.java](../../../../../../../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/interceptor/JwtTokenAdminInterceptor.java)

参考 JwtTokenAdminInterceptor 在 Controller 前检查身份的做法。当前项目采用 Session，沿用 S02B，未引入员工登录和 JWT。

## 从哪里进入

在 IDEA 中使用「导航 → 文件」，按上面的模块路径打开 `AdminSessionInterceptor.java`。会话来自登录控制器。HTTP 401 提示先登录，403 表示启用了编号校验且当前账号未获授权。

**关联文件**　[WebMvcConfiguration.java](../config/WebMvcConfiguration.java.md) → [UserController.java](../controller/admin/UserController.java.md) → [users.js](../../../../resources/static/users.js.md)

## 按代码顺序读

### [19　区分登录人和管理员](../../../../../../../从零开始/19_手写练习逐行精讲_AdminSessionInterceptor.java_区分登录人和管理员.md)

S02B 登录成功会保存 userId。管理判断统一写在拦截器里。下面的行号对应本机完成版，手写练习演示的是开启管理员限制时的判断。

- 第 1～25 行　引入查询用户的 UserService、JSON 转换器、响应类型和 MVC 拦截器接口。
- 第 27～29 行　@Component 让 Spring 创建它。CQWM 使用员工令牌，这里适配上一课的 Session。
- 第 31～37 行　从 [application.yml](../../../../resources/application.yml.md) 取校验开关，另读 `CWY_ADMIN_USER_ID`。开启校验却没有指定正数编号时拒绝访问。
- 第 39～45 行　注入已有的用户服务和 JSON 转换器。

假设你已登录的 ID 为 3，准备编辑小明的 ID 为 7。编辑表单里传 7。仅在启用管理员限制时，需要把自己的编号 3 配到后端。

### [20　进管理接口前先判断身份](../../../../../../../从零开始/20_手写练习逐行精讲_AdminSessionInterceptor.java_进管理接口前先判断身份.md)

谁都能在地址栏输入 users.html。能否看到用户数据由后端决定，单靠隐藏按钮不够。

- 第 47～54 行　MVC 在调用目标方法之前执行 preHandle。getSession(false) 只找已有会话，从中取出登录时保存的 userId。
- 第 55～62 行　没有编号或数据库里已经查不到该账号时返回 401。账号被删除时还会让旧会话失效。
- 第 63～66 行　本机默认关闭编号校验，到这里就可以进入控制器。
- 第 67～74 行　开启校验时，缺少有效管理员编号或登录编号不匹配会返回 403。匹配才会进入控制器。

会话里是 8，本机只允许 3，就算地址里写 `id=3` 也没有管理权限。

### [21　把拒绝原因交给网页](../../../../../../../从零开始/21_手写练习逐行精讲_AdminSessionInterceptor.java_把拒绝原因交给网页.md)

拦截器提前结束后，Controller 不会执行。谁来写响应？这时要由拦截器自己写。

- 第 76～77 行　status 是 HTTP 状态码，message 是给用户看的提示。
- 第 78～79 行　设置状态和 UTF-8 JSON 格式，浏览器能按正确编码读取中文。
- 第 80 行　把 Result.error(message) 写到响应，和之前一样有 code、msg、data。
- 第 81～82 行　把 false 传回 preHandle，停止这次处理。

HTTP 403 是访问被拒绝。返回体里的 code 为 0，页面把 msg 放在提示区。
