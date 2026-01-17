-- Add note column to shopping_cart table
ALTER TABLE shopping_cart
ADD COLUMN note VARCHAR(500) NULL COMMENT '备注';

-- Add note column to order_detail table
ALTER TABLE order_detail
ADD COLUMN note VARCHAR(500) NULL COMMENT '备注';

-- Create user_note_history table
CREATE TABLE user_note_history (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
    user_id BIGINT NOT NULL COMMENT '用户id',
    note VARCHAR(500) NOT NULL COMMENT '备注内容',
    create_time DATETIME NOT NULL COMMENT '创建时间',
    PRIMARY KEY (id),
    INDEX idx_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户历史备注表';
