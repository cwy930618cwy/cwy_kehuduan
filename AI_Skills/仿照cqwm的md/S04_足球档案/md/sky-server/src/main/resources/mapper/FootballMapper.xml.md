# FootballMapper.xml

[打开文件](../../../../../../../../../sky-server/src/main/resources/mapper/FootballMapper.xml) · [操作入口](../../../../../00_足球档案.md)

对照 CQWM 的 sky-server/src/main/resources/mapper/DishMapper.xml，足球字段依据本项目需求新增。

MyBatis 通过 namespace 找接口。matches 按当地日期区间查询，lineup 用比赛编号读取名单。updateMatch 按 id 和 version 更新。

在 IDEA 启动 SkyApplication 后打开比赛管理，选 1930 年世界杯，查看法国与墨西哥。可在控制器或服务方法上打断点，核对本场编号和双方名单。

相关文件　[FootballMapper](../../../../../sky-server/src/main/java/com/sky/mapper/FootballMapper.java.md) · [football.sql](../../../../../sky-server/src/main/resources/db/football.sql.md)
