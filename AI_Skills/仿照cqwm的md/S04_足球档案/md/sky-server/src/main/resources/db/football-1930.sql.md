# football-1930.sql

[打开文件](../../../../../../../../../sky-server/src/main/resources/db/football-1930.sql) · [操作入口](../../../../../00_足球档案.md)

足球表是本项目的新需求，CQWM 无对应脚本。

用于首次填充空足球库。脚本在事务内建立世界杯、届次、两队、比赛、球员及名单。已有赛事、球队或球员时跳过。

在 IDEA 启动 SkyApplication 后打开比赛管理，选 1930 年世界杯，查看法国与墨西哥。可在控制器或服务方法上打断点，核对本场编号和双方名单。

相关文件　[football.sql](../../../../../sky-server/src/main/resources/db/football.sql.md) · [FootballLineup](../../../../../sky-pojo/src/main/java/com/sky/entity/FootballLineup.java.md)
