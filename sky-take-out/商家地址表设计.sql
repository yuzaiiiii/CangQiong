-- 商家地址表（支持多地址）
CREATE TABLE business_address (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    business_name VARCHAR(100) NOT NULL COMMENT '商家名称',
    phone VARCHAR(20) COMMENT '联系电话',
    detail VARCHAR(255) NOT NULL COMMENT '地址详情',
    longitude DOUBLE NOT NULL COMMENT '经度',
    latitude DOUBLE NOT NULL COMMENT '纬度',
    status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_user BIGINT COMMENT '创建人',
    update_user BIGINT COMMENT '更新人'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商家地址表';

-- 用户表新增字段（最后登录时间）
ALTER TABLE user ADD COLUMN last_login_time DATETIME COMMENT '最后登录时间';

-- 地址簿表新增字段（经纬度）
ALTER TABLE address_book ADD COLUMN longitude DOUBLE COMMENT '经度';
ALTER TABLE address_book ADD COLUMN latitude DOUBLE COMMENT '纬度';

-- 用户表手机号唯一索引
ALTER TABLE user ADD UNIQUE INDEX uk_phone(phone);

-- 商家地址表索引（用于快速查询启用的商家地址）
CREATE INDEX idx_business_address_status ON business_address(status);
