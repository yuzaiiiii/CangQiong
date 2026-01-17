-- 创建商家地址表
CREATE TABLE IF NOT EXISTS `shop_address` (
    `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `name` varchar(100) DEFAULT NULL COMMENT '商家名称',
    `address` varchar(255) DEFAULT NULL COMMENT '商家地址',
    `longitude` double DEFAULT NULL COMMENT '经度',
    `latitude` double DEFAULT NULL COMMENT '纬度',
    `status` tinyint(1) DEFAULT 1 COMMENT '状态 0禁用 1启用',
    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
    `update_time` datetime DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商家地址表';

-- 更新用户表，添加经纬度字段
ALTER TABLE `user` ADD COLUMN `longitude` double DEFAULT NULL COMMENT '经度' AFTER `avatar`;
ALTER TABLE `user` ADD COLUMN `latitude` double DEFAULT NULL COMMENT '纬度' AFTER `longitude`;

-- 插入测试商家地址数据
INSERT INTO `shop_address` (`name`, `address`, `longitude`, `latitude`, `status`, `create_time`, `update_time`) VALUES
('北京朝阳店', '北京市朝阳区建国路88号', 116.456789, 39.912345, 1, NOW(), NOW()),
('北京海淀店', '北京市海淀区中关村大街1号', 116.312345, 39.987654, 1, NOW(), NOW()),
('上海浦东店', '上海市浦东新区陆家嘴环路1000号', 121.505876, 31.234567, 1, NOW(), NOW()),
('广州天河店', '广州市天河区天河路123号', 113.345678, 23.123456, 1, NOW(), NOW()),
('深圳南山店', '深圳市南山区科技园南区', 113.945678, 22.543210, 1, NOW(), NOW());
