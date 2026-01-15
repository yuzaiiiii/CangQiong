-- 购买历史表
CREATE TABLE IF NOT EXISTS purchase_history (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    order_id BIGINT NOT NULL COMMENT '订单ID',
    order_number VARCHAR(50) NOT NULL COMMENT '订单号',
    order_time DATETIME NOT NULL COMMENT '下单时间',
    amount DECIMAL(10, 2) NOT NULL COMMENT '订单金额',
    status INT NOT NULL COMMENT '订单状态 1待付款 2待接单 3已接单 4派送中 5已完成 6已取消',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_user_id (user_id),
    INDEX idx_order_id (order_id),
    INDEX idx_order_time (order_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='购买历史表';

-- 菜品统计表
CREATE TABLE IF NOT EXISTS dish_statistics (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
    dish_id BIGINT NOT NULL COMMENT '菜品ID',
    dish_name VARCHAR(100) NOT NULL COMMENT '菜品名称',
    category_id BIGINT COMMENT '分类ID',
    total_sales INT DEFAULT 0 COMMENT '总销量',
    total_amount DECIMAL(10, 2) DEFAULT 0.00 COMMENT '总金额',
    order_count INT DEFAULT 0 COMMENT '订单数',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    UNIQUE KEY uk_dish_id (dish_id),
    INDEX idx_category_id (category_id),
    INDEX idx_total_sales (total_sales)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜品统计表';
