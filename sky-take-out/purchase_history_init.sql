-- 购买历史表
CREATE TABLE IF NOT EXISTS `purchase_history` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `order_id` bigint NOT NULL COMMENT '订单ID',
  `dish_id` bigint DEFAULT NULL COMMENT '菜品ID',
  `setmeal_id` bigint DEFAULT NULL COMMENT '套餐ID',
  `name` varchar(255) DEFAULT NULL COMMENT '商品名称',
  `image` varchar(500) DEFAULT NULL COMMENT '商品图片',
  `number` int DEFAULT '0' COMMENT '购买数量',
  `amount` decimal(10,2) DEFAULT '0.00' COMMENT '总金额',
  `dish_flavor` varchar(255) DEFAULT NULL COMMENT '口味',
  `purchase_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '购买时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_order_id` (`order_id`),
  KEY `idx_dish_id` (`dish_id`),
  KEY `idx_purchase_time` (`purchase_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='购买历史表';

-- 菜品销售统计表
CREATE TABLE IF NOT EXISTS `dish_sales` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `dish_id` bigint NOT NULL COMMENT '菜品ID',
  `dish_name` varchar(255) DEFAULT NULL COMMENT '菜品名称',
  `total_sales` int DEFAULT '0' COMMENT '总销售数量',
  `total_amount` decimal(12,2) DEFAULT '0.00' COMMENT '总销售金额',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_dish_id` (`dish_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='菜品销售统计表';

-- 测试数据 - 购买历史记录
-- 假设已存在用户ID为1、2、3，订单ID为1、2、3，菜品ID为1、2、3、4、5的记录
INSERT INTO `purchase_history` (`user_id`, `order_id`, `dish_id`, `setmeal_id`, `name`, `image`, `number`, `amount`, `dish_flavor`, `purchase_time`) VALUES
(1, 1, 1, NULL, '宫保鸡丁', 'https://example.com/gongbao.jpg', 1, 28.00, '微辣', '2025-02-20 12:30:00'),
(1, 1, 2, NULL, '鱼香肉丝', 'https://example.com/yuxiang.jpg', 1, 32.00, NULL, '2025-02-20 12:30:00'),
(1, 2, 3, NULL, '麻婆豆腐', 'https://example.com/mapo.jpg', 2, 36.00, '中辣', '2025-02-21 18:45:00'),
(2, 3, 1, NULL, '宫保鸡丁', 'https://example.com/gongbao.jpg', 1, 28.00, NULL, '2025-02-21 19:00:00'),
(2, 3, 4, NULL, '回锅肉', 'https://example.com/huiguo.jpg', 2, 76.00, '微辣', '2025-02-21 19:00:00'),
(2, 4, 5, NULL, '酸菜鱼', 'https://example.com/suancai.jpg', 1, 58.00, NULL, '2025-02-22 12:15:00'),
(3, 5, 1, NULL, '宫保鸡丁', 'https://example.com/gongbao.jpg', 3, 84.00, '特辣', '2025-02-22 12:30:00'),
(3, 5, 2, NULL, '鱼香肉丝', 'https://example.com/yuxiang.jpg', 1, 32.00, NULL, '2025-02-22 12:30:00'),
(1, 6, 3, NULL, '麻婆豆腐', 'https://example.com/mapo.jpg', 1, 18.00, NULL, '2025-02-23 11:45:00'),
(1, 7, 1, NULL, '宫保鸡丁', 'https://example.com/gongbao.jpg', 2, 56.00, '微辣', '2025-02-24 13:00:00');

-- 测试数据 - 菜品销售统计
INSERT INTO `dish_sales` (`dish_id`, `dish_name`, `total_sales`, `total_amount`, `update_time`) VALUES
(1, '宫保鸡丁', 7, 196.00, '2025-02-24 13:00:00'),
(2, '鱼香肉丝', 3, 96.00, '2025-02-22 12:30:00'),
(3, '麻婆豆腐', 3, 54.00, '2025-02-23 11:45:00'),
(4, '回锅肉', 2, 76.00, '2025-02-21 19:00:00'),
(5, '酸菜鱼', 1, 58.00, '2025-02-22 12:15:00');
