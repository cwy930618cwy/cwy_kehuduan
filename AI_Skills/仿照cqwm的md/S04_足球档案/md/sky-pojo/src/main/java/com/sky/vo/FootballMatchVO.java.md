# FootballMatchVO.java

[打开文件](../../../../../../../../../../../sky-pojo/src/main/java/com/sky/vo/FootballMatchVO.java) · [操作入口](../../../../../../../00_足球档案.md)

分层参考 CQWM 的 `sky-pojo/src/main/java/com/sky/vo/DishVO.java`，足球字段来自本项目。

比赛字段来自已发布的比赛及球队、届次、赛事联表。列表返回日期和比分，详情另外返回 summary 和 lineup。

在 IDEA 启动 SkyApplication，打开[1930 年世界杯查询](http://127.0.0.1:8081/user/football/matches?year=1930&competition=世界杯)，可核对 total 和 records。

相关文件　[FootballArchiveService.java](../../../../../../../sky-server/src/main/java/com/sky/service/FootballArchiveService.java.md) · [FootballPlayerVO.java](../../../../../../../sky-pojo/src/main/java/com/sky/vo/FootballPlayerVO.java.md)
