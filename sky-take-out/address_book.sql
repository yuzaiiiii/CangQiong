-- 地址簿表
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
    `is_default` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否默认 0否 1是',
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='地址簿';

-- 插入测试数据
INSERT INTO `address_book` (`user_id`, `consignee`, `phone`, `sex`, `province_code`, `province_name`, `city_code`, `city_name`, `district_code`, `district_name`, `detail`, `label`, `is_default`)
VALUES
(1, '张三', '13800138001', '1', '110000', '北京市', '110100', '北京市', '110101', '东城区', '某某街道某某小区1号楼1单元101室', '家', 1),
(1, '李四', '13800138002', '0', '110000', '北京市', '110100', '北京市', '110102', '西城区', '某某路某某号', '公司', 0),
(2, '王五', '13800138003', '1', '310000', '上海市', '310100', '上海市', '310101', '黄浦区', '某某大厦A座2001室', '家', 1),
(2, '赵六', '13800138004', '0', '310000', '上海市', '310100', '上海市', '310104', '徐汇区', '某某科技园3号楼', '公司', 0),
(3, '孙七', '13800138005', '1', '440000', '广东省', '440100', '广州市', '440106', '天河区', '某某路某某巷8号', '家', 1);
