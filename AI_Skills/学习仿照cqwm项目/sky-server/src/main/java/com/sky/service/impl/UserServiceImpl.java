```java
// impl 包放业务接口的具体实现。
        package com.sky.service.impl;

// 接收控制器传来的账号和密码。
import com.sky.dto.UserLoginDTO;
// 表示要保存或已查到的用户。
import com.sky.entity.User;
// 负责读写 MySQL 中的用户记录。
import com.sky.mapper.UserMapper;
// 规定注册和登录的方法签名。
import com.sky.service.UserService;
// 让 Spring 注入数据访问对象。
import org.springframework.beans.factory.annotation.Autowired;
// 让业务层识别数据库报告的账号重复。
import org.springframework.dao.DuplicateKeyException;
// 提供生成和比对密码摘要的方法。
import org.springframework.security.crypto.password.Pbkdf2PasswordEncoder;
// 把业务实现类交给 Spring 创建。
import org.springframework.stereotype.Service;
// 编辑账号只接收编号和新账号。
import com.sky.dto.UserDTO;
// 读取页码和搜索条件。
import com.sky.dto.UserPageQueryDTO;
// 复用 CQWM 的分页结果结构。
import com.sky.result.PageResult;
// 每条公开资料只含编号、账号和注册时间。
import com.sky.vo.UserLoginVO;
// 读取 MyBatis 分页结果。
import com.github.pagehelper.Page;
// 设置紧随其后的查询所用的页码和条数。
import com.github.pagehelper.PageHelper;
// 复制同名的编号和账号。
import org.springframework.beans.BeanUtils;

// Spring 创建这个对象，控制器调用 UserService 时执行这里的代码。
@Service
public class UserServiceImpl implements UserService {

    // Spring 注入同一个 UserMapper，供注册和登录共用。
    @Autowired
    private UserMapper userMapper;

    // 使用 16 字节随机盐、60 万次迭代和 256 位摘要，空字符串表示不额外加密钥。
    private final Pbkdf2PasswordEncoder passwordEncoder = new Pbkdf2PasswordEncoder("", 16, 600000, 256);

    // Spring 创建服务时调用无参构造方法，为注册和登录选定同一种算法。
    public UserServiceImpl() {
        passwordEncoder.setAlgorithm(Pbkdf2PasswordEncoder.SecretKeyFactoryAlgorithm.PBKDF2WithHmacSHA256);
    }

    // 控制器传入注册信息。保存成功返回 true，重名返回 false。
    @Override
    public boolean register(UserLoginDTO userLoginDTO) {
        // 去掉账号首尾空格，保留密码原样。
        String username = userLoginDTO.getUsername().trim();
        // 注册时调用 encode，生成用于以后比对的字符串。
        String passwordHash = passwordEncoder.encode(userLoginDTO.getPassword());
        // 把账号和摘要组成一条记录。
        User user = new User();
        user.setUsername(username);
        user.setPasswordHash(passwordHash);
        try {
            userMapper.insert(user);
            return true;
        } catch (DuplicateKeyException duplicate) {
            // 数据库用唯一键保证同名账号只能注册一次。
            return false;
        }
    }

    // 控制器传入登录信息。匹配返回已保存的用户，否则返回 null。
    @Override
    public User login(UserLoginDTO userLoginDTO) {
        // 按注册时相同的规则处理账号，再查找对应的记录。
        User user = userMapper.getByUsername(userLoginDTO.getUsername().trim());
        // 没有这个账号，或者输入的密码与已保存的摘要不匹配。
        if (user == null || !passwordEncoder.matches(userLoginDTO.getPassword(), user.getPasswordHash())) {
            return null;
        }
        return user;
    }

    // 控制器传入会话里的编号，按编号读取最新资料，用户不存在时返回 null。
    @Override
    public User getById(Long id) {
        return userMapper.getById(id);
    }

    // 管理端查询账号。分页设置要紧挨着目标查询。
    @Override
    public PageResult pageQuery(UserPageQueryDTO userPageQueryDTO) {
        // 让 PageHelper 计算总数并限制本次查询返回的记录。
        PageHelper.startPage(userPageQueryDTO.getPage(), userPageQueryDTO.getPageSize());
        // 取回当前页的公开资料和总数。
        Page<UserLoginVO> page = userMapper.pageQuery(userPageQueryDTO);
        return new PageResult(page.getTotal(), page.getResult());
    }

    // 接收编辑表单，返回是否匹配到目标。重名异常交给管理端处理。
    @Override
    public boolean update(UserDTO userDTO) {
        // 编辑 DTO 只有 id、username，复制到实体后交给 Mapper。
        User user = new User();
        BeanUtils.copyProperties(userDTO, user);
        return userMapper.update(user) == 1;
    }

    // 只接收控制器允许删除的编号，删除一行才报告成功。
    @Override
    public boolean deleteById(Long id) {
        return userMapper.deleteById(id) == 1;
    }
}