-- 骑手表
CREATE TABLE IF NOT EXISTS rider (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    name VARCHAR(50) NOT NULL COMMENT '骑手姓名',
    phone VARCHAR(20) NOT NULL UNIQUE COMMENT '手机号',
    password VARCHAR(100) COMMENT '密码',
    avatar VARCHAR(500) COMMENT '头像',
    status INT DEFAULT 0 COMMENT '状态 0休息中 1接单中 2配送中',
    current_lat DECIMAL(10, 8) COMMENT '当前纬度',
    current_lng DECIMAL(11, 8) COMMENT '当前经度',
    location_update_time DATETIME COMMENT '位置更新时间',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    is_delete INT DEFAULT 0 COMMENT '是否删除 0否 1是'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='骑手表';

-- 骑手订单关联表
CREATE TABLE IF NOT EXISTS rider_order (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    rider_id BIGINT NOT NULL COMMENT '骑手id',
    order_id BIGINT NOT NULL UNIQUE COMMENT '订单id',
    merchant_lat DECIMAL(10, 8) COMMENT '商家纬度',
    merchant_lng DECIMAL(11, 8) COMMENT '商家经度',
    user_lat DECIMAL(10, 8) COMMENT '用户纬度',
    user_lng DECIMAL(11, 8) COMMENT '用户经度',
    delivery_distance DECIMAL(5, 2) COMMENT '配送距离(公里)',
    estimated_time INT COMMENT '预计配送时间(分钟)',
    accept_time DATETIME COMMENT '接单时间',
    pickup_time DATETIME COMMENT '取餐时间',
    delivery_time DATETIME COMMENT '送达时间',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_rider_id (rider_id),
    INDEX idx_order_id (order_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='骑手订单关联表';

-- 店铺信息表
CREATE TABLE IF NOT EXISTS shop (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    name VARCHAR(100) NOT NULL COMMENT '店铺名称',
    address VARCHAR(200) COMMENT '店铺地址',
    latitude DECIMAL(10, 8) COMMENT '纬度',
    longitude DECIMAL(11, 8) COMMENT '经度',
    phone VARCHAR(20) COMMENT '联系电话',
    business_hours VARCHAR(50) COMMENT '营业时间',
    status INT DEFAULT 1 COMMENT '店铺状态 0休息中 1营业中',
    delivery_range DECIMAL(5, 2) DEFAULT 5.00 COMMENT '配送范围(公里)'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='店铺信息表';

-- 插入测试数据

-- 插入骑手测试数据
INSERT INTO rider (id, name, phone, password, avatar, status, current_lat, current_lng, location_update_time) VALUES
(1, '张骑手', '13800138001', '123456', 'https://example.com/avatar1.jpg', 1, 39.9042, 116.4074, NOW()),
(2, '李骑手', '13800138002', '123456', 'https://example.com/avatar2.jpg', 1, 39.9142, 116.4174, NOW()),
(3, '王骑手', '13800138003', '123456', 'https://example.com/avatar3.jpg', 2, 39.8942, 116.3974, NOW()),
(4, '赵骑手', '13800138004', '123456', 'https://example.com/avatar4.jpg', 0, 39.9242, 116.4274, NOW());

-- 插入店铺测试数据
INSERT INTO shop (id, name, address, latitude, longitude, phone, business_hours, status, delivery_range) VALUES
(1, '苍穹外卖旗舰店', '北京市朝阳区xxx街道xxx号', 39.9042, 116.4074, '010-12345678', '09:00-22:00', 1, 5.00);
