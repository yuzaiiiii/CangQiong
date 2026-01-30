-- 用户历史备注表
CREATE TABLE `user_remark` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `dish_id` bigint(20) DEFAULT NULL COMMENT '菜品ID',
  `setmeal_id` bigint(20) DEFAULT NULL COMMENT '套餐ID',
  `remark_content` varchar(255) NOT NULL COMMENT '备注内容',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `use_count` int(11) DEFAULT '0' COMMENT '使用次数',
  PRIMARY KEY (`id`),
  KEY `idx_user_dish` (`user_id`, `dish_id`),
  KEY `idx_user_setmeal` (`user_id`, `setmeal_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户历史备注表';

-- 修改购物车表，添加备注字段
ALTER TABLE `shopping_cart` ADD COLUMN `remark` varchar(255) DEFAULT NULL COMMENT '备注' AFTER `dish_flavor`;

-- 修改订单明细表，添加备注字段
ALTER TABLE `order_detail` ADD COLUMN `remark` varchar(255) DEFAULT NULL COMMENT '备注' AFTER `dish_flavor`;

-- 菜品口味表（如果不存在）
CREATE TABLE IF NOT EXISTS `dish_flavor` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `dish_id` bigint(20) NOT NULL COMMENT '菜品ID',
  `name` varchar(50) NOT NULL COMMENT '口味名称',
  `value` varchar(255) DEFAULT NULL COMMENT '口味值（如：辣度、甜度等）',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_dish_id` (`dish_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜品口味表';

-- 插入示例数据
INSERT INTO `user_remark` (`user_id`, `dish_id`, `remark_content`, `create_time`, `use_count`) VALUES
(1, 1, '不要辣', NOW(), 5),
(1, 1, '多放葱', NOW(), 3),
(1, 2, '少盐', NOW(), 2),
(2, 3, '不要香菜', NOW(), 4),
(2, 1, '微辣', NOW(), 6);

-- 插入菜品口味示例数据
INSERT INTO `dish_flavor` (`dish_id`, `name`, `value`, `create_time`) VALUES
(1, '辣度', '不辣,微辣,中辣,特辣', NOW()),
(2, '甜度', '无糖,少糖,正常,多糖', NOW()),
(3, '配料', '加香菜,不加香菜,多加葱', NOW());