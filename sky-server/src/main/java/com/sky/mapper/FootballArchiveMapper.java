package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.vo.FootballMatchVO;
import com.sky.vo.FootballPlayerVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

// 面向浏览者的查询，仅访问已经发布的比赛。
@Mapper
public interface FootballArchiveMapper {
    // 按自然年和赛事名称取比赛列表
    Page<FootballMatchVO> matches(@Param("year") int year, @Param("competition") String competition);

    // 读取单场赛况
    FootballMatchVO match(@Param("id") Long id);

    // 读取该场比赛的球员和身份
    List<FootballPlayerVO> lineup(@Param("matchId") Long matchId);

    // 限定比赛和球员，支持将来按年份换头像
    FootballPlayerVO player(@Param("matchId") Long matchId, @Param("playerId") Long playerId);
}
