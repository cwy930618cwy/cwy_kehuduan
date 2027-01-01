-- 一句话查货 Demo 用的轨迹表，Demo 阶段只查本地 mock 数据。
CREATE TABLE IF NOT EXISTS `track` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
    `tracking_number` VARCHAR(64) NOT NULL COMMENT '物流单号',
    `status` VARCHAR(64) NOT NULL COMMENT '当前状态',
    `last_route` VARCHAR(255) NOT NULL COMMENT '最新路由描述',
    `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '最后更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_tracking_number` (`tracking_number`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='物流轨迹(mocks)';

-- 塞几条可直接演示的 mock 数据。
INSERT INTO `track` (`tracking_number`, `status`, `last_route`, `updated_at`) VALUES
('1234567890', '派送中', '已到深圳仓，预计明天派送', NOW()),
('9876543210', '已签收', '已由本人签收，签收地上海浦东', NOW()),
('5551234567', '运输中', '已从广州集散中心发出，下一站北京', NOW()),
('88886666', '已到港', '已到达洛杉矶港，等待清关', NOW());
