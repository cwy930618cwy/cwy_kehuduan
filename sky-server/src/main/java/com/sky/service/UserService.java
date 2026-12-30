// service 包放业务接口。
package com.sky.service;
// 编辑账号只接收编号和新账号。
import com.sky.dto.UserDTO;
// 读取页码和搜索条件。
import com.sky.dto.UserPageQueryDTO;
// 复用 CQWM 的分页结果结构。
import com.sky.result.PageResult;

// 注册和登录共用同一种请求数据。
import com.sky.dto.UserLoginDTO;
// 用 User 表示数据库查到的用户。
import com.sky.entity.User;

// 控制器调用这些方法，具体步骤由 UserServiceImpl 实现。
public interface UserService {

    // 接收注册表单，保存成功返回 true，账号重复返回 false。
    boolean register(UserLoginDTO userLoginDTO);

    // 接收登录表单，密码匹配返回用户，失败返回 null。
    User login(UserLoginDTO userLoginDTO);

    // 接收会话里记住的用户编号，返回当前资料，找不到时返回 null。
    User getById(Long id);

    // 管理页传入条件，返回总数和当前页。
    PageResult pageQuery(UserPageQueryDTO userPageQueryDTO);

    // 目标存在时更新账号，重名由数据库唯一键拒绝。
    boolean update(UserDTO userDTO);

    // 删除成功返回 true，找不到目标返回 false。
    boolean deleteById(Long id);
}
