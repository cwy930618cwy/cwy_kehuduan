# FootballArchiveService.java

[打开文件](../../../../../../../../../../../sky-server/src/main/java/com/sky/service/FootballArchiveService.java) · [操作入口](../../../../../../../00_足球档案.md)

分层参考 CQWM 的 `sky-server/src/main/java/com/sky/service/DishService.java`，足球字段来自本项目。

控制器依赖这个接口，Spring 注入实现。matches 返回总数和记录，match 与 player 分别返回比赛和人物档案。

在 IDEA 启动 SkyApplication，打开[1930 年世界杯查询](http://127.0.0.1:8081/user/football/matches?year=1930&competition=世界杯)，可核对 total 和 records。

相关文件　[FootballController.java](../../../../../../../sky-server/src/main/java/com/sky/controller/user/FootballController.java.md) · [FootballArchiveServiceImpl.java](../../../../../../../sky-server/src/main/java/com/sky/service/impl/FootballArchiveServiceImpl.java.md)
