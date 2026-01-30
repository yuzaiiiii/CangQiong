-- 购买历史表
CREATE TABLE `purchase_history` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `order_id` bigint(20) NOT NULL COMMENT '订单ID',
  `order_number` varchar(50) NOT NULL COMMENT '订单号',
  `total_amount` decimal(10,2) NOT NULL COMMENT '订单总金额',
  `order_time` datetime NOT NULL COMMENT '下单时间',
  `payment_time` datetime DEFAULT NULL COMMENT '支付时间',
  `status` int(11) NOT NULL DEFAULT '1' COMMENT '订单状态 1待付款 2待接单 3已接单 4派送中 5已完成 6已取消',
  `payment_status` int(11) NOT NULL DEFAULT '0' COMMENT '支付状态 0未支付 1已支付 2退款',
  `payment_method` int(11) DEFAULT NULL COMMENT '支付方式 1微信 2支付宝',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_order_id` (`order_id`),
  KEY `idx_order_time` (`order_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='购买历史表';

-- 购买历史详情表
CREATE TABLE `purchase_history_detail` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `purchase_history_id` bigint(20) NOT NULL COMMENT '购买历史ID',
  `dish_id` bigint(20) DEFAULT NULL COMMENT '菜品ID',
  `setmeal_id` bigint(20) DEFAULT NULL COMMENT '套餐ID',
  `name` varchar(50) NOT NULL COMMENT '名称',
  `image` varchar(255) DEFAULT NULL COMMENT '图片',
  `quantity` int(11) NOT NULL COMMENT '数量',
  `amount` decimal(10,2) NOT NULL COMMENT '金额',
  `flavor` varchar(255) DEFAULT NULL COMMENT '口味',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_purchase_history_id` (`purchase_history_id`),
  KEY `idx_dish_id` (`dish_id`),
  KEY `idx_setmeal_id` (`setmeal_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='购买历史详情表';

-- 菜品销售统计表
CREATE TABLE `dish_sales_statistics` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `dish_id` bigint(20) NOT NULL COMMENT '菜品ID',
  `dish_name` varchar(50) NOT NULL COMMENT '菜品名称',
  `dish_image` varchar(255) DEFAULT NULL COMMENT '菜品图片',
  `total_quantity` int(11) NOT NULL DEFAULT '0' COMMENT '总销售数量',
  `total_amount` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT '总销售金额',
  `order_count` int(11) NOT NULL DEFAULT '0' COMMENT '订单数量',
  `last_order_time` datetime DEFAULT NULL COMMENT '最后下单时间',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_dish_id` (`dish_id`),
  KEY `idx_total_quantity` (`total_quantity`),
  KEY `idx_total_amount` (`total_amount`),
  KEY `idx_last_order_time` (`last_order_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜品销售统计表';

-- 套餐销售统计表
CREATE TABLE `setmeal_sales_statistics` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `setmeal_id` bigint(20) NOT NULL COMMENT '套餐ID',
  `setmeal_name` varchar(50) NOT NULL COMMENT '套餐名称',
  `setmeal_image` varchar(255) DEFAULT NULL COMMENT '套餐图片',
  `total_quantity` int(11) NOT NULL DEFAULT '0' COMMENT '总销售数量',
  `total_amount` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT '总销售金额',
  `order_count` int(11) NOT NULL DEFAULT '0' COMMENT '订单数量',
  `last_order_time` datetime DEFAULT NULL COMMENT '最后下单时间',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_setmeal_id` (`setmeal_id`),
  KEY `idx_total_quantity` (`total_quantity`),
  KEY `idx_total_amount` (`total_amount`),
  KEY `idx_last_order_time` (`last_order_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='套餐销售统计表';