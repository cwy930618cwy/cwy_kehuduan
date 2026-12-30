# S03 · 20　进管理接口前先判断身份

[手写目录](00_手写练习目录.md) · [完成版源码](../../../../../sky-server/src/main/java/com/sky/interceptor/AdminSessionInterceptor.java) · [文件说明](../sky-server/src/main/java/com/sky/interceptor/AdminSessionInterceptor.java.md)

**只允许指定账号访问管理接口**　谁都能在地址栏输入 users.html。能否看到用户数据由后端决定，单靠隐藏按钮不够。

## 在 IDEA 里写在哪里

```text
E:\kehuduan\cwy_kehuduan\AI_Skills\学习仿照cqwm项目\sky-server\src\main\java\com\sky\interceptor\AdminSessionInterceptor.java
```

1. 展开 `sky-server → src → main → java → com → sky → interceptor`，双击 `AdminSessionInterceptor.java`。
2. 在 AdminSessionInterceptor.java 里定位最后一个顶格的 `}`，在它前面另起一行。下面这段写在类或接口内部，不能放进上一个方法里。

## 这次只写这一段

```java
    // 每次管理请求都从服务器会话取编号。返回 false 时不会进入目标方法。
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response,
                             Object handler) throws IOException {
        // 不为未登录的访问者创建新会话。
        HttpSession session = request.getSession(false);
        // 只信任登录成功时写入的编号。
        Long userId = session == null ? null : (Long) session.getAttribute("userId");
        if (userId == null) {
            return reject(response, 401, "请先登录");
        }
        if (adminUserId <= 0) {
            return reject(response, 403, "尚未设置管理员，请在本机配置 CWY_ADMIN_USER_ID");
        }
        if (userId != adminUserId) {
            return reject(response, 403, "当前账号没有管理权限");
        }
        return true;
    }
```

## 逐行读懂

表中行号对照上方链接里的完成版 `AdminSessionInterceptor.java` 第 37～55 行。手写文件的空行可以不同，按名字定位即可。

| 完成版行号 | 这几行在做什么，为什么写在这里 |
| --- | --- |
| 37～40 | MVC 在执行目标方法之前调用 preHandle。request 是请求，response 是回复，handler 指向将要调用的处理器。 |
| 41～44 | getSession(false) 只找已有会话，从中取出登录时保存的 userId。 |
| 45～47 | 没有编号就返回 401，提示登录。 |
| 48～53 | 没指定管理员、或者登录编号不同都会返回 403。先排除了 null，再比较 Long 和 long。 |
| 54～55 | 返回 true 才继续到控制器。下面一课把 reject 补上。 |

**把它放进这次操作里看**　会话里是 8，本机只允许 3，就算地址里写 `id=3` 也没有管理权限。

**对照出处**　[JwtTokenAdminInterceptor.java](../../../../../../cwy_java_cqwm/sky-server/src/main/java/com/sky/interceptor/JwtTokenAdminInterceptor.java)

---

[上一课 · 区分登录人和管理员](19_手写练习逐行精讲_AdminSessionInterceptor.java_区分登录人和管理员.md) · **[下一课 · 把拒绝原因交给网页](21_手写练习逐行精讲_AdminSessionInterceptor.java_把拒绝原因交给网页.md)**
