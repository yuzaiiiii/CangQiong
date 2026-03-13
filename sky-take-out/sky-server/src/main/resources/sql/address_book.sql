-- 地址簿表创建
CREATE TABLE IF NOT EXISTS `address_book` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
    `user_id` BIGINT NOT NULL COMMENT '用户id',
    `consignee` VARCHAR(50) NOT NULL COMMENT '收货人',
    `phone` VARCHAR(20) NOT NULL COMMENT '手机号',
    `sex` VARCHAR(2) DEFAULT NULL COMMENT '性别 0 女 1 男',
    `province_code` VARCHAR(20) DEFAULT NULL COMMENT '省级区划编号',
    `province_name` VARCHAR(50) DEFAULT NULL COMMENT '省级名称',
    `city_code` VARCHAR(20) DEFAULT NULL COMMENT '市级区划编号',
    `city_name` VARCHAR(50) DEFAULT NULL COMMENT '市级名称',
    `district_code` VARCHAR(20) DEFAULT NULL COMMENT '区级区划编号',
    `district_name` VARCHAR(50) DEFAULT NULL COMMENT '区级名称',
    `detail` VARCHAR(200) DEFAULT NULL COMMENT '详细地址',
    `label` VARCHAR(20) DEFAULT NULL COMMENT '标签',
    `is_default` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否默认 0 否 1是',
    `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
    `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
    `create_user` BIGINT DEFAULT NULL COMMENT '创建人',
    `update_user` BIGINT DEFAULT NULL COMMENT '修改人',
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='地址簿表';

-- 测试用户数据（确保user表有测试用户）
INSERT IGNORE INTO `user` (`id`, `openid`, `name`, `phone`, `id_number`, `avatar`, `create_time`)
VALUES 
(1, 'openid_001', '张三', '13800138001', '110101199001011234', 'avatar_url_1', '2023-01-01 10:00:00'),
(2, 'openid_002', '李四', '13800138002', '110101199002022345', 'avatar_url_2', '2023-01-02 11:00:00'),
(3, 'openid_003', '王五', '13800138003', '110101199003033456', 'avatar_url_3', '2023-01-03 12:00:00');

-- 测试地址数据
INSERT INTO `address_book` 
(`user_id`, `consignee`, `phone`, `sex`, `province_code`, `province_name`, `city_code`, `city_name`, `district_code`, `district_name`, `detail`, `label`, `is_default`, `create_time`, `update_time`, `create_user`, `update_user`)
VALUES
-- 用户1的地址
(1, '张三', '13800138001', '1', '110000', '北京市', '110100', '北京市', '110101', '东城区', '王府井大街1号', '家', 1, '2023-01-10 10:00:00', '2023-01-10 10:00:00', 1, 1),
(1, '张三', '13800138001', '1', '110000', '北京市', '110100', '北京市', '110102', '西城区', '金融街18号', '公司', 0, '2023-01-11 11:00:00', '2023-01-11 11:00:00', 1, 1),
(1, '张小红', '13800138004', '0', '110000', '北京市', '110100', '北京市', '110105', '朝阳区', '三里屯SOHO', '女友', 0, '2023-01-12 12:00:00', '2023-01-12 12:00:00', 1, 1),

-- 用户2的地址
(2, '李四', '13800138002', '1', '310000', '上海市', '310100', '上海市', '310101', '黄浦区', '南京东路100号', '家', 1, '2023-01-13 10:00:00', '2023-01-13 10:00:00', 2, 2),
(2, '李四', '13800138002', '1', '310000', '上海市', '310100', '上海市', '310104', '徐汇区', '徐家汇漕溪北路', '公司', 0, '2023-01-14 11:00:00', '2023-01-14 11:00:00', 2, 2),

-- 用户3的地址
(3, '王五', '13800138003', '1', '440000', '广东省', '440100', '广州市', '440106', '天河区', '天河路385号', '家', 1, '2023-01-15 10:00:00', '2023-01-15 10:00:00', 3, 3),
(3, '王妈妈', '13800138005', '0', '440000', '广东省', '440100', '广州市', '440104', '越秀区', '中山五路100号', '父母家', 0, '2023-01-16 11:00:00', '2023-01-16 11:00:00', 3, 3),
(3, '王五', '13800138003', '1', '440300', '深圳市', '440300', '深圳市', '440305', '南山区', '科技园南区', '出差', 0, '2023-01-17 12:00:00', '2023-01-17 12:00:00', 3, 3);
