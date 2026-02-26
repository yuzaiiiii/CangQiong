-- 苍穹外卖 - 配送功能数据库表结构
-- 创建时间: 2026-02-26

-- 1. 商家表 (店铺位置信息)
CREATE TABLE IF NOT EXISTS `shop` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  `shop_name` VARCHAR(100) NOT NULL COMMENT '店铺名称',
  `shop_address` VARCHAR(255) DEFAULT NULL COMMENT '店铺地址',
  `longitude` DECIMAL(10,7) DEFAULT NULL COMMENT '经度',
  `latitude` DECIMAL(10,7) DEFAULT NULL COMMENT '纬度',
  `delivery_range` DECIMAL(5,2) DEFAULT 5.00 COMMENT '配送范围(公里)，默认5km',
  `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
  `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
  `create_user` BIGINT DEFAULT NULL COMMENT '创建人',
  `update_user` BIGINT DEFAULT NULL COMMENT '修改人',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='商家信息表';

-- 插入默认商家数据 (示例坐标: 北京市中心)
INSERT INTO `shop` (`id`, `shop_name`, `shop_address`, `longitude`, `latitude`, `delivery_range`, `create_time`, `update_time`) 
VALUES (1, '苍穹外卖总店', '北京市朝阳区', 116.397228, 39.907557, 5.00, NOW(), NOW());

-- 2. 骑手表
CREATE TABLE IF NOT EXISTS `rider` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` VARCHAR(32) NOT NULL COMMENT '骑手姓名',
  `phone` VARCHAR(11) NOT NULL COMMENT '手机号',
  `avatar` VARCHAR(255) DEFAULT NULL COMMENT '头像',
  `status` TINYINT DEFAULT 1 COMMENT '状态: 0离线 1在线 2接单中',
  `current_longitude` DECIMAL(10,7) DEFAULT NULL COMMENT '当前位置经度',
  `current_latitude` DECIMAL(10,7) DEFAULT NULL COMMENT '当前位置纬度',
  `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
  `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
  `create_user` BIGINT DEFAULT NULL COMMENT '创建人',
  `update_user` BIGINT DEFAULT NULL COMMENT '修改人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_phone` (`phone`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='骑手信息表';

-- 插入示例骑手数据
INSERT INTO `rider` (`id`, `name`, `phone`, `avatar`, `status`, `current_longitude`, `current_latitude`, `create_time`, `update_time`) 
VALUES 
(1, '张师傅', '13800138001', NULL, 1, 116.405285, 39.904989, NOW(), NOW()),
(2, '李师傅', '13800138002', NULL, 1, 116.398257, 39.912345, NOW(), NOW()),
(3, '王师傅', '13800138003', NULL, 1, 116.412345, 39.901234, NOW(), NOW());

-- 3. 骑手位置记录表
CREATE TABLE IF NOT EXISTS `rider_location` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  `rider_id` BIGINT NOT NULL COMMENT '骑手ID',
  `order_id` BIGINT DEFAULT NULL COMMENT '订单ID',
  `longitude` DECIMAL(10,7) DEFAULT NULL COMMENT '位置经度',
  `latitude` DECIMAL(10,7) DEFAULT NULL COMMENT '位置纬度',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_rider_id` (`rider_id`),
  KEY `idx_order_id` (`order_id`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='骑手位置记录表';

-- 4. 修改地址簿表 - 添加经纬度字段
-- 检查字段是否存在，如果不存在则添加
ALTER TABLE `address_book` 
ADD COLUMN IF NOT EXISTS `longitude` DECIMAL(10,7) DEFAULT NULL COMMENT '经度' AFTER `detail`,
ADD COLUMN IF NOT EXISTS `latitude` DECIMAL(10,7) DEFAULT NULL COMMENT '纬度' AFTER `longitude`;

-- 5. 修改订单表 - 添加骑手ID和商家经纬度字段
ALTER TABLE `orders` 
ADD COLUMN IF NOT EXISTS `rider_id` BIGINT DEFAULT NULL COMMENT '骑手ID' AFTER `delivery_time`,
ADD COLUMN IF NOT EXISTS `shop_longitude` DECIMAL(10,7) DEFAULT NULL COMMENT '商家经度' AFTER `rider_id`,
ADD COLUMN IF NOT EXISTS `shop_latitude` DECIMAL(10,7) DEFAULT NULL COMMENT '商家纬度' AFTER `shop_longitude`;

-- 6. 为订单表添加索引
ALTER TABLE `orders` ADD INDEX IF NOT EXISTS `idx_rider_id` (`rider_id`);
