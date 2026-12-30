package com.sky.controller.admin;

import com.sky.dto.FootballMatchDTO;
import com.sky.entity.*;
import java.time.LocalDate;
import java.util.List;
import com.sky.result.PageResult;
import com.sky.vo.FootballCatalogVO;
import com.sky.result.Result;
import com.sky.service.FootballService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

// 复用 /admin/** 的登录校验，所有读写都经过业务层。
@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/football")
public class FootballController {
    // Spring 注入档案服务
    private final FootballService service;

    // 选择器与基础资料管理共用一个目录
    @GetMapping("/catalog")
    public Result<FootballCatalogVO> catalog() {
        return Result.success(service.catalog());
    }

    // 提交赛事表单
    @PostMapping("/competitions")
    public Result<Long> saveCompetition(@RequestBody FootballCompetition item) {
        return Result.success(service.saveCompetition(item));
    }

    // 提交届次表单
    @PostMapping("/seasons")
    public Result<Long> saveSeason(@RequestBody FootballSeason item) {
        return Result.success(service.saveSeason(item));
    }

    // 提交球队表单
    @PostMapping("/teams")
    public Result<Long> saveTeam(@RequestBody FootballTeam item) {
        return Result.success(service.saveTeam(item));
    }

    // 提交球员表单
    @PostMapping("/players")
    public Result<Long> savePlayer(@RequestBody FootballPlayer item) {
        return Result.success(service.savePlayer(item));
    }

    // 年份为空时可浏览全部比赛
    @GetMapping("/matches")
    public Result<PageResult> matches(@RequestParam(value="year", required=false) Integer year,
            @RequestParam(value="competitionId", required=false) Long competitionId,
            @RequestParam(value="page", defaultValue="1") int page,
            @RequestParam(value="pageSize", defaultValue="20") int pageSize) {
        return Result.success(service.matches(year, competitionId, page, pageSize));
    }

    // 点击比赛查看详情
    @GetMapping("/matches/{id}")
    public Result<FootballMatchDTO> match(@PathVariable("id") Long id) {
        return Result.success(service.match(id));
    }

    // 仅返回指定队的上一场名单
    @GetMapping("/previous")
    public Result<List<FootballLineup>> previous(@RequestParam("seasonId") Long seasonId,
            @RequestParam("teamId") Long teamId,
            @RequestParam("date") @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate date) {
        return Result.success(service.previous(seasonId, teamId, date));
    }

    // 提交比赛及阵容
    @PostMapping("/matches")
    public Result<Long> saveMatch(@RequestBody FootballMatchDTO match) {
        return Result.success(service.saveMatch(match));
    }

    // 在事务回滚后提示具体字段，不向页面泄露 SQL
    @ExceptionHandler(IllegalArgumentException.class)
    public Result<Void> invalid(IllegalArgumentException error) {
        return Result.error(error.getMessage());
    }

    // 同一场比赛、赛事、届次或球队不能重复录入
    @ExceptionHandler(DuplicateKeyException.class)
    public Result<Void> duplicate() {
        return Result.error("已有相同记录，请打开原档案编辑");
    }

    // 拒绝失效的关联编号或超长内容
    @ExceptionHandler(DataIntegrityViolationException.class)
    public Result<Void> invalidReference() {
        return Result.error("请检查资料长度、球队和球员是否有效");
    }
}
