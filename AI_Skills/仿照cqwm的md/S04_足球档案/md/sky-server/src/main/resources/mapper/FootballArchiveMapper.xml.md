# FootballArchiveMapper.xml

[打开文件](../../../../../../../../../sky-server/src/main/resources/mapper/FootballArchiveMapper.xml) · [操作入口](../../../../../00_足球档案.md)

分层参考 CQWM 的 `sky-server/src/main/resources/mapper/DishMapper.xml`，足球字段来自本项目。

MyBatis 按 namespace 加载映射。published 和 publishedLineup 都限制 published=1，未发布场次无法通过直接访问编号查看。

在 IDEA 启动 SkyApplication，打开[1930 年世界杯查询](http://127.0.0.1:8081/user/football/matches?year=1930&competition=世界杯)，可核对 total 和 records。

相关文件　[FootballArchiveMapper.java](../../../../../sky-server/src/main/java/com/sky/mapper/FootballArchiveMapper.java.md) · [FootballMatchVO.java](../../../../../sky-pojo/src/main/java/com/sky/vo/FootballMatchVO.java.md)
