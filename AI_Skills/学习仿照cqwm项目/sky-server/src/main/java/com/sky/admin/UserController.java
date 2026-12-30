```java
// 管理用户的接口，与用户自己登录的接口分包。
        package com.sky.controller.admin;

// 编辑时接收 id 和 username。
import com.sky.dto.UserDTO;
// 新增账号复用已有注册表单。
import com.sky.dto.UserLoginDTO;
// 列表接收搜索词、页码和每页条数。
import com.sky.dto.UserPageQueryDTO;
// 用户详情来自业务层查询结果。
import com.sky.entity.User;
// 分页返回总数和本页记录。
import com.sky.result.PageResult;
// 所有管理接口复用统一响应。
import com.sky.result.Result;
// 复用注册和按编号查询的方法。
import com.sky.service.UserService;
// 向页面返回三项公开资料。
import com.sky.vo.UserLoginVO;
// 由 Spring 注入业务层实现。
import org.springframework.beans.factory.annotation.Autowired;
// 将账号唯一键冲突转为易读提示。
import org.springframework.dao.DuplicateKeyException;
// 判断表单是否只有空白。
import org.springframework.util.StringUtils;
// 下面的注解分别绑定请求方法、路径、参数、会话及响应。
import org.springframework.web.bind.annotation.*;

// 和 CQWM 两个 ShopController 一样，给同名控制器指定独立的 Bean 名。
@RestController("adminUserController")
@RequestMapping("/admin/user")
public class UserController {

    // 实际调用的是 UserServiceImpl。
    @Autowired
    private UserService userService;

    // 新增和编辑共用账号长度规则，与 user.username 的宽度一致。
    private boolean validUsername(String username) {
        return StringUtils.hasText(username) && username.trim().length() <= 64;
    }

    // 管理页提交账号和密码。注册成功只返回结果，账号重名返回提示。
    @PostMapping
    public Result<Void> save(@RequestBody UserLoginDTO userLoginDTO) {
        if (!validUsername(userLoginDTO.getUsername()) || !StringUtils.hasText(userLoginDTO.getPassword())) {
            return Result.error("请输入 1 到 64 个字符的账号和非空密码");
        }
        // 复用注册方法计算密码摘要，不改变管理员的登录会话。
        return userService.register(userLoginDTO) ? Result.success() : Result.error("账号已存在");
    }

    // 按账号分页。限制一次查询的条数，避免无界查询。
    @GetMapping("/page")
    public Result<PageResult> page(UserPageQueryDTO query) {
        if (query.getPage() < 1 || query.getPageSize() < 1 || query.getPageSize() > 100) {
            return Result.error("页码从 1 开始，每页可查 1 到 100 条");
        }
        // 去掉搜索词两端空格，空串由 XML 忽略。
        if (query.getUsername() != null) {
            query.setUsername(query.getUsername().trim());
        }
        return Result.success(userService.pageQuery(query));
    }

    // 点编辑时用路径里的编号查询最新资料，避免把密码摘要送到页面。
    @GetMapping("/{id}")
    public Result<UserLoginVO> getById(@PathVariable("id") Long id) {
        // 沿用上一课的按编号查询。
        User user = userService.getById(id);
        if (user == null) {
            return Result.error("用户不存在");
        }
        return Result.success(new UserLoginVO(user.getId(), user.getUsername(), user.getCreateTime()));
    }

    // 保存编辑结果。用主键定位用户，只允许改账号。
    @PutMapping
    public Result<Void> update(@RequestBody UserDTO userDTO) {
        if (userDTO.getId() == null || !validUsername(userDTO.getUsername())) {
            return Result.error("请选择用户并填写 1 到 64 个字符的账号");
        }
        userDTO.setUsername(userDTO.getUsername().trim());
        try {
            return userService.update(userDTO) ? Result.success() : Result.error("用户不存在");
        } catch (DuplicateKeyException duplicate) {
            return Result.error("账号已存在");
        }
    }

    // 按分类管理的方式读取 ?id=，用会话编号阻止删除当前管理员。
    @DeleteMapping
    public Result<Void> deleteById(@RequestParam("id") Long id, @SessionAttribute("userId") Long currentId) {
        if (id.equals(currentId)) {
            return Result.error("不能删除当前管理员");
        }
        return userService.deleteById(id) ? Result.success() : Result.error("用户不存在");
    }

}
