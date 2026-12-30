package com.sky.mapper;

import com.sky.entity.FootballFormation;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface FootballFormationMapper {
    @Select("SELECT code, category FROM football_formation ORDER BY sort_order, code")
    List<FootballFormation> templates();

    @Select("SELECT code FROM football_match_formation WHERE match_id=#{matchId} AND team_id=#{teamId}")
    String selected(@Param("matchId") Long matchId, @Param("teamId") Long teamId);

    @Delete("DELETE FROM football_match_formation WHERE match_id=#{matchId}")
    void clear(@Param("matchId") Long matchId);

    @Insert("INSERT INTO football_match_formation (match_id, team_id, code) VALUES (#{matchId}, #{teamId}, #{code})")
    void insert(@Param("matchId") Long matchId, @Param("teamId") Long teamId, @Param("code") String code);
}
