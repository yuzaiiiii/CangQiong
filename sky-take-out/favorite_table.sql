-- 创建收藏表
CREATE TABLE favorite (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    user_id BIGINT NOT NULL COMMENT '用户id',
    dish_id BIGINT COMMENT '菜品id',
    setmeal_id BIGINT COMMENT '套餐id',
    create_time DATETIME NOT NULL COMMENT '创建时间'
) COMMENT '用户收藏表';

-- 添加索引
CREATE INDEX idx_user_id ON favorite(user_id);
CREATE INDEX idx_dish_id ON favorite(dish_id);
CREATE INDEX idx_setmeal_id ON favorite(setmeal_id);
CREATE INDEX idx_user_dish ON favorite(user_id, dish_id);
CREATE INDEX idx_user_setmeal ON favorite(user_id, setmeal_id);
