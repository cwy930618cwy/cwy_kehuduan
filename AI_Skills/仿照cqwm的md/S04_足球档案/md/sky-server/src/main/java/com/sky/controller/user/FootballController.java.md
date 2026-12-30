# FootballController.java

[打开文件](../../../../../../../../../../../../sky-server/src/main/java/com/sky/controller/user/FootballController.java) · [操作入口](../../../../../../../../00_足球档案.md)

分层参考 CQWM 的 `sky-server/src/main/java/com/sky/controller/user/DishController.java`，足球字段来自本项目。

用户端仅提供 GET 读取。按 year、competition 和 page 翻页，比赛与球员详情从路径接收编号。返回统一的 Result，找不到资料时使用业务错误提示。

在 IDEA 启动 SkyApplication，打开[1930 年世界杯查询](http://127.0.0.1:8081/user/football/matches?year=1930&competition=世界杯)，可核对 total 和 records。

相关文件　[FootballArchiveService.java](../../../../../../../../sky-server/src/main/java/com/sky/service/FootballArchiveService.java.md) · [FootballMatchVO.java](../../../../../../../../sky-pojo/src/main/java/com/sky/vo/FootballMatchVO.java.md)
