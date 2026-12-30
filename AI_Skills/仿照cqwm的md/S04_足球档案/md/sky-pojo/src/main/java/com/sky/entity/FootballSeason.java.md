# FootballSeason

[打开文件](../../../../../../../../../../../sky-pojo/src/main/java/com/sky/entity/FootballSeason.java) · [操作入口](../../../../../../../00_足球档案.md)

对照 CQWM 的 sky-pojo/src/main/java/com/sky/entity/Dish.java，足球字段依据本项目需求新增。

MyBatis 从 football_season 读取届次。字段包括 id 编号、competitionId 所属赛事、name 届次全称、startYear 开始年份、endYear 结束年份。

在 IDEA 启动 SkyApplication 后打开比赛管理，选 1930 年世界杯，查看法国与墨西哥。可在控制器或服务方法上打断点，核对本场编号和双方名单。

相关文件　[FootballMapper.xml](../../../../../../../sky-server/src/main/resources/mapper/FootballMapper.xml.md) · [FootballCatalogVO](../../../../../../../sky-pojo/src/main/java/com/sky/vo/FootballCatalogVO.java.md)
