-- 为购物车表添加备注字段
ALTER TABLE shopping_cart ADD COLUMN remark VARCHAR(500) NULL COMMENT '商品备注';

-- 为订单明细表添加备注字段
ALTER TABLE order_detail ADD COLUMN remark VARCHAR(500) NULL COMMENT '商品备注';

-- 创建历史备注表
CREATE TABLE history_remark (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    user_id BIGINT NOT NULL COMMENT '用户id',
    remark_content VARCHAR(500) NOT NULL COMMENT '备注内容',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_user_id (user_id)
) COMMENT '历史备注表';

-- 插入测试数据
-- 1. 插入历史备注数据
INSERT INTO history_remark (user_id, remark_content, create_time) VALUES 
(1, '不要辣', '2026-01-17 10:00:00'),
(1, '少辣', '2026-01-17 10:30:00'),
(1, '多加香菜', '2026-01-17 11:00:00'),
(1, '少糖', '2026-01-17 11:30:00'),
(1, '加醋', '2026-01-17 12:00:00'),
(1, '多放蒜', '2026-01-17 12:30:00'),
(1, '不要葱', '2026-01-17 13:00:00'),
(1, '打包', '2026-01-17 13:30:00'),
(1, '尽快送达', '2026-01-17 14:00:00'),
(1, '谢谢', '2026-01-17 14:30:00');
