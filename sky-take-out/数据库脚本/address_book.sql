-- 地址簿表
CREATE TABLE `address_book` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` bigint(20) NOT NULL COMMENT '用户id',
  `consignee` varchar(50) NOT NULL COMMENT '收货人',
  `phone` varchar(20) NOT NULL COMMENT '手机号',
  `sex` varchar(10) DEFAULT NULL COMMENT '性别 0女 1男',
  `province_code` varchar(20) DEFAULT NULL COMMENT '省级区划编号',
  `province_name` varchar(50) DEFAULT NULL COMMENT '省级名称',
  `city_code` varchar(20) DEFAULT NULL COMMENT '市级区划编号',
  `city_name` varchar(50) DEFAULT NULL COMMENT '市级名称',
  `district_code` varchar(20) DEFAULT NULL COMMENT '区级区划编号',
  `district_name` varchar(50) DEFAULT NULL COMMENT '区级名称',
  `detail` varchar(200) NOT NULL COMMENT '详细地址',
  `label` varchar(50) DEFAULT NULL COMMENT '标签',
  `is_default` int(1) NOT NULL DEFAULT 0 COMMENT '是否默认 0否 1是',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_is_default` (`is_default`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='地址簿';

-- 订单表优化（增加完整地址字段）
ALTER TABLE `orders` 
ADD COLUMN `province_code` varchar(20) DEFAULT NULL COMMENT '省级区划编号',
ADD COLUMN `province_name` varchar(50) DEFAULT NULL COMMENT '省级名称',
ADD COLUMN `city_code` varchar(20) DEFAULT NULL COMMENT '市级区划编号',
ADD COLUMN `city_name` varchar(50) DEFAULT NULL COMMENT '市级名称',
ADD COLUMN `district_code` varchar(20) DEFAULT NULL COMMENT '区级区划编号',
ADD COLUMN `district_name` varchar(50) DEFAULT NULL COMMENT '区级名称',
ADD COLUMN `full_address` varchar(300) DEFAULT NULL COMMENT '完整地址';

-- 插入测试数据
INSERT INTO `address_book` (user_id, consignee, phone, sex, province_code, province_name, city_code, city_name, district_code, district_name, detail, label, is_default) VALUES
(1, '张三', '13800138001', '1', '110000', '北京市', '110100', '北京市', '110101', '东城区', '东长安街1号', '公司', 1),
(1, '张三', '13800138001', '1', '110000', '北京市', '110100', '北京市', '110102', '西城区', '西直门大街2号', '家', 0),
(2, '李四', '13900139002', '0', '310000', '上海市', '310100', '上海市', '310101', '黄浦区', '南京东路3号', '公司', 1),
(2, '李四', '13900139002', '0', '310000', '上海市', '310100', '上海市', '310104', '徐汇区', '淮海中路4号', '家', 0);