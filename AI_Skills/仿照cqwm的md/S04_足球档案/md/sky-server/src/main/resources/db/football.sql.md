# football.sql

[打开文件](../../../../../../../../../sky-server/src/main/resources/db/football.sql) · [操作入口](../../../../../00_足球档案.md)

足球表是本项目的新需求，CQWM 无对应脚本。

六张 InnoDB 表以自增编号关联。球员姓名允许重复，阵容以比赛编号和球员编号联合去重。应用启动时不自动执行。

在 IDEA 启动 SkyApplication 后打开比赛管理，选 1930 年世界杯，查看法国与墨西哥。可在控制器或服务方法上打断点，核对本场编号和双方名单。

相关文件　[football-1930.sql](../../../../../sky-server/src/main/resources/db/football-1930.sql.md) · [FootballMapper.xml](../../../../../sky-server/src/main/resources/mapper/FootballMapper.xml.md)
