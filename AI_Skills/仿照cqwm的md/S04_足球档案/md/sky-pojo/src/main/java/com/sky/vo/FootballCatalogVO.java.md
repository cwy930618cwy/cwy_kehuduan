# FootballCatalogVO

[打开文件](../../../../../../../../../../../sky-pojo/src/main/java/com/sky/vo/FootballCatalogVO.java) · [操作入口](../../../../../../../00_足球档案.md)

对照 CQWM 的 sky-pojo/src/main/java/com/sky/vo/DishVO.java，足球字段依据本项目需求新增。

业务层把赛事、届次、球队和球员四组查询结果合并，供管理后台表单复用。选择项实际提交 id。

在 IDEA 启动 SkyApplication 后打开比赛管理，选 1930 年世界杯，查看法国与墨西哥。可在控制器或服务方法上打断点，核对本场编号和双方名单。

相关文件　[FootballServiceImpl](../../../../../../../sky-server/src/main/java/com/sky/service/impl/FootballServiceImpl.java.md) · [FootballTeam](../../../../../../../sky-pojo/src/main/java/com/sky/entity/FootballTeam.java.md) · [FootballPlayer](../../../../../../../sky-pojo/src/main/java/com/sky/entity/FootballPlayer.java.md)
