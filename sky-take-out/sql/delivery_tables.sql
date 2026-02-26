-- 骑手表
CREATE TABLE IF NOT EXISTS `rider` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(32) DEFAULT NULL COMMENT '骑手姓名',
  `phone` varchar(11) DEFAULT NULL COMMENT '手机号',
  `avatar` varchar(255) DEFAULT NULL COMMENT '头像',
  `status` int DEFAULT '1' COMMENT '状态 0:休息 1:可用',
  `current_latitude` double DEFAULT NULL COMMENT '当前纬度',
  `current_longitude` double DEFAULT NULL COMMENT '当前经度',
  `current_address` varchar(255) DEFAULT NULL COMMENT '当前地址',
  `location_update_time` datetime DEFAULT NULL COMMENT '位置更新时间',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='骑手表';

-- 骑手位置记录表
CREATE TABLE IF NOT EXISTS `rider_location` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `rider_id` bigint DEFAULT NULL COMMENT '骑手ID',
  `latitude` double DEFAULT NULL COMMENT '纬度',
  `longitude` double DEFAULT NULL COMMENT '经度',
  `address` varchar(255) DEFAULT NULL COMMENT '地址',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_rider_id` (`rider_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='骑手位置记录表';

-- 配送订单关联表
CREATE TABLE IF NOT EXISTS `delivery_order` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `order_id` bigint DEFAULT NULL COMMENT '订单ID',
  `rider_id` bigint DEFAULT NULL COMMENT '骑手ID',
  `status` int DEFAULT '1' COMMENT '状态 1:已分配待取餐 2:配送中 3:已完成',
  `delivery_distance` decimal(10,2) DEFAULT NULL COMMENT '配送距离(公里)',
  `estimated_time` int DEFAULT NULL COMMENT '预计配送时间(分钟)',
  `assign_time` datetime DEFAULT NULL COMMENT '分配时间',
  `pickup_time` datetime DEFAULT NULL COMMENT '取餐时间',
  `complete_time` datetime DEFAULT NULL COMMENT '完成时间',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_order_id` (`order_id`),
  KEY `idx_rider_id` (`rider_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='配送订单关联表';

-- 商家位置配置表
CREATE TABLE IF NOT EXISTS `shop_location` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `shop_name` varchar(64) DEFAULT NULL COMMENT '店铺名称',
  `latitude` double DEFAULT NULL COMMENT '纬度',
  `longitude` double DEFAULT NULL COMMENT '经度',
  `address` varchar(255) DEFAULT NULL COMMENT '地址',
  `max_delivery_distance` double DEFAULT '5' COMMENT '最大配送距离(公里)',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商家位置配置表';
