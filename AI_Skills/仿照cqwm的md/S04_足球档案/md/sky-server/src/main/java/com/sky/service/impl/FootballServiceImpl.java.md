# FootballServiceImpl

[打开文件](../../../../../../../../../../../../sky-server/src/main/java/com/sky/service/impl/FootballServiceImpl.java) · [操作入口](../../../../../../../../00_足球档案.md)

对照 CQWM 的 sky-server/src/main/java/com/sky/service/impl/DishServiceImpl.java，足球字段依据本项目需求新增。

saveMatch 先核对球队、比分、首发人数、重复球员和届次，再在事务内写入比赛与阵容。保存时 version 不一致会被拒绝。草稿可以缺比分。

在 IDEA 启动 SkyApplication 后打开比赛管理，选 1930 年世界杯，查看法国与墨西哥。可在控制器或服务方法上打断点，核对本场编号和双方名单。

相关文件　[FootballService](../../../../../../../../sky-server/src/main/java/com/sky/service/FootballService.java.md) · [FootballMapper](../../../../../../../../sky-server/src/main/java/com/sky/mapper/FootballMapper.java.md) · [FootballMatchDTO](../../../../../../../../sky-pojo/src/main/java/com/sky/dto/FootballMatchDTO.java.md)
