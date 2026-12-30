package com.sky.controller.user;

import com.sky.vo.FootballMatchVO;
import com.sky.vo.FootballPlayerVO;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.FootballArchiveService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

// 用户端只能浏览已发布资料，后台控制器保留登录限制。
@RestController("userFootballController")
@RequestMapping("/user/football")
@RequiredArgsConstructor
public class FootballController {
    // 注入客户端查询服务
    private final FootballArchiveService archive;

    // 按实际比赛日期筛选，支持跨年联赛
    @GetMapping("/matches")
    public Result<PageResult> matches(@RequestParam("year") int year,
            @RequestParam("competition") String competition,
            @RequestParam(value="page", defaultValue="1") int page) {
        if (year < 1930 || year > 9999 || page < 1 || page > 100000
                || competition.trim().isEmpty() || competition.length() > 80) {
            return Result.error("请检查年份、赛事和页码");
        }
        return Result.success(archive.matches(year, competition.trim(), page));
    }

    // 比赛不存在或被撤回时给出一致提示
    @GetMapping("/matches/{id}")
    public Result<FootballMatchVO> match(@PathVariable("id") Long id) {
        // 包含本场双方阵容
        FootballMatchVO match = archive.match(id);
        return match == null ? Result.error("比赛不存在或已撤回") : Result.success(match);
    }

    // 从本场阵容打开人物档案
    @GetMapping("/matches/{id}/players/{playerId}")
    public Result<FootballPlayerVO> player(@PathVariable("id") Long id, @PathVariable("playerId") Long playerId) {
        // 该场球员的介绍和参赛信息
        FootballPlayerVO player = archive.player(id, playerId);
        return player == null ? Result.error("本场暂无该球员资料") : Result.success(player);
    }
}
