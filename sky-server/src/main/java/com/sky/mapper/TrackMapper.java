// mapper 包是业务层访问数据库的入口。
package com.sky.mapper;

// 用 Track 接收查询结果。
import com.sky.entity.Track;
// 标记 MyBatis 要为这个接口生成实现对象。
import org.apache.ibatis.annotations.Mapper;
// 给 SQL 中使用的参数命名。
import org.apache.ibatis.annotations.Param;

// MyBatis 根据接口全名找到 TrackMapper.xml，再根据方法名选择 SQL。
@Mapper
public interface TrackMapper {

    // 按物流单号查最新一条轨迹，查不到时返回 null。
    Track getByNumber(@Param("number") String number);
}
