-- 用户收货地址表
CREATE TABLE `address_book` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` bigint(20) NOT NULL COMMENT '用户id',
  `consignee` varchar(50) NOT NULL COMMENT '收货人',
  `phone` varchar(11) NOT NULL COMMENT '手机号',
  `sex` varchar(2) DEFAULT NULL COMMENT '性别 0 女 1 男',
  `province_code` varchar(12) DEFAULT NULL COMMENT '省级区划编号',
  `province_name` varchar(32) DEFAULT NULL COMMENT '省级名称',
  `city_code` varchar(12) DEFAULT NULL COMMENT '市级区划编号',
  `city_name` varchar(32) DEFAULT NULL COMMENT '市级名称',
  `district_code` varchar(12) DEFAULT NULL COMMENT '区级区划编号',
  `district_name` varchar(32) DEFAULT NULL COMMENT '区级名称',
  `detail` varchar(200) NOT NULL COMMENT '详细地址',
  `label` varchar(100) DEFAULT NULL COMMENT '标签',
  `is_default` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否默认 0否 1是',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `create_user` bigint(20) DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) DEFAULT NULL COMMENT '修改人',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='地址簿';

-- 插入测试数据
INSERT INTO `address_book` (`user_id`, `consignee`, `phone`, `sex`, `province_code`, `province_name`, `city_code`, `city_name`, `district_code`, `district_name`, `detail`, `label`, `is_default`, `create_time`, `update_time`, `create_user`, `update_user`) VALUES
(1, '张三', '13800138000', '1', '110000', '北京市', '110100', '北京市', '110101', '东城区', '某某街道123号', '家', 1, NOW(), NOW(), 1, 1),
(1, '李四', '13900139000', '0', '310000', '上海市', '310100', '上海市', '310101', '黄浦区', '某某路456号', '公司', 0, NOW(), NOW(), 1, 1),
(2, '王五', '13700137000', '1', '440000', '广东省', '440100', '广州市', '440103', '荔湾区', '某某大道789号', '家', 1, NOW(), NOW(), 2, 2),
(3, '赵六', '13600136000', '0', '330000', '浙江省', '330100', '杭州市', '330102', '上城区', '某某街321号', '学校', 1, NOW(), NOW(), 3, 3),
(3, '钱七', '13500135000', '1', '510000', '四川省', '510100', '成都市', '510104', '锦江区', '某某路654号', '家', 0, NOW(), NOW(), 3, 3);