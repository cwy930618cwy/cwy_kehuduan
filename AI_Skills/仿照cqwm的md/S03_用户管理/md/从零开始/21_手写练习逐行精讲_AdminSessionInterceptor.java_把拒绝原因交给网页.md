# S03 · 21　把拒绝原因交给网页

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/interceptor/AdminSessionInterceptor.java) · [文件说明](../sky-server/src/main/java/com/sky/interceptor/AdminSessionInterceptor.java.md)

**只允许指定账号访问管理接口**　拦截器提前结束后，Controller 不会执行。谁来写响应？这时要由拦截器自己写。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\interceptor\AdminSessionInterceptor.java
```

1. 展开 `sky-server → src → main → java → com → sky → interceptor`，双击 `AdminSessionInterceptor.java`。
2. 在 AdminSessionInterceptor.java 里定位最后一个顶格的 `}`，在它前面另起一行。下面这段写在类或接口内部，不能放进上一个方法里。

## 这次只写这一段

```java
    // 将 HTTP 状态和业务提示一起返回给网页，IO 错误向上抛出。
    private boolean reject(HttpServletResponse response, int status, String message) throws IOException {
        response.setStatus(status);
        response.setContentType("application/json;charset=UTF-8");
        objectMapper.writeValue(response.getWriter(), Result.error(message));
        return false;
    }
```

## 逐行读懂

表中行号对照上方链接里的完成版 `AdminSessionInterceptor.java` 第 57～63 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 57～58 | status 是 HTTP 状态码，message 是给用户看的提示。 |
| 59～60 | 设置状态和 UTF-8 JSON 格式，浏览器能按正确编码读取中文。 |
| 61 | 把 Result.error(message) 写到响应，和之前一样有 code、msg、data。 |
| 62～63 | 把 false 传回 preHandle，停止这次处理。 |

**把它放进这次操作里看**　HTTP 403 是访问被拒绝。返回体里的 code 为 0，页面把 msg 放在提示区。

**对照出处**　[JwtTokenAdminInterceptor.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/interceptor/JwtTokenAdminInterceptor.java)

---

[上一课 · 进管理接口前先判断身份](20_手写练习逐行精讲_AdminSessionInterceptor.java_进管理接口前先判断身份.md) · **[下一课 · 只拦住管理端请求](22_手写练习逐行精讲_WebMvcConfiguration.java_只拦住管理端请求.md)**
