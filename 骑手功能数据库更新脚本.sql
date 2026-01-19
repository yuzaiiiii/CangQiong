-- 骑手功能数据库更新脚本

-- 1. 创建骑手表
CREATE TABLE IF NOT EXISTS `rider` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `username` varchar(32) NOT NULL COMMENT '用户名',
  `password` varchar(64) NOT NULL COMMENT '密码',
  `name` varchar(32) NOT NULL COMMENT '姓名',
  `phone` varchar(11) NOT NULL COMMENT '手机号',
  `sex` varchar(2) DEFAULT NULL COMMENT '性别',
  `id_number` varchar(18) DEFAULT NULL COMMENT '身份证号',
  `vehicle_type` varchar(32) DEFAULT NULL COMMENT '车辆类型',
  `vehicle_number` varchar(32) DEFAULT NULL COMMENT '车辆号码',
  `status` int DEFAULT '1' COMMENT '状态 1启用 0禁用',
  `order_count` int DEFAULT '0' COMMENT '接单数量',
  `completed_orders` int DEFAULT '0' COMMENT '完成订单数量',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `create_user` bigint DEFAULT NULL COMMENT '创建人',
  `update_user` bigint DEFAULT NULL COMMENT '修改人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='骑手表';

-- 2. 更新订单表，添加骑手相关字段
ALTER TABLE `orders` 
ADD COLUMN IF NOT EXISTS `rider_id` bigint DEFAULT NULL COMMENT '骑手id' AFTER `tableware_number`,
ADD COLUMN IF NOT EXISTS `rider_name` varchar(32) DEFAULT NULL COMMENT '骑手姓名' AFTER `rider_id`,
ADD COLUMN IF NOT EXISTS `rider_phone` varchar(11) DEFAULT NULL COMMENT '骑手电话' AFTER `rider_name`;

-- 3. 插入测试骑手数据
INSERT INTO `rider` (`username`, `password`, `name`, `phone`, `sex`, `id_number`, `vehicle_type`, `vehicle_number`, `status`, `order_count`, `completed_orders`, `create_time`, `update_time`) VALUES
('rider001', 'e10adc3949ba59abbe56e057f20f883e', '张三', '13800138001', '1', '110101199001011234', '电动车', '京A12345', 1, 5, 4, NOW(), NOW()),
('rider002', 'e10adc3949ba59abbe56e057f20f883e', '李四', '13800138002', '1', '110101199002021234', '电动车', '京A54321', 1, 8, 7, NOW(), NOW()),
('rider003', 'e10adc3949ba59abbe56e057f20f883e', '王五', '13800138003', '1', '110101199003031234', '摩托车', '京A67890', 1, 3, 2, NOW(), NOW());

-- 说明：
-- 1. 密码 '123456' 的MD5加密值为 'e10adc3949ba59abbe56e057f20f883e'
-- 2. 测试骑手账号：
--    - rider001 / 123456 (张三)
--    - rider002 / 123456 (李四)
--    - rider003 / 123456 (王五)
-- 3. 骑手状态：1-启用，0-禁用
-- 4. order_count: 接单总数
-- 5. completed_orders: 已完成订单数
