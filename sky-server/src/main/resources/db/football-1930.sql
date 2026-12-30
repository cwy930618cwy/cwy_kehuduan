-- 仅用于首次初始化空的足球档案。重复执行或已有业务记录时跳过，不覆盖人工修改。
-- 名单与进球采用法国足协的首发和时间轴。出生日期优先使用法国足协个人档案。
-- 墨西哥位置按当届名单归类，存疑的生日、球衣号码和精确站位留空。
-- https://www.fff.fr/selection/matchs/2511-mexique-france.html
-- https://www.national-football-teams.com/matches/report/14714/-.html
-- https://inside.fifa.com/tournaments/mens/worldcup/1930uruguay/news/lucien-laurent-the-first-world-cup-goalscorer
-- https://en.wikipedia.org/wiki/1930_FIFA_World_Cup_squads
-- https://github.com/openfootball/worldcup/blob/master/more/1930_squads.txt
SET NAMES utf8mb4;
CREATE TEMPORARY TABLE IF NOT EXISTS roster_19300713 (
    seq INT PRIMARY KEY, team VARCHAR(10), name VARCHAR(100), original_name VARCHAR(160),
    birth_date DATE, position_name VARCHAR(32), bio TEXT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

START TRANSACTION;
SET @seed = NOT EXISTS (SELECT 1 FROM football_competition)
    AND NOT EXISTS (SELECT 1 FROM football_team)
    AND NOT EXISTS (SELECT 1 FROM football_player);

INSERT INTO football_competition (name, type) SELECT '世界杯', '杯赛' WHERE @seed;
SET @cup = LAST_INSERT_ID();
INSERT INTO football_season (competition_id, name, start_year, end_year)
    SELECT @cup, '1930 年乌拉圭世界杯', 1930, 1930 WHERE @seed;
SET @season = LAST_INSERT_ID();
INSERT INTO football_team (name, type, country) SELECT '法国', '国家队', '法国' WHERE @seed;
SET @fr = LAST_INSERT_ID();
INSERT INTO football_team (name, type, country) SELECT '墨西哥', '国家队', '墨西哥' WHERE @seed;
SET @mx = LAST_INSERT_ID();

INSERT INTO football_match (season_id, match_date, stage, home_team_id, away_team_id,
    home_score, away_score, stadium, summary, source, published)
SELECT @season, '1930-07-13', '小组赛第 1 组 · 第 1 轮', @fr, @mx, 4, 1,
    '蒙得维的亚 · 波西托斯球场（Estadio Pocitos）',
    '19′  1–0  吕西安·洛朗凌空打入世界杯历史首球。
40′  2–0  马塞尔·朗吉耶扩大领先优势。
43′  3–0  安德烈·马希诺破门，法国半场领先三球。
70′  3–1  胡安·卡雷尼奥攻入墨西哥队世界杯首球。
87′  4–1  安德烈·马希诺梅开二度。',
    'https://www.fff.fr/selection/matchs/2511-mexique-france.html
https://www.national-football-teams.com/matches/report/14714/-.html
https://inside.fifa.com/tournaments/mens/worldcup/1930uruguay/news/lucien-laurent-the-first-world-cup-goalscorer', 1
WHERE @seed;
SET @fixture = LAST_INSERT_ID();
-- 法国足协比赛记录 https://www.fff.fr/selection/matchs/2511-mexique-france.html
INSERT INTO football_match_formation (match_id, team_id, code)
SELECT @fixture, @fr, '4-3-3' WHERE @seed;

INSERT INTO roster_19300713 VALUES
    (1, '法国', '亚历克西·泰波', 'Alexis Thépot', '1906-07-30', '门将', '法国首发门将，比赛中因伤退场，尚特雷尔接替他守门。'),
    (2, '法国', '马塞尔·卡佩勒', 'Marcel Capelle', '1904-12-11', '后卫', '出生于埃斯帕利翁，代表法国在首届世界杯对墨西哥的比赛中首发。'),
    (3, '法国', '艾蒂安·马特勒', 'Étienne Mattler', '1905-12-24', '后卫', '法国后卫，本场为朗吉耶创造了打入第二球的机会。'),
    (4, '法国', '奥古斯坦·尚特雷尔', 'Augustin Chantrel', '1906-11-11', '后卫', '法国中场球员，本场从边后卫位置开场，泰波受伤后临时守门。'),
    (5, '法国', '亚历山大·维拉普拉纳', 'Alexandre Villaplane', '1905-12-25', '后卫', '在本场比赛中担任法国队队长。'),
    (6, '法国', '埃德蒙·德尔富尔', 'Edmond Delfour', '1907-11-01', '中场', '法国中场，本场传球帮助马希诺打进法国队第三球。'),
    (7, '法国', '马塞尔·皮内尔', 'Marcel Pinel', '1908-07-08', '中场', '出生于翁弗勒尔，在法国队首届世界杯首战中担任中场。'),
    (8, '法国', '吕西安·洛朗', 'Lucien Laurent', '1907-12-10', '中场', '法国攻击手。1930 年 7 月 13 日，他接利贝拉蒂的传中凌空破门，打入世界杯历史第一球。职业生涯共为法国队出场 10 次。'),
    (9, '法国', '埃内斯特·利贝拉蒂', 'Ernest Libérati', '1908-03-22', '前锋', '法国前锋，他在第 19 分钟的传中帮助洛朗打入世界杯历史第一球。'),
    (10, '法国', '马塞尔·朗吉耶', 'Marcel Langiller', '1908-06-02', '前锋', '法国前锋，本场打入第二球，并在终场前传中帮助马希诺破门。'),
    (11, '法国', '安德烈·马希诺', 'André Maschinot', '1903-06-28', '前锋', '本场首发中锋，上下半场各进一球。'),
    (12, '墨西哥', '奥斯卡·邦菲利奥', 'Óscar Bonfiglio', '1905-10-05', '门将', '墨西哥门将，参加了首届世界杯对法国的揭幕战。'),
    (13, '墨西哥', '拉斐尔·加尔萨·古铁雷斯', 'Rafael Garza Gutiérrez', '1896-12-13', '后卫', '墨西哥后卫，首届世界杯墨西哥队队长。'),
    (14, '墨西哥', '曼努埃尔·罗萨斯', 'Manuel Rosas', '1912-04-17', '后卫', '墨西哥后卫，首场对法国出场时年仅 18 岁。'),
    (15, '墨西哥', '埃弗拉因·阿梅斯夸', 'Efraín Amezcua', '1907-08-03', '中场', '墨西哥中场，参加首届世界杯时效力于亚特兰特。'),
    (16, '墨西哥', '费利佩·罗萨斯', 'Felipe Rosas', '1910-02-05', '中场', '墨西哥中场，参加首届世界杯时效力于亚特兰特。'),
    (17, '墨西哥', '阿尔弗雷多·桑切斯', 'Alfredo Sánchez', '1904-05-28', '中场', '墨西哥中场，参加首届世界杯时效力于美洲俱乐部。'),
    (18, '墨西哥', '胡安·卡雷尼奥', 'Juan Carreño', '1907-08-14', '前锋', '墨西哥前锋，本场攻入墨西哥队在世界杯历史上的第一粒进球。'),
    (19, '墨西哥', '伊拉里奥·洛佩斯', 'Hilario López', '1907-11-18', '前锋', '墨西哥前锋，参加首届世界杯时效力于马尔特。'),
    (20, '墨西哥', '迪奥尼西奥·梅希亚', 'Dionisio Mejía', '1907-01-06', '前锋', '墨西哥前锋，参加首届世界杯时效力于亚特兰特。'),
    (21, '墨西哥', '路易斯·佩雷斯', 'Luis Pérez', NULL, '前锋', '墨西哥前锋，参加首届世界杯时效力于内卡萨。'),
    (22, '墨西哥', '何塞·鲁伊斯', 'José Ruiz', NULL, '前锋', '墨西哥前锋，参加首届世界杯时效力于内卡萨。');

-- seq 是这批素材的固定目录编号，和新库实际生成的自增主键无关。
INSERT INTO football_player (name, original_name, birth_date, nationality, bio, avatar)
SELECT name, original_name, birth_date, team, bio,
       CONCAT('football/players/', seq, '/',
              CASE WHEN seq=2 THEN 'avatar-v1.png' WHEN seq IN (19,21) THEN 'full-v1.jpg'
                   WHEN seq=20 THEN 'cover-v1.jpg' ELSE 'avatar-v1.jpg' END)
FROM roster_19300713 WHERE @seed ORDER BY seq;
-- 仅在空库首批样本内用原文名与代表队匹配，后续业务一律按球员 ID 关联。
INSERT INTO football_lineup (match_id, team_id, player_id, starter, position_name)
SELECT @fixture, IF(r.team='法国', @fr, @mx), p.id, 1, r.position_name
FROM roster_19300713 r JOIN football_player p ON p.original_name = r.original_name AND p.nationality = r.team
-- 法国足协记录两侧为尚特雷尔、维拉普拉纳，马希诺居中。只调整首发排列，不改素材编号。
WHERE @seed ORDER BY CASE r.seq WHEN 4 THEN 2 WHEN 2 THEN 3 WHEN 3 THEN 4
                              WHEN 10 THEN 11 WHEN 11 THEN 10 ELSE r.seq END;
COMMIT;
DROP TEMPORARY TABLE roster_19300713;
