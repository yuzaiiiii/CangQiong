-- 收货地址表
CREATE TABLE IF NOT EXISTS `address_book` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` BIGINT NOT NULL COMMENT '用户id',
  `consignee` VARCHAR(50) DEFAULT NULL COMMENT '收货人',
  `phone` VARCHAR(20) NOT NULL COMMENT '手机号',
  `sex` VARCHAR(2) DEFAULT NULL COMMENT '性别 0 女 1 男',
  `province_code` VARCHAR(20) DEFAULT NULL COMMENT '省级区划编号',
  `province_name` VARCHAR(50) DEFAULT NULL COMMENT '省级名称',
  `city_code` VARCHAR(20) DEFAULT NULL COMMENT '市级区划编号',
  `city_name` VARCHAR(50) DEFAULT NULL COMMENT '市级名称',
  `district_code` VARCHAR(20) DEFAULT NULL COMMENT '区级区划编号',
  `district_name` VARCHAR(50) DEFAULT NULL COMMENT '区级名称',
  `detail` VARCHAR(200) DEFAULT NULL COMMENT '详细地址',
  `label` VARCHAR(50) DEFAULT NULL COMMENT '标签',
  `is_default` TINYINT DEFAULT 0 COMMENT '是否默认 0 否 1 是',
  `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
  `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
  `create_user` BIGINT DEFAULT NULL COMMENT '创建人',
  `update_user` BIGINT DEFAULT NULL COMMENT '修改人',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='地址簿';

-- 插入测试数据
INSERT INTO `address_book` (`user_id`, `consignee`, `phone`, `sex`, `province_code`, `province_name`, `city_code`, `city_name`, `district_code`, `district_name`, `detail`, `label`, `is_default`) VALUES
(1, '张三', '13800138001', '1', '110000', '北京市', '110100', '北京市', '110101', '东城区', '某某街道123号', '家', 1),
(1, '张三', '13800138002', '1', '110000', '北京市', '110100', '北京市', '110102', '西城区', '某某路456号', '公司', 0),
(2, '李四', '13800138003', '0', '310000', '上海市', '310100', '上海市', '310101', '黄浦区', '南京东路789号', '家', 1),
(2, '李四', '13800138004', '0', '310000', '上海市', '310100', '上海市', '310104', '徐汇区', '淮海中路1000号', '学校', 0),
(3, '王五', '13800138005', '1', '440000', '广东省', '440100', '广州市', '440104', '天河区', '天河路385号', '家', 1),
(3, '王五', '13800138006', '1', '440000', '广东省', '440100', '广州市', '440105', '海珠区', '新港中路123号', '公司', 0),
(4, '赵六', '13800138007', '0', '330000', '浙江省', '330100', '杭州市', '330102', '上城区', '解放路888号', '家', 1),
(4, '赵六', '13800138008', '0', '330000', '浙江省', '330100', '杭州市', '330106', '西湖区', '文三路398号', '公司', 0),
(5, '孙七', '13800138009', '1', '320000', '江苏省', '320100', '南京市', '320102', '玄武区', '中山东路128号', '家', 1),
(5, '孙七', '13800138010', '1', '320000', '江苏省', '320100', '南京市', '320104', '秦淮区', '中山南路234号', '公司', 0);
