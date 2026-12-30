# FootballService

[打开文件](../../../../../../../../../../../sky-server/src/main/java/com/sky/service/FootballService.java) · [操作入口](../../../../../../../00_足球档案.md)

对照 CQWM 的 sky-server/src/main/java/com/sky/service/DishService.java，足球字段依据本项目需求新增。

控制器传入筛选条件、档案或比赛表单。Spring 将接口绑定到实现。matches 返回 PageResult，match 返回带阵容的比赛。

在 IDEA 启动 SkyApplication 后打开比赛管理，选 1930 年世界杯，查看法国与墨西哥。可在控制器或服务方法上打断点，核对本场编号和双方名单。

相关文件　[FootballController](../../../../../../../sky-server/src/main/java/com/sky/controller/admin/FootballController.java.md) · [FootballServiceImpl](../../../../../../../sky-server/src/main/java/com/sky/service/impl/FootballServiceImpl.java.md)
