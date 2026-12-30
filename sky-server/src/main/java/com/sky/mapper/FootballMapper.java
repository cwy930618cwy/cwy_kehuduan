package com.sky.mapper;

import com.sky.dto.FootballMatchDTO;
import com.sky.entity.*;
import java.time.LocalDate;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.github.pagehelper.Page;

// MyBatis 通过同名 XML 操作六张足球表。
@Mapper
public interface FootballMapper {
    // 读取赛事选项
    List<FootballCompetition> competitions();
    // 插入赛事并回填编号
    void insertCompetition(FootballCompetition item);
    // 按编号修改赛事，返回命中数
    int updateCompetition(FootballCompetition item);

    // 读取届次选项
    List<FootballSeason> seasons();
    // 插入届次并回填编号
    void insertSeason(FootballSeason item);
    // 按编号修改届次，返回命中数
    int updateSeason(FootballSeason item);

    // 读取球队选项
    List<FootballTeam> teams();
    // 插入球队并回填编号
    void insertTeam(FootballTeam item);
    // 按编号修改球队，返回命中数
    int updateTeam(FootballTeam item);

    // 读取球员选项
    List<FootballPlayer> players();
    // 插入球员并回填编号
    void insertPlayer(FootballPlayer item);
    // 按编号修改球员，返回命中数
    int updatePlayer(FootballPlayer item);

    // 检查修改年份后是否有比赛落在届次范围之外
    int outsideSeason(FootballSeason season);
    // 保存比赛时读取届次并锁定，防止另一个请求同时修改年份
    FootballSeason lockSeason(@Param("id") Long id);
    // 分页筛选比赛
    Page<FootballMatchDTO> matches(@Param("year") Integer year, @Param("competitionId") Long competitionId);
    // 按编号查一场比赛
    FootballMatchDTO match(@Param("id") Long id);
    // 查同届同队在指定日期前的上场比赛
    Long previous(@Param("seasonId") Long seasonId, @Param("teamId") Long teamId, @Param("date") LocalDate date);
    // 查询整场阵容，传球队时仅查该队
    List<FootballLineup> lineup(@Param("matchId") Long matchId, @Param("teamId") Long teamId);
    // 新建比赛，回填编号
    void insertMatch(FootballMatchDTO match);
    // 版本匹配才允许更新
    int updateMatch(FootballMatchDTO match);
    // 清除当前比赛的旧阵容
    void clearLineup(@Param("id") Long id);
    // 写入当场双方球员
    void insertLineup(FootballMatchDTO match);
}
