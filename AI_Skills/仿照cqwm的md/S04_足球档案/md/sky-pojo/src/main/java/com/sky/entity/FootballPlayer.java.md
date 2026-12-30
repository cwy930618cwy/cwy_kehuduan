# FootballPlayer

[打开文件](../../../../../../../../../../../sky-pojo/src/main/java/com/sky/entity/FootballPlayer.java) · [操作入口](../../../../../../../00_足球档案.md)

对照 CQWM 的 sky-pojo/src/main/java/com/sky/entity/Dish.java，足球字段依据本项目需求新增。

MyBatis 从 football_player 读取球员。字段包括 id 编号、name 中文名，可重名、originalName 原文名、birthDate 出生日期、nationality 国籍、avatar 默认头像地址、bio 人物简介。

在 IDEA 启动 SkyApplication 后打开比赛管理，选 1930 年世界杯，查看法国与墨西哥。可在控制器或服务方法上打断点，核对本场编号和双方名单。

相关文件　[FootballMapper.xml](../../../../../../../sky-server/src/main/resources/mapper/FootballMapper.xml.md) · [FootballCatalogVO](../../../../../../../sky-pojo/src/main/java/com/sky/vo/FootballCatalogVO.java.md)
