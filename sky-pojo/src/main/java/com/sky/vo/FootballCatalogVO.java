package com.sky.vo;

import com.sky.entity.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

// 管理端选择框和资料编辑页共用的档案。
@Data
@AllArgsConstructor
public class FootballCatalogVO {
    // 赛事分类
    private List<FootballCompetition> competitions;
    // 所有届次
    private List<FootballSeason> seasons;
    // 球队资料
    private List<FootballTeam> teams;
    // 可重复选用的球员资料
    private List<FootballPlayer> players;
    // 两队共用同一套可选阵型
    private List<FootballFormation> formations;
}
