-- 用户表
CREATE TABLE IF NOT EXISTS `user` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `openid` varchar(100) DEFAULT NULL COMMENT '微信用户唯一标识',
  `name` varchar(50) DEFAULT NULL COMMENT '姓名',
  `phone` varchar(20) NOT NULL COMMENT '手机号',
  `sex` varchar(10) DEFAULT NULL COMMENT '性别 0 女 1 男',
  `id_number` varchar(50) DEFAULT NULL COMMENT '身份证号',
  `avatar` varchar(500) DEFAULT NULL COMMENT '头像',
  `longitude` decimal(15,10) DEFAULT NULL COMMENT '经度',
  `latitude` decimal(15,10) DEFAULT NULL COMMENT '纬度',
  `create_time` datetime DEFAULT NULL COMMENT '注册时间',
  `last_login_time` datetime DEFAULT NULL COMMENT '最后登录时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_phone` (`phone`),
  KEY `idx_openid` (`openid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 商家表
CREATE TABLE IF NOT EXISTS `store` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '商家名称',
  `phone` varchar(20) DEFAULT NULL COMMENT '商家电话',
  `longitude` decimal(15,10) NOT NULL COMMENT '经度',
  `latitude` decimal(15,10) NOT NULL COMMENT '纬度',
  `address` varchar(255) DEFAULT NULL COMMENT '商家地址',
  `status` int(11) NOT NULL DEFAULT '0' COMMENT '商家状态 0 营业 1 休息',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `create_user` bigint(20) DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商家表';

-- 地址簿表
CREATE TABLE IF NOT EXISTS `address_book` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` bigint(20) NOT NULL COMMENT '用户id',
  `consignee` varchar(50) DEFAULT NULL COMMENT '收货人',
  `phone` varchar(20) NOT NULL COMMENT '手机号',
  `sex` varchar(10) DEFAULT NULL COMMENT '性别 0 女 1 男',
  `province_code` varchar(20) DEFAULT NULL COMMENT '省级区划编号',
  `province_name` varchar(50) DEFAULT NULL COMMENT '省级名称',
  `city_code` varchar(20) DEFAULT NULL COMMENT '市级区划编号',
  `city_name` varchar(50) DEFAULT NULL COMMENT '市级名称',
  `district_code` varchar(20) DEFAULT NULL COMMENT '区级区划编号',
  `district_name` varchar(50) DEFAULT NULL COMMENT '区级名称',
  `detail` varchar(200) DEFAULT NULL COMMENT '详细地址',
  `label` varchar(100) DEFAULT NULL COMMENT '标签',
  `is_default` int(11) DEFAULT '0' COMMENT '是否默认 0否 1是',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='地址簿表';

-- 测试数据 - 商家表
INSERT INTO `store` (`name`, `phone`, `longitude`, `latitude`, `address`, `status`, `create_time`, `update_time`, `create_user`, `update_user`) VALUES
('美食天地总店', '13800138000', 116.4074, 39.9042, '北京市东城区王府井大街1号', 0, NOW(), NOW(), 1, 1),
('美食天地分店', '13800138001', 116.4174, 39.9142, '北京市朝阳区建国路88号', 0, NOW(), NOW(), 1, 1);
