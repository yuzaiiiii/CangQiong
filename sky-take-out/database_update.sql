-- 购物车功能增强数据库修改脚本
-- 作者: AI Assistant
-- 日期: 2026-01-17
-- 功能: 添加备注字段和历史备注功能

USE sky_take_out;

-- 1. 修改购物车表，添加备注字段
ALTER TABLE shopping_cart ADD COLUMN remark VARCHAR(500) COMMENT '备注' AFTER dish_flavor;

-- 2. 修改订单明细表，添加备注字段
ALTER TABLE order_detail ADD COLUMN remark VARCHAR(500) COMMENT '备注' AFTER dish_flavor;

-- 3. 创建历史备注表
CREATE TABLE IF NOT EXISTS remark_history (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
    user_id BIGINT NOT NULL COMMENT '用户id',
    remark VARCHAR(500) NOT NULL COMMENT '备注内容',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='历史备注表';

-- 4. 插入一些测试数据
INSERT INTO remark_history (user_id, remark, create_time) VALUES
(1, '不要香菜', NOW()),
(1, '少放辣', NOW()),
(1, '多放米饭', NOW()),
(2, '不要葱姜蒜', NOW()),
(2, '趁热送', NOW());