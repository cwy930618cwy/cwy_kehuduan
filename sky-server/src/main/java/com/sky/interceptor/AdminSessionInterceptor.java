// 管理端接口统一在这里判断身份。
package com.sky.interceptor;

// 复用 Spring Boot 配置好的 JSON 转换器。
import com.fasterxml.jackson.databind.ObjectMapper;
// 和控制器使用同一个返回格式。
import com.sky.result.Result;
// 确认会话对应的账号仍然存在。
import com.sky.service.UserService;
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

    // 本机练习可在 application.yml 关闭编号校验。缺少配置时仍要求指定管理员。
    @Value("${cwy.admin.require-admin-id:true}")
    private boolean requireAdminId;

    // 开启编号校验后，默认 0 表示尚未授权。
    @Value("${CWY_ADMIN_USER_ID:0}")
    private long adminUserId;

    // 复用登录页查询当前用户的方法。
    @Autowired
    private UserService userService;

    // 把拒绝原因写成与其他接口一致的 JSON。
    @Autowired
    private ObjectMapper objectMapper;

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
        // 另一个登录用户可能已删除这个账号，旧会话不能继续管理用户。
        if (userService.getById(userId) == null) {
            session.invalidate();
            return reject(response, 401, "请先登录");
        }
        // 本机联调只要求登录，以下管理员编号判断留给恢复限制时使用。
        if (!requireAdminId) {
            return true;
        }
        if (adminUserId <= 0) {
            return reject(response, 403, "尚未设置管理员，请在本机配置 CWY_ADMIN_USER_ID");
        }
        if (userId != adminUserId) {
            return reject(response, 403, "当前账号没有管理权限");
        }
        return true;
    }

    // 将 HTTP 状态和业务提示一起返回给网页，IO 错误向上抛出。
    private boolean reject(HttpServletResponse response, int status, String message) throws IOException {
        response.setStatus(status);
        response.setContentType("application/json;charset=UTF-8");
        objectMapper.writeValue(response.getWriter(), Result.error(message));
        return false;
    }
}
