-- 购买历史表
CREATE TABLE purchase_history (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    dish_id BIGINT COMMENT '菜品ID',
    setmeal_id BIGINT COMMENT '套餐ID',
    order_id BIGINT NOT NULL COMMENT '订单ID',
    dish_name VARCHAR(100) NOT NULL COMMENT '菜品/套餐名称',
    dish_image VARCHAR(255) COMMENT '菜品/套餐图片',
    dish_flavor VARCHAR(50) COMMENT '口味',
    quantity INT NOT NULL DEFAULT 1 COMMENT '购买数量',
    unit_price DECIMAL(10,2) NOT NULL COMMENT '单价',
    total_amount DECIMAL(10,2) NOT NULL COMMENT '总价',
    purchase_time DATETIME NOT NULL COMMENT '购买时间',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT '购买历史表';

-- 创建索引
CREATE INDEX idx_user_id ON purchase_history(user_id);
CREATE INDEX idx_dish_id ON purchase_history(dish_id);
CREATE INDEX idx_setmeal_id ON purchase_history(setmeal_id);
CREATE INDEX idx_order_id ON purchase_history(order_id);
CREATE INDEX idx_purchase_time ON purchase_history(purchase_time);

-- 插入测试数据
-- 假设用户1购买了菜品1、2和套餐1
INSERT INTO purchase_history (user_id, dish_id, setmeal_id, order_id, dish_name, dish_image, dish_flavor, quantity, unit_price, total_amount, purchase_time) VALUES
(1, 1, NULL, 1, '宫保鸡丁', 'https://example.com/dish1.jpg', '微辣', 2, 38.00, 76.00, '2024-01-15 12:30:00'),
(1, 2, NULL, 1, '麻婆豆腐', 'https://example.com/dish2.jpg', '麻辣', 1, 22.00, 22.00, '2024-01-15 12:30:00'),
(1, NULL, 1, 2, '超值双人套餐', 'https://example.com/setmeal1.jpg', NULL, 1, 128.00, 128.00, '2024-01-20 18:45:00'),
(1, 3, NULL, 3, '糖醋里脊', 'https://example.com/dish3.jpg', '酸甜', 1, 42.00, 42.00, '2024-02-01 19:00:00'),
(1, 1, NULL, 4, '宫保鸡丁', 'https://example.com/dish1.jpg', '中辣', 1, 38.00, 38.00, '2024-02-10 12:15:00'),
(2, 4, NULL, 5, '水煮鱼', 'https://example.com/dish4.jpg', '特辣', 1, 68.00, 68.00, '2024-01-18 19:30:00'),
(2, 2, NULL, 5, '麻婆豆腐', 'https://example.com/dish2.jpg', '微辣', 2, 22.00, 44.00, '2024-01-18 19:30:00'),
(2, 1, NULL, 6, '宫保鸡丁', 'https://example.com/dish1.jpg', '微辣', 1, 38.00, 38.00, '2024-02-05 12:00:00'),
(3, 5, NULL, 7, '红烧肉', 'https://example.com/dish5.jpg', NULL, 1, 58.00, 58.00, '2024-01-25 18:00:00'),
(3, 3, NULL, 7, '糖醋里脊', 'https://example.com/dish3.jpg', '酸甜', 1, 42.00, 42.00, '2024-01-25 18:00:00'),
(1, 6, NULL, 8, '清炒时蔬', 'https://example.com/dish6.jpg', NULL, 1, 18.00, 18.00, '2024-02-15 11:30:00'),
(1, 7, NULL, 8, '番茄鸡蛋汤', 'https://example.com/dish7.jpg', NULL, 1, 15.00, 15.00, '2024-02-15 11:30:00'),
(1, 1, NULL, 9, '宫保鸡丁', 'https://example.com/dish1.jpg', '微辣', 2, 38.00, 76.00, '2024-02-20 19:00:00'),
(2, 3, NULL, 10, '糖醋里脊', 'https://example.com/dish3.jpg', '酸甜', 1, 42.00, 42.00, '2024-02-18 12:30:00');
