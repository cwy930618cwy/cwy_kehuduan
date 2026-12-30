-- 在当前项目库执行一次。只创建足球档案的六张表，不由应用启动时自动执行。
SET NAMES utf8mb4;

CREATE TABLE IF NOT EXISTS football_competition (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(80) NOT NULL UNIQUE,
    type ENUM('杯赛','联赛') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='赛事';

CREATE TABLE IF NOT EXISTS football_season (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    competition_id BIGINT NOT NULL,
    name VARCHAR(120) NOT NULL COMMENT '含当时赛事名称的届次标签',
    start_year SMALLINT NOT NULL,
    end_year SMALLINT NOT NULL,
    UNIQUE KEY uk_season (competition_id, name),
    FOREIGN KEY (competition_id) REFERENCES football_competition(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='届次或赛季，可按届次关联共用卡框';

CREATE TABLE IF NOT EXISTS football_team (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    type ENUM('国家队','俱乐部') NOT NULL,
    country VARCHAR(80) NOT NULL,
    logo VARCHAR(512),
    UNIQUE KEY uk_team (country, type, name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='球队';

CREATE TABLE IF NOT EXISTS football_player (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    original_name VARCHAR(160),
    birth_date DATE,
    nationality VARCHAR(80),
    avatar VARCHAR(512) COMMENT '默认头像，年度资料缺失时使用',
    bio TEXT,
    KEY idx_player_name (name),
    KEY idx_player_original (original_name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='球员长期档案，允许同名';

CREATE TABLE IF NOT EXISTS football_match (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    season_id BIGINT NOT NULL,
    match_date DATE NOT NULL COMMENT '比赛地日期',
    stage VARCHAR(100) NOT NULL,
    home_team_id BIGINT NOT NULL,
    away_team_id BIGINT NOT NULL,
    home_score SMALLINT UNSIGNED,
    away_score SMALLINT UNSIGNED,
    stadium VARCHAR(160),
    summary TEXT,
    source TEXT,
    published TINYINT NOT NULL DEFAULT 0 COMMENT '0 草稿，1 已发布',
    version INT NOT NULL DEFAULT 0 COMMENT '防止编辑时覆盖其他人的修改',
    UNIQUE KEY uk_fixture (season_id, match_date, home_team_id, away_team_id),
    KEY idx_date (match_date),
    FOREIGN KEY (season_id) REFERENCES football_season(id),
    FOREIGN KEY (home_team_id) REFERENCES football_team(id),
    FOREIGN KEY (away_team_id) REFERENCES football_team(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='比赛';

CREATE TABLE IF NOT EXISTS football_lineup (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    match_id BIGINT NOT NULL,
    team_id BIGINT NOT NULL,
    player_id BIGINT NOT NULL,
    starter TINYINT NOT NULL DEFAULT 1 COMMENT '1 首发，0 替补',
    shirt_number SMALLINT UNSIGNED,
    position_name VARCHAR(32),
    pitch_x DECIMAL(5,2) COMMENT '场地横向百分比，未知留空',
    pitch_y DECIMAL(5,2) COMMENT '场地纵向百分比，未知留空',
    UNIQUE KEY uk_appearance (match_id, player_id),
    FOREIGN KEY (match_id) REFERENCES football_match(id),
    FOREIGN KEY (team_id) REFERENCES football_team(id),
    FOREIGN KEY (player_id) REFERENCES football_player(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='当场阵容';
