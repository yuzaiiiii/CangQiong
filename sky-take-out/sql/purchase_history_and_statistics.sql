-- 购买历史表
CREATE TABLE IF NOT EXISTS purchase_history (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    order_id BIGINT NOT NULL COMMENT '订单ID',
    dish_id BIGINT COMMENT '菜品ID',
    setmeal_id BIGINT COMMENT '套餐ID',
    dish_name VARCHAR(255) NOT NULL COMMENT '菜品/套餐名称',
    dish_image VARCHAR(500) COMMENT '菜品/套餐图片',
    quantity INT NOT NULL DEFAULT 1 COMMENT '购买数量',
    amount DECIMAL(10,2) NOT NULL COMMENT '金额',
    purchase_time DATETIME NOT NULL COMMENT '购买时间',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_user_id (user_id),
    INDEX idx_order_id (order_id),
    INDEX idx_dish_id (dish_id),
    INDEX idx_setmeal_id (setmeal_id),
    INDEX idx_purchase_time (purchase_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='购买历史表';

-- 菜品销售统计表
CREATE TABLE IF NOT EXISTS dish_sales_statistics (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    dish_id BIGINT COMMENT '菜品ID',
    setmeal_id BIGINT COMMENT '套餐ID',
    name VARCHAR(255) NOT NULL COMMENT '菜品/套餐名称',
    image VARCHAR(500) COMMENT '图片',
    total_sales INT NOT NULL DEFAULT 0 COMMENT '总销量',
    total_amount DECIMAL(10,2) NOT NULL DEFAULT 0 COMMENT '总销售额',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_dish_id (dish_id),
    INDEX idx_setmeal_id (setmeal_id),
    INDEX idx_total_sales (total_sales)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜品销售统计表';
