-- 地址簿表创建语句
CREATE TABLE `address_book` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` bigint(20) NOT NULL COMMENT '用户id',
  `consignee` varchar(50) NOT NULL COMMENT '收货人',
  `phone` varchar(20) NOT NULL COMMENT '手机号',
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
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint(20) DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) DEFAULT NULL COMMENT '修改人',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_phone` (`phone`),
  KEY `idx_is_default` (`is_default`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='地址簿';

-- 初始化测试数据
INSERT INTO `address_book` (`user_id`, `consignee`, `phone`, `sex`, `province_code`, `province_name`, `city_code`, `city_name`, `district_code`, `district_name`, `detail`, `label`, `is_default`) VALUES
(1, '张三', '13800138001', '1', '110000', '北京市', '110100', '北京市', '110101', '东城区', '建国门内大街18号', '公司地址', 1),
(1, '张三', '13800138001', '1', '110000', '北京市', '110100', '北京市', '110105', '朝阳区', '朝外大街22号', '家庭住址', 0),
(2, '李四', '13900139001', '0', '310000', '上海市', '310100', '上海市', '310101', '黄浦区', '南京东路800号', '公司地址', 1),
(2, '李四', '13900139001', '0', '310000', '上海市', '310100', '上海市', '310104', '徐汇区', '衡山路500号', '家庭住址', 0),
(3, '王五', '13700137001', '1', '440000', '广东省', '440100', '广州市', '440103', '荔湾区', '上下九步行街100号', '家庭住址', 1),
(3, '王五', '13700137001', '1', '440000', '广东省', '440100', '广州市', '440104', '越秀区', '中山五路193号', '公司地址', 0),
(3, '王五', '13700137001', '1', '440000', '广东省', '440300', '深圳市', '440304', '福田区', '深南大道6001号', '临时住址', 0),
(4, '赵六', '13600136001', '0', '330000', '浙江省', '330100', '杭州市', '330102', '上城区', '延安路501号', '公司地址', 1),
(4, '赵六', '13600136001', '0', '330000', '浙江省', '330100', '杭州市', '330105', '拱墅区', '湖墅南路186号', '家庭住址', 0),
(5, '孙七', '13500135001', '1', '320000', '江苏省', '320100', '南京市', '320102', '玄武区', '北京东路41号', '公司地址', 1);
