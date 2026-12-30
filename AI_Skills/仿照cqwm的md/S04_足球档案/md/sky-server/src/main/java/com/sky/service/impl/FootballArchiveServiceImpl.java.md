# FootballArchiveServiceImpl.java

[打开文件](../../../../../../../../../../../../sky-server/src/main/java/com/sky/service/impl/FootballArchiveServiceImpl.java) · [操作入口](../../../../../../../../00_足球档案.md)

分层参考 CQWM 的 `sky-server/src/main/java/com/sky/service/impl/DishServiceImpl.java`，足球字段来自本项目。

调用 PageHelper 按每页 20 场读取。比赛与阵容在同一个只读事务加载，找不到已发布比赛时返回空值供控制器处理。

在 IDEA 启动 SkyApplication，打开[1930 年世界杯查询](http://127.0.0.1:8081/user/football/matches?year=1930&competition=世界杯)，可核对 total 和 records。

相关文件　[FootballArchiveService.java](../../../../../../../../sky-server/src/main/java/com/sky/service/FootballArchiveService.java.md) · [FootballArchiveMapper.java](../../../../../../../../sky-server/src/main/java/com/sky/mapper/FootballArchiveMapper.java.md)
