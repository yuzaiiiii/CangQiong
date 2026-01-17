-- =====================================
-- 外卖小程序系统 - 收货地址数据库脚本
-- =====================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS sky_take_out DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE sky_take_out;

-- =====================================
-- 1. 用户表（假设已存在）
-- =====================================
CREATE TABLE IF NOT EXISTS user (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
    openid VARCHAR(100) DEFAULT NULL COMMENT '微信openid',
    name VARCHAR(20) DEFAULT NULL COMMENT '姓名',
    phone VARCHAR(11) DEFAULT NULL COMMENT '手机号',
    sex VARCHAR(2) DEFAULT NULL COMMENT '性别',
    id_number VARCHAR(18) DEFAULT NULL COMMENT '身份证号',
    avatar VARCHAR(500) DEFAULT NULL COMMENT '头像',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_openid (openid)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- =====================================
-- 2. 地址簿表
-- =====================================
CREATE TABLE IF NOT EXISTS address_book (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
    user_id BIGINT NOT NULL COMMENT '用户id',
    consignee VARCHAR(50) NOT NULL COMMENT '收货人',
    phone VARCHAR(11) NOT NULL COMMENT '手机号',
    sex VARCHAR(2) DEFAULT NULL COMMENT '性别 0女 1男',
    province_code VARCHAR(20) DEFAULT NULL COMMENT '省级区划编号',
    province_name VARCHAR(50) DEFAULT NULL COMMENT '省级名称',
    city_code VARCHAR(20) DEFAULT NULL COMMENT '市级区划编号',
    city_name VARCHAR(50) DEFAULT NULL COMMENT '市级名称',
    district_code VARCHAR(20) DEFAULT NULL COMMENT '区级区划编号',
    district_name VARCHAR(50) DEFAULT NULL COMMENT '区级名称',
    detail VARCHAR(200) NOT NULL COMMENT '详细地址',
    label VARCHAR(50) DEFAULT NULL COMMENT '标签',
    is_default TINYINT NOT NULL DEFAULT 0 COMMENT '是否默认 0否 1是',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    KEY idx_user_id (user_id),
    CONSTRAINT fk_address_book_user FOREIGN KEY (user_id) REFERENCES user (id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='地址簿表';

-- =====================================
-- 3. 订单表（假设已存在，需要添加地址相关字段）
-- =====================================
CREATE TABLE IF NOT EXISTS orders (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
    number VARCHAR(50) NOT NULL COMMENT '订单号',
    status INT NOT NULL DEFAULT 1 COMMENT '订单状态 1待付款 2待接单 3已接单 4派送中 5已完成 6已取消',
    user_id BIGINT NOT NULL COMMENT '下单用户id',
    address_book_id BIGINT DEFAULT NULL COMMENT '地址id',
    order_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '下单时间',
    checkout_time DATETIME DEFAULT NULL COMMENT '结账时间',
    pay_method INT DEFAULT NULL COMMENT '支付方式 1微信 2支付宝',
    pay_status INT DEFAULT 0 COMMENT '支付状态 0未支付 1已支付 2退款',
    amount DECIMAL(10,2) NOT NULL COMMENT '实收金额',
    remark VARCHAR(200) DEFAULT NULL COMMENT '备注',
    user_name VARCHAR(50) DEFAULT NULL COMMENT '用户名',
    phone VARCHAR(11) DEFAULT NULL COMMENT '手机号',
    province_name VARCHAR(50) DEFAULT NULL COMMENT '省份',
    city_name VARCHAR(50) DEFAULT NULL COMMENT '城市',
    district_name VARCHAR(50) DEFAULT NULL COMMENT '区县',
    address VARCHAR(200) DEFAULT NULL COMMENT '详细地址',
    consignee VARCHAR(50) DEFAULT NULL COMMENT '收货人',
    cancel_reason VARCHAR(200) DEFAULT NULL COMMENT '订单取消原因',
    rejection_reason VARCHAR(200) DEFAULT NULL COMMENT '订单拒绝原因',
    cancel_time DATETIME DEFAULT NULL COMMENT '订单取消时间',
    estimated_delivery_time DATETIME DEFAULT NULL COMMENT '预计送达时间',
    delivery_status INT DEFAULT 1 COMMENT '配送状态 1立即送出 0选择具体时间',
    delivery_time DATETIME DEFAULT NULL COMMENT '送达时间',
    pack_amount INT DEFAULT 0 COMMENT '打包费',
    tableware_number INT DEFAULT 0 COMMENT '餐具数量',
    tableware_status INT DEFAULT 1 COMMENT '餐具数量状态 1按餐量提供 0选择具体数量',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_number (number),
    KEY idx_user_id (user_id),
    KEY idx_status (status),
    KEY idx_order_time (order_time),
    CONSTRAINT fk_orders_user FOREIGN KEY (user_id) REFERENCES user (id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';

-- =====================================
-- 4. 插入测试数据
-- =====================================

-- 插入测试用户
INSERT INTO user (openid, name, phone, sex, id_number, avatar) VALUES
('test_openid_001', '张三', '13800138001', '1', '110101199001011234', '/avatar/zhangsan.jpg'),
('test_openid_002', '李四', '13800138002', '0', '110101199001015678', '/avatar/lisi.jpg');

-- 插入测试地址（用户1）
INSERT INTO address_book (user_id, consignee, phone, sex, province_code, province_name, city_code, city_name, district_code, district_name, detail, label, is_default) VALUES
(1, '张三', '13800138001', '1', '110000', '北京市', '110100', '北京市', '110101', '东城区', '建国门内大街18号', '公司', 1),
(1, '张三', '13800138001', '1', '110000', '北京市', '110100', '北京市', '110105', '朝阳区', '光华路8号和乔大厦', '家', 0),
(1, '张三', '13800138001', '1', '110000', '北京市', '110100', '北京市', '110108', '海淀区', '中关村南大街5号', '学校', 0);

-- 插入测试地址（用户2）
INSERT INTO address_book (user_id, consignee, phone, sex, province_code, province_name, city_code, city_name, district_code, district_name, detail, label, is_default) VALUES
(2, '李四', '13800138002', '0', '310000', '上海市', '310100', '上海市', '310104', '徐汇区', '淮海中路100号', '家', 1),
(2, '李四', '13800138002', '0', '310000', '上海市', '310100', '上海市', '310101', '黄浦区', '南京东路123号', '公司', 0);

-- 插入测试订单
INSERT INTO orders (number, status, user_id, address_book_id, pay_method, pay_status, amount, remark, user_name, phone, province_name, city_name, district_name, address, consignee, pack_amount, tableware_number, tableware_status) VALUES
('ORD202401170001', 5, 1, 1, 1, 1, 68.00, '少放辣', '张三', '13800138001', '北京市', '北京市', '东城区', '建国门内大街18号', '张三', 2, 2, 1),
('ORD202401170002', 3, 1, 2, 1, 1, 45.00, '', '张三', '13800138001', '北京市', '北京市', '朝阳区', '光华路8号和乔大厦', '张三', 1, 1, 1),
('ORD202401170003', 4, 2, 4, 1, 1, 88.00, '尽快送达', '李四', '13800138002', '上海市', '上海市', '徐汇区', '淮海中路100号', '李四', 3, 3, 1);

-- =====================================
-- 查询示例
-- =====================================

-- 查询用户1的所有地址
SELECT * FROM address_book WHERE user_id = 1;

-- 查询用户1的默认地址
SELECT * FROM address_book WHERE user_id = 1 AND is_default = 1;

-- 查询订单详情（包含完整地址）
SELECT 
    o.*,
    a.province_name as addr_province,
    a.city_name as addr_city,
    a.district_name as addr_district,
    a.detail as addr_detail
FROM orders o
LEFT JOIN address_book a ON o.address_book_id = a.id
WHERE o.id = 1;