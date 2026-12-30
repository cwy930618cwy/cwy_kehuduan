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

    // 浏览器提交注册表单。返回成功、输入不完整或重名提示，注册后仍需登录。
    @PostMapping("/register")
    public Result<Void> register(@RequestBody UserLoginDTO userLoginDTO) {
        if (isMissing(userLoginDTO)) {
            return Result.error("账号和密码不能为空");
        }
        if (userLoginDTO.getUsername().trim().length() > 64) {
            return Result.error("账号最多 64 个字符");
        }
        if (!userService.register(userLoginDTO)) {
            return Result.error("账号已存在");
        }
        return Result.success();
    }

    // 浏览器提交账号密码。密码正确时记住用户编号并返回资料，失败时返回提示。
    @PostMapping("/login")
    public Result<UserLoginVO> login(@RequestBody UserLoginDTO userLoginDTO, HttpServletRequest request) {
        if (isMissing(userLoginDTO)) {
            return Result.error("账号和密码不能为空");
        }
        // 登录时按照表单里的账号查库，并比对密码。
        User user = userService.login(userLoginDTO);
        if (user == null) {
            return Result.error("账号或密码错误");
        }

        // 登录成功后创建或取得会话，更换会话编号，在服务器上记住用户 ID。
        HttpSession session = request.getSession();
        request.changeSessionId();
        session.setAttribute("userId", user.getId());
        return Result.success(toVO(user));
    }

    // 刷新时浏览器只需带上会话 Cookie。没有有效会话就返回提示，有会话就查最新资料。
    @GetMapping("/me")
    public Result<UserLoginVO> me(HttpServletRequest request) {
        // false 表示只取已有会话，未登录时不创建新会话。
        HttpSession session = request.getSession(false);
        // 只用后端在登录时写入的编号，不接收前端指定的用户 ID。
        Long userId = session == null ? null : (Long) session.getAttribute("userId");
        if (userId == null) {
            return Result.error("请先登录");
        }
        // 按主键查库。如果账号已经不存在，这次登录也随之失效。
        User user = userService.getById(userId);
        if (user == null) {
            session.invalidate();
            return Result.error("请先登录");
        }
        return Result.success(toVO(user));
    }

    // 浏览器发起退出。让当前会话失效，保留数据库里的账号，重复退出仍返回成功。
    @PostMapping("/logout")
    public Result<Void> logout(HttpServletRequest request) {
        // 获取当前浏览器已有的会话。
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return Result.success();
    }

    // 登录和查询共用此方法，从查到的 User 中只取可展示的字段。
    private UserLoginVO toVO(User user) {
        return new UserLoginVO(user.getId(), user.getUsername(), user.getCreateTime());
    }

    // 接收注册或登录表单，任一字段为空或全是空白时返回 true。
    private boolean isMissing(UserLoginDTO userLoginDTO) {
        return !StringUtils.hasText(userLoginDTO.getUsername()) || !StringUtils.hasText(userLoginDTO.getPassword());
    }
}
