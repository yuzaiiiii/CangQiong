-- 外卖小程序系统数据库修改脚本
-- 1. 修改购物车表，添加备注字段
ALTER TABLE `shopping_cart` 
ADD COLUMN `remark` VARCHAR(255) NULL COMMENT '备注' AFTER `image`;

-- 2. 修改订单明细表，添加备注字段
ALTER TABLE `order_detail` 
ADD COLUMN `remark` VARCHAR(255) NULL COMMENT '备注' AFTER `image`;

-- 3. 创建用户历史备注表
CREATE TABLE IF NOT EXISTS `user_remark` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `user_id` BIGINT NOT NULL COMMENT '用户id',
  `remark` VARCHAR(255) NOT NULL COMMENT '备注内容',
  `create_time` DATETIME NOT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`),
  INDEX `idx_user_id` (`user_id`),
  INDEX `idx_user_remark` (`user_id`, `remark`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户历史备注表';

-- 4. 示例数据（可选，用于测试）
-- 插入一些测试用户的历史备注数据
INSERT INTO `user_remark` (`user_id`, `remark`, `create_time`) VALUES 
(1, '不要辣', NOW()),
(1, '少糖', NOW()),
(1, '多放餐具', NOW()),
(1, '不要葱蒜', NOW()),
(1, '尽快送达', NOW());
