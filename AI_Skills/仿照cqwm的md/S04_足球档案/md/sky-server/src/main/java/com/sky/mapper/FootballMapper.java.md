# FootballMapper

[打开文件](../../../../../../../../../../../sky-server/src/main/java/com/sky/mapper/FootballMapper.java) · [操作入口](../../../../../../../00_足球档案.md)

对照 CQWM 的 sky-server/src/main/java/com/sky/mapper/DishMapper.java，足球字段依据本项目需求新增。

MyBatis 在启动时生成代理。方法名对应 XML 的语句 id，参数名来自 @Param 或表单字段。insertMatch 回填 id，insertLineup 引用它。

在 IDEA 启动 SkyApplication 后打开比赛管理，选 1930 年世界杯，查看法国与墨西哥。可在控制器或服务方法上打断点，核对本场编号和双方名单。

相关文件　[FootballServiceImpl](../../../../../../../sky-server/src/main/java/com/sky/service/impl/FootballServiceImpl.java.md) · [FootballMapper.xml](../../../../../../../sky-server/src/main/resources/mapper/FootballMapper.xml.md)
