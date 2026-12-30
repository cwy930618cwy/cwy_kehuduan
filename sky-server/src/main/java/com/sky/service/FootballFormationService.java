package com.sky.service;

import com.sky.dto.FootballMatchDTO;
import com.sky.entity.FootballFormation;
import com.sky.entity.FootballLineup;
import com.sky.mapper.FootballFormationMapper;
import com.sky.vo.FootballFormationVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FootballFormationService {
    private static final String FALLBACK = "4-4-2";
    private final FootballFormationMapper mapper;

    public List<FootballFormation> templates() {
        return mapper.templates().stream().filter(f -> FootballFormation.valid(f.getCode()))
                .collect(Collectors.toList());
    }

    public Set<String> codes() {
        return templates().stream().map(FootballFormation::getCode).collect(Collectors.toSet());
    }

    // 与比赛和首发一起提交。旧客户端未传阵型时，保留仍在本场的球队选择。
    public void save(FootballMatchDTO match) {
        Long id = match.getId();
        String home = selection(id, match.getHomeTeamId(), match.getHomeFormation());
        String away = selection(id, match.getAwayTeamId(), match.getAwayFormation());
        Set<String> allowed = codes();
        Assert.isTrue((home == null || allowed.contains(home)) && (away == null || allowed.contains(away)),
                "阵型不可用，请从列表重新选择");
        mapper.clear(id);
        if (home != null) mapper.insert(id, match.getHomeTeamId(), home);
        if (away != null) mapper.insert(id, match.getAwayTeamId(), away);
    }

    private String selection(Long matchId, Long teamId, FootballFormationVO form) {
        if (form == null) return mapper.selected(matchId, teamId);
        String code = form.getSelectedCode();
        return code == null || code.trim().isEmpty() ? null : code.trim();
    }

    public FootballFormationVO resolve(Long matchId, Long teamId, List<? extends FootballLineup> lineup,
                                       Set<String> codes) {
        String selected = mapper.selected(matchId, teamId);
        List<FootballLineup> starters = new ArrayList<>();
        for (FootballLineup p : lineup) {
            if (teamId.equals(p.getTeamId()) && Boolean.TRUE.equals(p.getStarter())) starters.add(p);
        }
        return arrange(selected, starters, codes);
    }

    // 三条线只能根据完整、明确的位置推算，不据此猜测双后腰等细分战术。
    static FootballFormationVO arrange(String selected, List<FootballLineup> starters, Set<String> codes) {
        int[] counts = new int[5];
        for (FootballLineup p : starters) counts[role(p)]++;
        String basic = counts[1] + "-" + counts[2] + "-" + counts[3];
        boolean known = selected != null && codes.contains(selected);
        boolean inferred = starters.size() == 11 && counts[0] == 1 && counts[4] == 0 && codes.contains(basic);
        String code = known ? selected : inferred ? basic : FALLBACK;
        String source = known ? "recorded" : inferred ? "inferred" : "default";

        List<List<Long>> rows = new ArrayList<>();
        for (String size : ("1-" + code).split("-")) {
            rows.add(new ArrayList<>(Collections.nCopies(Integer.parseInt(size), null)));
        }
        // 先给有明确位置的球员留位，同一条线保持后台名单顺序。
        List<FootballLineup> remaining = new ArrayList<>();
        for (FootballLineup p : starters) {
            int role = role(p);
            if (!place(rows, role, p.getPlayerId())) remaining.add(p);
        }
        for (FootballLineup p : remaining) {
            int role = role(p);
            if (role == 4 && place(rows, 0, p.getPlayerId())) continue;
            if (!place(rows, 2, p.getPlayerId()) && !place(rows, 1, p.getPlayerId())
                    && !place(rows, 3, p.getPlayerId())) place(rows, 0, p.getPlayerId());
        }
        return new FootballFormationVO(known ? selected : null, code, source, rows);
    }

    // 0 门将，1 后卫，2 中场，3 前锋，4 未知。
    private static int role(FootballLineup p) {
        String name = p.getPositionName();
        if (name == null) return 4;
        switch (name.trim().toUpperCase(Locale.ROOT)) {
            case "门将": case "守门员": case "GK": return 0;
            case "后卫": case "中卫": case "中后卫": case "左后卫": case "右后卫": case "边后卫":
            case "DF": case "CB": case "LB": case "RB": return 1;
            case "中场": case "中前卫": case "前卫": case "后腰": case "前腰": case "边前卫":
            case "MF": case "CM": case "DM": case "AM": case "CDM": case "CAM": case "LM": case "RM": return 2;
            case "前锋": case "中锋": case "边锋": case "左边锋": case "右边锋": case "影锋":
            case "FW": case "ST": case "LW": case "RW": case "CF": case "SS": return 3;
            default: return 4;
        }
    }

    private static boolean place(List<List<Long>> rows, int role, Long playerId) {
        for (int i = 0; i < rows.size(); i++) {
            int rowRole = i < 2 ? i : i == rows.size() - 1 ? 3 : 2;
            if (role != rowRole) continue;
            int free = rows.get(i).indexOf(null);
            if (free >= 0) {
                rows.get(i).set(free, playerId);
                return true;
            }
        }
        return false;
    }
}
