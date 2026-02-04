-- ============================================
-- 外卖小程序系统数据库更新脚本
-- 功能：购物车口味选择、数量修改、备注功能（含历史备注）
-- ============================================

-- 1. 创建用户历史备注表
CREATE TABLE IF NOT EXISTS `user_remark` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `remark` VARCHAR(255) NOT NULL COMMENT '备注内容',
    `use_count` INT DEFAULT 1 COMMENT '使用次数',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    INDEX `idx_user_id` (`user_id`),
    UNIQUE KEY `uk_user_remark` (`user_id`, `remark`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户历史备注表';

-- 2. 修改购物车表 - 添加口味详情字段（存储JSON格式的口味选择）
ALTER TABLE `shopping_cart` 
ADD COLUMN IF NOT EXISTS `flavor_details` VARCHAR(500) DEFAULT NULL COMMENT '口味详情JSON，如：{"辣度":"微辣","甜度":"少糖"}';

-- 3. 修改订单明细表 - 添加口味详情字段
ALTER TABLE `order_detail` 
ADD COLUMN IF NOT EXISTS `flavor_details` VARCHAR(500) DEFAULT NULL COMMENT '口味详情JSON';

-- 4. 修改订单明细表 - 添加菜品备注字段
ALTER TABLE `order_detail` 
ADD COLUMN IF NOT EXISTS `remark` VARCHAR(255) DEFAULT NULL COMMENT '菜品备注';

-- 5. 插入测试数据 - 菜品口味数据
-- 假设已有菜品ID为1-5的菜品，这里添加口味选项

-- 为菜品1（假设是宫保鸡丁）添加口味
INSERT INTO `dish_flavor` (`dish_id`, `name`, `value`) VALUES
(1, '辣度', '["不辣", "微辣", "中辣", "特辣"]'),
(1, '甜度', '["无糖", "少糖", "正常", "多糖"]')
ON DUPLICATE KEY UPDATE `value` = VALUES(`value`);

-- 为菜品2（假设是红烧肉）添加口味
INSERT INTO `dish_flavor` (`dish_id`, `name`, `value`) VALUES
(2, '肥瘦', '["偏瘦", "适中", "偏肥"]'),
(2, '口味', '["清淡", "正常", "浓郁"]')
ON DUPLICATE KEY UPDATE `value` = VALUES(`value`);

-- 为菜品3（假设是炒饭）添加口味
INSERT INTO `dish_flavor` (`dish_id`, `name`, `value`) VALUES
(3, '加料', '["不加蛋", "加蛋", "加双蛋", "加火腿"]'),
(3, '油量', '["少油", "正常", "多油"]')
ON DUPLICATE KEY UPDATE `value` = VALUES(`value`);

-- 6. 插入测试数据 - 用户历史备注
-- 假设用户ID为1
INSERT INTO `user_remark` (`user_id`, `remark`, `use_count`, `create_time`) VALUES
(1, '不要葱', 5, NOW()),
(1, '少油少盐', 3, NOW()),
(1, '多加米饭', 2, NOW()),
(1, '辣一点', 4, NOW()),
(1, '打包严实一点', 1, NOW())
ON DUPLICATE KEY UPDATE `use_count` = `use_count` + 1;

-- 7. 插入测试数据 - 购物车数据（带口味选择）
-- 清空测试用户的购物车
DELETE FROM `shopping_cart` WHERE `user_id` = 1;

-- 添加带口味的购物车商品
INSERT INTO `shopping_cart` 
(`name`, `user_id`, `dish_id`, `setmeal_id`, `dish_flavor`, `flavor_details`, `number`, `amount`, `image`, `create_time`) 
VALUES
('宫保鸡丁', 1, 1, NULL, '微辣,少糖', '{"辣度":"微辣","甜度":"少糖"}', 2, 38.00, 'dish/gongbaojiding.jpg', NOW()),
('红烧肉', 1, 2, NULL, '适中,浓郁', '{"肥瘦":"适中","口味":"浓郁"}', 1, 48.00, 'dish/hongshaorou.jpg', NOW()),
('扬州炒饭', 1, 3, NULL, '加蛋,少油', '{"加料":"加蛋","油量":"少油"}', 1, 22.00, 'dish/chaofan.jpg', NOW());

-- ============================================
-- 查询测试数据
-- ============================================

-- 查询用户历史备注
-- SELECT * FROM `user_remark` WHERE `user_id` = 1 ORDER BY `use_count` DESC;

-- 查询购物车（带口味详情）
-- SELECT * FROM `shopping_cart` WHERE `user_id` = 1;

-- 查询菜品口味
-- SELECT * FROM `dish_flavor` WHERE `dish_id` IN (1, 2, 3);
