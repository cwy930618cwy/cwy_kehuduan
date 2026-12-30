// mapper 包是业务层访问数据库的入口。
package com.sky.mapper;
// 接收分页条件。
import com.sky.dto.UserPageQueryDTO;
// 每行只返回三项公开资料。
import com.sky.vo.UserLoginVO;
// PageHelper 为查询结果附加总记录数。
import com.github.pagehelper.Page;

// 用 User 接收查询结果或传入待保存的账号。
import com.sky.entity.User;
// 标记 MyBatis 要为这个接口生成实现对象。
import org.apache.ibatis.annotations.Mapper;
// 给 SQL 中使用的参数命名。
import org.apache.ibatis.annotations.Param;

// MyBatis 根据接口全名找到 UserMapper.xml，再根据方法名选择 SQL。
@Mapper
public interface UserMapper {

    // 注册时插入账号和密码摘要。账号重复时数据库触发唯一键异常。
    void insert(User user);

    // 登录时根据账号读取含密码摘要的记录，没有找到就返回 null。
    User getByUsername(@Param("username") String username);

    // 刷新页面时根据会话中的编号查用户资料，没有找到就返回 null。
    User getById(@Param("id") Long id);

    // 按账号筛选用户，返回带总数的当前页。
    Page<UserLoginVO> pageQuery(UserPageQueryDTO userPageQueryDTO);

    // 按编号修改账号，返回匹配的记录数。
    int update(User user);

    // 删除指定编号的一行，返回删除条数。
    int deleteById(@Param("id") Long id);
}
