-- 外卖系统数据库脚本
-- 包含商家地址表、用户地址表及相关索引和测试数据

-- ============================================
-- 1. 商家地址表（shop_address）
-- ============================================
CREATE TABLE IF NOT EXISTS `shop_address` (
    `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `name` varchar(100) NOT NULL COMMENT '商家名称',
    `address` varchar(255) NOT NULL COMMENT '商家详细地址',
    `longitude` double NOT NULL COMMENT '经度',
    `latitude` double NOT NULL COMMENT '纬度',
    `province_code` varchar(20) DEFAULT NULL COMMENT '省级区划编号',
    `province_name` varchar(50) DEFAULT NULL COMMENT '省级名称',
    `city_code` varchar(20) DEFAULT NULL COMMENT '市级区划编号',
    `city_name` varchar(50) DEFAULT NULL COMMENT '市级名称',
    `district_code` varchar(20) DEFAULT NULL COMMENT '区级区划编号',
    `district_name` varchar(50) DEFAULT NULL COMMENT '区级名称',
    `phone` varchar(20) DEFAULT NULL COMMENT '联系电话',
    `status` tinyint(1) NOT NULL DEFAULT 1 COMMENT '状态 0禁用 1启用',
    `delivery_radius` double DEFAULT 5.0 COMMENT '配送半径（公里），默认5公里',
    `business_hours` varchar(100) DEFAULT NULL COMMENT '营业时间',
    `description` varchar(500) DEFAULT NULL COMMENT '商家描述',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_status` (`status`),
    KEY `idx_city` (`city_code`),
    KEY `idx_location` (`longitude`, `latitude`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商家地址表';

-- ============================================
-- 2. 用户地址表（address_book）
-- ============================================
CREATE TABLE IF NOT EXISTS `address_book` (
    `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `user_id` bigint(20) NOT NULL COMMENT '用户ID',
    `consignee` varchar(50) NOT NULL COMMENT '收货人',
    `phone` varchar(20) NOT NULL COMMENT '手机号',
    `sex` varchar(2) DEFAULT NULL COMMENT '性别 0 女 1 男',
    `province_code` varchar(20) DEFAULT NULL COMMENT '省级区划编号',
    `province_name` varchar(50) DEFAULT NULL COMMENT '省级名称',
    `city_code` varchar(20) DEFAULT NULL COMMENT '市级区划编号',
    `city_name` varchar(50) DEFAULT NULL COMMENT '市级名称',
    `district_code` varchar(20) DEFAULT NULL COMMENT '区级区划编号',
    `district_name` varchar(50) DEFAULT NULL COMMENT '区级名称',
    `detail` varchar(255) NOT NULL COMMENT '详细地址',
    `label` varchar(50) DEFAULT NULL COMMENT '标签（家、公司、学校等）',
    `longitude` double DEFAULT NULL COMMENT '经度',
    `latitude` double DEFAULT NULL COMMENT '纬度',
    `is_default` tinyint(1) NOT NULL DEFAULT 0 COMMENT '是否默认 0否 1是',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_phone` (`phone`),
    KEY `idx_is_default` (`is_default`),
    KEY `idx_location` (`longitude`, `latitude`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户地址簿表';

-- ============================================
-- 3. 更新用户表（user）
-- ============================================
-- 添加经纬度字段
ALTER TABLE `user` 
ADD COLUMN IF NOT EXISTS `longitude` double DEFAULT NULL COMMENT '经度' AFTER `avatar`,
ADD COLUMN IF NOT EXISTS `latitude` double DEFAULT NULL COMMENT '纬度' AFTER `longitude`;

-- 添加索引
ALTER TABLE `user` 
ADD INDEX IF NOT EXISTS `idx_phone` (`phone`),
ADD INDEX IF NOT EXISTS `idx_openid` (`openid`),
ADD INDEX IF NOT EXISTS `idx_location` (`longitude`, `latitude`);

-- ============================================
-- 4. 插入商家地址测试数据
-- ============================================
INSERT INTO `shop_address` (`name`, `address`, `longitude`, `latitude`, `province_code`, `province_name`, `city_code`, `city_name`, `district_code`, `district_name`, `phone`, `status`, `delivery_radius`, `business_hours`, `description`) VALUES
('北京朝阳店', '北京市朝阳区建国路88号', 116.456789, 39.912345, '110000', '北京市', '110100', '北京市', '110105', '朝阳区', '010-12345678', 1, 5.0, '09:00-22:00', '位于朝阳区核心商圈，交通便利'),
('北京海淀店', '北京市海淀区中关村大街1号', 116.312345, 39.987654, '110000', '北京市', '110100', '北京市', '110108', '海淀区', '010-87654321', 1, 5.0, '09:00-22:00', '位于中关村科技园，服务周边企业'),
('上海浦东店', '上海市浦东新区陆家嘴环路1000号', 121.505876, 31.234567, '310000', '上海市', '310100', '上海市', '310115', '浦东新区', '021-12345678', 1, 5.0, '08:00-23:00', '位于陆家嘴金融中心，服务高端客户'),
('广州天河店', '广州市天河区天河路123号', 113.345678, 23.123456, '440000', '广东省', '440100', '广州市', '440106', '天河区', '020-12345678', 1, 5.0, '09:00-22:00', '位于天河CBD，服务商务人士'),
('深圳南山店', '深圳市南山区科技园南区', 113.945678, 22.543210, '440000', '广东省', '440300', '深圳市', '440305', '南山区', '0755-12345678', 1, 5.0, '09:00-22:00', '位于科技园，服务互联网企业'),
('杭州西湖店', '浙江省杭州市西湖区文三路199号', 120.145678, 30.276543, '330000', '浙江省', '330100', '杭州市', '330106', '西湖区', '0571-12345678', 1, 5.0, '09:00-21:00', '位于西湖区，服务周边居民'),
('成都武侯店', '四川省成都市武侯区人民南路四段', 104.065432, 30.645678, '510000', '四川省', '510100', '成都市', '510107', '武侯区', '028-12345678', 1, 5.0, '09:00-22:00', '位于武侯区，服务城南客户'),
('武汉江汉店', '湖北省武汉市江汉区中山大道', 114.276543, 30.587654, '420000', '湖北省', '420100', '武汉市', '420103', '江汉区', '027-12345678', 1, 5.0, '09:00-22:00', '位于江汉区，服务汉口客户'),
('南京鼓楼店', '江苏省南京市鼓楼区中山路', 118.787654, 32.054321, '320000', '江苏省', '320100', '南京市', '320106', '鼓楼区', '025-12345678', 1, 5.0, '09:00-21:00', '位于鼓楼区，服务市中心客户'),
('西安雁塔店', '陕西省西安市雁塔区小寨西路', 108.945678, 34.234567, '610000', '陕西省', '610100', '西安市', '610113', '雁塔区', '029-12345678', 1, 5.0, '09:00-22:00', '位于雁塔区，服务城南客户');

-- ============================================
-- 5. 插入用户地址测试数据（假设用户ID为1-10）
-- ============================================
INSERT INTO `address_book` (`user_id`, `consignee`, `phone`, `sex`, `province_code`, `province_name`, `city_code`, `city_name`, `district_code`, `district_name`, `detail`, `label`, `longitude`, `latitude`, `is_default`) VALUES
(1, '张三', '13800138001', '1', '110000', '北京市', '110100', '北京市', '110105', '朝阳区', '建国路100号', '家', 116.456789, 39.912345, 1),
(1, '张三', '13800138001', '1', '110000', '北京市', '110100', '北京市', '110105', '朝阳区', '国贸中心A座', '公司', 116.458789, 39.914345, 0),
(2, '李四', '13800138002', '0', '110000', '北京市', '110100', '北京市', '110108', '海淀区', '中关村大街50号', '家', 116.312345, 39.987654, 1),
(3, '王五', '13800138003', '1', '310000', '上海市', '310100', '上海市', '310115', '浦东新区', '陆家嘴环路1001号', '家', 121.506876, 31.235567, 1),
(4, '赵六', '13800138004', '1', '440000', '广东省', '440100', '广州市', '440106', '天河区', '天河路124号', '家', 113.346678, 23.124456, 1),
(5, '钱七', '13800138005', '0', '440000', '广东省', '440300', '深圳市', '440305', '南山区', '科技园南区1号', '家', 113.946678, 22.544210, 1),
(6, '孙八', '13800138006', '1', '330000', '浙江省', '330100', '杭州市', '330106', '西湖区', '文三路200号', '家', 120.146678, 30.277543, 1),
(7, '周九', '13800138007', '1', '510000', '四川省', '510100', '成都市', '510107', '武侯区', '人民南路四段100号', '家', 104.066432, 30.646678, 1),
(8, '吴十', '13800138008', '0', '420000', '湖北省', '420100', '武汉市', '420103', '江汉区', '中山大道50号', '家', 114.277543, 30.588654, 1),
(9, '郑十一', '13800138009', '1', '320000', '江苏省', '320100', '南京市', '320106', '鼓楼区', '中山路100号', '家', 118.788654, 32.055321, 1),
(10, '王十二', '13800138010', '1', '610000', '陕西省', '610100', '西安市', '610113', '雁塔区', '小寨西路50号', '家', 108.946678, 34.235567, 1);

-- ============================================
-- 6. 创建存储过程：计算两点之间的距离
-- ============================================
DELIMITER $$

DROP PROCEDURE IF EXISTS `calculate_distance`$$

CREATE PROCEDURE `calculate_distance`(
    IN lat1 DOUBLE,
    IN lon1 DOUBLE,
    IN lat2 DOUBLE,
    IN lon2 DOUBLE,
    OUT distance DOUBLE
)
BEGIN
    DECLARE dLat DOUBLE;
    DECLARE dLon DOUBLE;
    DECLARE a DOUBLE;
    DECLARE c DOUBLE;
    
    SET dLat = RADIANS(lat2 - lat1);
    SET dLon = RADIANS(lon2 - lon1);
    
    SET a = SIN(dLat / 2) * SIN(dLat / 2) +
            COS(RADIANS(lat1)) * COS(RADIANS(lat2)) *
            SIN(dLon / 2) * SIN(dLon / 2);
    
    SET c = 2 * ATAN2(SQRT(a), SQRT(1 - a));
    
    SET distance = 6371 * c;
END$$

DELIMITER ;

-- ============================================
-- 7. 创建视图：用户地址与商家距离视图
-- ============================================
CREATE OR REPLACE VIEW `v_user_shop_distance` AS
SELECT 
    ab.id AS address_id,
    ab.user_id,
    ab.consignee,
    ab.phone,
    ab.detail AS user_address,
    ab.longitude AS user_longitude,
    ab.latitude AS user_latitude,
    sa.id AS shop_id,
    sa.name AS shop_name,
    sa.address AS shop_address,
    sa.longitude AS shop_longitude,
    sa.latitude AS shop_latitude,
    sa.delivery_radius,
    (
        6371 * ACOS(
            COS(RADIANS(ab.latitude)) * COS(RADIANS(sa.latitude)) *
            COS(RADIANS(sa.longitude) - RADIANS(ab.longitude)) +
            SIN(RADIANS(ab.latitude)) * SIN(RADIANS(sa.latitude))
        )
    ) AS distance
FROM address_book ab
CROSS JOIN shop_address sa
WHERE sa.status = 1;

-- ============================================
-- 8. 创建视图：用户可配送商家视图
-- ============================================
CREATE OR REPLACE VIEW `v_user_available_shops` AS
SELECT DISTINCT
    ab.user_id,
    ab.id AS address_id,
    sa.id AS shop_id,
    sa.name AS shop_name,
    sa.address AS shop_address,
    sa.phone AS shop_phone,
    sa.business_hours,
    sa.description,
    (
        6371 * ACOS(
            COS(RADIANS(ab.latitude)) * COS(RADIANS(sa.latitude)) *
            COS(RADIANS(sa.longitude) - RADIANS(ab.longitude)) +
            SIN(RADIANS(ab.latitude)) * SIN(RADIANS(sa.latitude))
        )
    ) AS distance
FROM address_book ab
JOIN shop_address sa ON sa.status = 1
WHERE (
    6371 * ACOS(
        COS(RADIANS(ab.latitude)) * COS(RADIANS(sa.latitude)) *
        COS(RADIANS(sa.longitude) - RADIANS(ab.longitude)) +
        SIN(RADIANS(ab.latitude)) * SIN(RADIANS(sa.latitude))
    )
) <= sa.delivery_radius
ORDER BY ab.user_id, distance;

-- ============================================
-- 9. 数据库使用说明
-- ============================================
/*
使用说明：

1. 商家地址表（shop_address）
   - 存储所有商家的地址信息
   - 包含经纬度坐标，用于距离计算
   - status字段控制商家是否可用
   - delivery_radius字段可自定义配送半径

2. 用户地址表（address_book）
   - 存储用户的收货地址
   - 每个用户可以有多个地址
   - is_default字段标识默认地址
   - 包含完整的省市区信息

3. 距离计算
   - 使用Haversine公式计算两点之间的球面距离
   - 地球半径设定为6371公里
   - 可通过存储过程calculate_distance计算

4. 视图使用
   - v_user_shop_distance：显示所有用户地址与所有商家的距离
   - v_user_available_shops：显示用户地址可配送的商家列表

5. 索引优化
   - user_id：快速查询用户地址
   - status：快速查询可用商家
   - location（longitude, latitude）：优化地理位置查询
   - phone：快速查询手机号

6. 测试数据
   - 已插入10个商家地址（覆盖全国主要城市）
   - 已插入10个用户地址（每个用户1个默认地址）

示例查询：
-- 查询用户1可配送的商家
SELECT * FROM v_user_available_shops WHERE user_id = 1;

-- 查询北京朝阳店5公里内的用户地址
SELECT * FROM v_user_shop_distance 
WHERE shop_id = 1 AND distance <= 5.0;

-- 使用存储过程计算距离
CALL calculate_distance(39.912345, 116.456789, 39.914345, 116.458789, @distance);
SELECT @distance;
*/
