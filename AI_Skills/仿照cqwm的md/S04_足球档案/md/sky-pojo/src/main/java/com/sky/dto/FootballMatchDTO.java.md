# FootballMatchDTO

[打开文件](../../../../../../../../../../../sky-pojo/src/main/java/com/sky/dto/FootballMatchDTO.java) · [操作入口](../../../../../../../00_足球档案.md)

对照 CQWM 的 sky-pojo/src/main/java/com/sky/dto/DishDTO.java，足球字段依据本项目需求新增。

Spring MVC 读取 POST 的 JSON。seasonId 指定届次，matchDate 是比赛当地日期，published 控制草稿与发布。lineup 必须明确提交，空数组代表没有阵容。

在 IDEA 启动 SkyApplication 后打开比赛管理，选 1930 年世界杯，查看法国与墨西哥。可在控制器或服务方法上打断点，核对本场编号和双方名单。

相关文件　[FootballLineup](../../../../../../../sky-pojo/src/main/java/com/sky/entity/FootballLineup.java.md) · [FootballController](../../../../../../../sky-server/src/main/java/com/sky/controller/admin/FootballController.java.md)
