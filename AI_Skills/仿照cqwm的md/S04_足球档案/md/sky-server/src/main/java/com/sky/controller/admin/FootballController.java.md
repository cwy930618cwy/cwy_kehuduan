# FootballController

[打开文件](../../../../../../../../../../../../sky-server/src/main/java/com/sky/controller/admin/FootballController.java) · [操作入口](../../../../../../../../00_足球档案.md)

对照 CQWM 的 sky-server/src/main/java/com/sky/controller/admin/DishController.java，足球字段依据本项目需求新增。

Spring 在登录校验通过后调用。GET /admin/football/catalog 返回档案。GET /admin/football/matches 按 year、competitionId、page、pageSize 查询。POST /admin/football/matches 提交整场，返回编号。

在 IDEA 启动 SkyApplication 后打开比赛管理，选 1930 年世界杯，查看法国与墨西哥。可在控制器或服务方法上打断点，核对本场编号和双方名单。

相关文件　[FootballService](../../../../../../../../sky-server/src/main/java/com/sky/service/FootballService.java.md)
