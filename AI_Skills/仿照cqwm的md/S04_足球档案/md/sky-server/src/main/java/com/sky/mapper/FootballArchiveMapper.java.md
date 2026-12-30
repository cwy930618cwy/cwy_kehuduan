# FootballArchiveMapper.java

[打开文件](../../../../../../../../../../../sky-server/src/main/java/com/sky/mapper/FootballArchiveMapper.java) · [操作入口](../../../../../../../00_足球档案.md)

分层参考 CQWM 的 `sky-server/src/main/java/com/sky/mapper/DishMapper.java`，足球字段来自本项目。

MyBatis 按接口名查找映射。matches 接收年份和赛事，match 和 lineup 按比赛编号查，player 还校验球员和本场的关系。

在 IDEA 启动 SkyApplication，打开[1930 年世界杯查询](http://127.0.0.1:8081/user/football/matches?year=1930&competition=世界杯)，可核对 total 和 records。

相关文件　[FootballArchiveMapper.xml](../../../../../../../sky-server/src/main/resources/mapper/FootballArchiveMapper.xml.md) · [FootballArchiveServiceImpl.java](../../../../../../../sky-server/src/main/java/com/sky/service/impl/FootballArchiveServiceImpl.java.md)
