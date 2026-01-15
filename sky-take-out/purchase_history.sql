-- 创建购买历史记录表
CREATE TABLE purchase_history (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键id',
    user_id BIGINT NOT NULL COMMENT '用户id',
    dish_id BIGINT NOT NULL COMMENT '菜品id',
    dish_name VARCHAR(100) NOT NULL COMMENT '菜品名称',
    dish_flavor VARCHAR(100) COMMENT '菜品口味',
    dish_image VARCHAR(200) COMMENT '菜品图片',
    number INT NOT NULL DEFAULT 1 COMMENT '购买数量',
    amount DECIMAL(10, 2) NOT NULL COMMENT '购买金额',
    order_id BIGINT COMMENT '关联的订单id',
    create_time DATETIME NOT NULL COMMENT '创建时间',
    INDEX idx_user_id (user_id),
    INDEX idx_dish_id (dish_id),
    INDEX idx_order_id (order_id),
    INDEX idx_create_time (create_time),
    FOREIGN KEY (user_id) REFERENCES user(id),
    FOREIGN KEY (dish_id) REFERENCES dish(id),
    FOREIGN KEY (order_id) REFERENCES orders(id)
) COMMENT = '购买历史记录表';

-- 菜品购买统计表
CREATE TABLE dish_purchase_statistics (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键id',
    dish_id BIGINT NOT NULL COMMENT '菜品id',
    dish_name VARCHAR(100) NOT NULL COMMENT '菜品名称',
    total_purchases INT NOT NULL DEFAULT 0 COMMENT '总购买次数',
    total_sales DECIMAL(15, 2) NOT NULL DEFAULT 0 COMMENT '总销售额',
    update_time DATETIME NOT NULL COMMENT '更新时间',
    UNIQUE KEY uk_dish_id (dish_id),
    FOREIGN KEY (dish_id) REFERENCES dish(id)
) COMMENT = '菜品购买统计表';
