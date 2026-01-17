-- 地址簿表
CREATE TABLE IF NOT EXISTS address_book (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
    user_id BIGINT NOT NULL COMMENT '用户id',
    consignee VARCHAR(50) NOT NULL COMMENT '收货人',
    phone VARCHAR(20) NOT NULL COMMENT '手机号',
    sex VARCHAR(2) COMMENT '性别 0 女 1 男',
    province_code VARCHAR(12) COMMENT '省级区划编号',
    province_name VARCHAR(32) COMMENT '省级名称',
    city_code VARCHAR(12) COMMENT '市级区划编号',
    city_name VARCHAR(32) COMMENT '市级名称',
    district_code VARCHAR(12) COMMENT '区级区划编号',
    district_name VARCHAR(32) COMMENT '区级名称',
    detail VARCHAR(200) COMMENT '详细地址',
    label VARCHAR(100) COMMENT '标签',
    is_default INT DEFAULT 0 COMMENT '是否默认 0否 1是',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='地址簿';

-- 订单表
CREATE TABLE IF NOT EXISTS orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
    number VARCHAR(50) NOT NULL COMMENT '订单号',
    status INT DEFAULT 1 COMMENT '订单状态 1待付款 2待接单 3已接单 4派送中 5已完成 6已取消',
    user_id BIGINT NOT NULL COMMENT '下单用户id',
    address_book_id BIGINT COMMENT '地址id',
    order_time DATETIME NOT NULL COMMENT '下单时间',
    checkout_time DATETIME COMMENT '结账时间',
    pay_method INT COMMENT '支付方式 1微信，2支付宝',
    pay_status INT DEFAULT 0 COMMENT '支付状态 0未支付 1已支付 2退款',
    amount DECIMAL(10,2) NOT NULL COMMENT '实收金额',
    remark VARCHAR(200) COMMENT '备注',
    user_name VARCHAR(32) COMMENT '用户名',
    phone VARCHAR(20) COMMENT '手机号',
    address VARCHAR(200) COMMENT '地址',
    consignee VARCHAR(32) COMMENT '收货人',
    cancel_reason VARCHAR(200) COMMENT '订单取消原因',
    rejection_reason VARCHAR(200) COMMENT '订单拒绝原因',
    cancel_time DATETIME COMMENT '订单取消时间',
    estimated_delivery_time DATETIME COMMENT '预计送达时间',
    delivery_status INT DEFAULT 1 COMMENT '配送状态  1立即送出  0选择具体时间',
    delivery_time DATETIME COMMENT '送达时间',
    pack_amount INT DEFAULT 0 COMMENT '打包费',
    tableware_number INT DEFAULT 0 COMMENT '餐具数量',
    tableware_status INT DEFAULT 1 COMMENT '餐具数量状态  1按餐量提供  0选择具体数量',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单';

-- 用户表
CREATE TABLE IF NOT EXISTS user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
    openid VARCHAR(45) NOT NULL COMMENT '微信openid',
    name VARCHAR(32) COMMENT '姓名',
    phone VARCHAR(11) COMMENT '手机号',
    sex VARCHAR(2) COMMENT '性别 0 女 1 男',
    id_number VARCHAR(18) COMMENT '身份证号',
    avatar VARCHAR(500) COMMENT '头像',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户信息';

-- 插入测试用户数据
INSERT INTO user (id, openid, name, phone, sex) VALUES
(1, 'openid123456', '张三', '13800138000', '1'),
(2, 'openid654321', '李四', '13900139000', '0'),
(3, 'openid789012', '王五', '13700137000', '1');

-- 插入测试地址簿数据
INSERT INTO address_book (user_id, consignee, phone, sex, province_code, province_name, city_code, city_name, district_code, district_name, detail, label, is_default) VALUES
(1, '张三', '13800138000', '1', '110000', '北京市', '110100', '北京市', '110101', '东城区', '朝阳门街道1号', '家', 1),
(1, '张三', '13800138000', '1', '110000', '北京市', '110100', '北京市', '110105', '朝阳区', '望京街道2号', '公司', 0),
(1, '张三', '13800138000', '1', '310000', '上海市', '310100', '上海市', '310104', '徐汇区', '徐家汇街道3号', '学校', 0),
(2, '李四', '13900139000', '0', '440000', '广东省', '440300', '深圳市', '440305', '南山区', '科技园4号', '家', 1),
(2, '李四', '13900139000', '0', '440000', '广东省', '440300', '深圳市', '440304', '福田区', '华强北5号', '公司', 0),
(3, '王五', '13700137000', '1', '330000', '浙江省', '330100', '杭州市', '330102', '上城区', '西湖大道6号', '家', 1);

-- 插入测试订单数据
INSERT INTO orders (number, status, user_id, address_book_id, order_time, amount, remark, user_name, phone, address, consignee, pack_amount, tableware_number) VALUES
('20250117001', 5, 1, 1, '2025-01-17 10:00:00', 58.00, '不要辣', '张三', '13800138000', '北京市东城区朝阳门街道1号', '张三', 2, 1),
('20250117002', 5, 1, 2, '2025-01-17 12:00:00', 45.00, NULL, '张三', '13800138000', '北京市朝阳区望京街道2号', '张三', 1, 2),
('20250117003', 5, 2, 4, '2025-01-17 11:30:00', 72.50, '多放醋', '李四', '13900139000', '广东省深圳市南山区科技园4号', '李四', 3, 3),
('20250117004', 3, 1, 1, '2025-01-17 14:00:00', 88.00, NULL, '张三', '13800138000', '北京市东城区朝阳门街道1号', '张三', 2, 1),
('20250117005', 2, 3, 6, '2025-01-17 15:00:00', 35.00, '少油', '王五', '13700137000', '浙江省杭州市上城区西湖大道6号', '王五', 1, 2);
