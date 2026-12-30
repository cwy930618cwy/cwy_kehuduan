# FootballLineup

[打开文件](../../../../../../../../../../../sky-pojo/src/main/java/com/sky/entity/FootballLineup.java) · [操作入口](../../../../../../../00_足球档案.md)

对照 CQWM 的 sky-pojo/src/main/java/com/sky/entity/DishFlavor.java，足球字段依据本项目需求新增。

MyBatis 从 football_lineup 读取阵容明细。字段包括 teamId 参赛球队、playerId 球员档案编号、starter 是否首发、shirtNumber 当场号码、positionName 当场位置、pitchX 横向位置百分比、pitchY 纵向位置百分比。

在 IDEA 启动 SkyApplication 后打开比赛管理，选 1930 年世界杯，查看法国与墨西哥。可在控制器或服务方法上打断点，核对本场编号和双方名单。

相关文件　[FootballMapper.xml](../../../../../../../sky-server/src/main/resources/mapper/FootballMapper.xml.md) · [FootballMatchDTO](../../../../../../../sky-pojo/src/main/java/com/sky/dto/FootballMatchDTO.java.md)
