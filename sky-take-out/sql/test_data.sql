-- 插入测试数据

-- 插入测试用户
INSERT INTO user (id, openid, name, phone, sex, id_number, avatar, create_time) VALUES 
(1, 'openid_test_001', '张三', '13800138001', '1', '110101199001011234', 'https://example.com/avatar1.jpg', NOW()),
(2, 'openid_test_002', '李四', '13800138002', '0', '110101199002022345', 'https://example.com/avatar2.jpg', NOW()),
(3, 'openid_test_003', '王五', '13800138003', '1', '110101199003033456', 'https://example.com/avatar3.jpg', NOW());

-- 插入测试地址簿
INSERT INTO address_book (id, user_id, consignee, phone, sex, province_code, province_name, city_code, city_name, district_code, district_name, detail, label, is_default) VALUES 
(1, 1, '张三', '13800138001', '1', '110000', '北京市', '110100', '北京市', '110101', '东城区', '某某街道1号', '家', 1),
(2, 2, '李四', '13800138002', '0', '310000', '上海市', '310100', '上海市', '310101', '黄浦区', '某某街道2号', '公司', 1),
(3, 3, '王五', '13800138003', '1', '440000', '广东省', '440100', '广州市', '440101', '天河区', '某某街道3号', '家', 1);

-- 插入测试菜品
INSERT INTO dish (id, category_id, name, description, image, price, status, flavor, create_time, update_time, create_user, update_user) VALUES 
(1, 1, '宫保鸡丁', '经典川菜，鸡肉配花生', 'https://example.com/dish1.jpg', 38.00, 1, '辣,微辣', NOW(), NOW(), 1, 1),
(2, 1, '鱼香肉丝', '经典川菜，猪肉配木耳', 'https://example.com/dish2.jpg', 32.00, 1, '辣,微辣', NOW(), NOW(), 1, 1),
(3, 2, '清炒时蔬', '新鲜时令蔬菜', 'https://example.com/dish3.jpg', 18.00, 1, '清淡', NOW(), NOW(), 1, 1),
(4, 2, '蒜蓉西兰花', '新鲜西兰花配蒜蓉', 'https://example.com/dish4.jpg', 22.00, 1, '清淡', NOW(), NOW(), 1, 1),
(5, 3, '红烧肉', '经典红烧肉', 'https://example.com/dish5.jpg', 48.00, 1, '咸甜', NOW(), NOW(), 1, 1),
(6, 3, '糖醋排骨', '酸甜口味排骨', 'https://example.com/dish6.jpg', 42.00, 1, '酸甜', NOW(), NOW(), 1, 1);

-- 插入测试套餐
INSERT INTO setmeal (id, category_id, name, description, image, price, status, create_time, update_time, create_user, update_user) VALUES 
(1, 4, '单人套餐A', '宫保鸡丁+清炒时蔬+米饭', 'https://example.com/setmeal1.jpg', 48.00, 1, NOW(), NOW(), 1, 1),
(2, 4, '单人套餐B', '鱼香肉丝+蒜蓉西兰花+米饭', 'https://example.com/setmeal2.jpg', 45.00, 1, NOW(), NOW(), 1, 1),
(3, 5, '双人套餐', '红烧肉+糖醋排骨+2份时蔬+2份米饭', 'https://example.com/setmeal3.jpg', 98.00, 1, NOW(), NOW(), 1, 1);

-- 插入套餐菜品关联
INSERT INTO setmeal_dish (setmeal_id, dish_id, name, price, copies) VALUES 
(1, 1, '宫保鸡丁', 38.00, 1),
(1, 3, '清炒时蔬', 18.00, 1),
(2, 2, '鱼香肉丝', 32.00, 1),
(2, 4, '蒜蓉西兰花', 22.00, 1),
(3, 5, '红烧肉', 48.00, 1),
(3, 6, '糖醋排骨', 42.00, 1),
(3, 3, '清炒时蔬', 18.00, 2);

-- 插入测试订单
INSERT INTO orders (id, number, user_id, address_book_id, order_time, checkout_time, pay_method, pay_status, amount, status, phone, address, consignee, remark, create_time, update_time) VALUES 
(1, '202301010001', 1, 1, '2023-01-01 12:00:00', '2023-01-01 12:05:00', 1, 1, 76.00, 5, '13800138001', '北京市东城区某某街道1号', '张三', '不要辣', NOW(), NOW()),
(2, '202301020001', 2, 2, '2023-01-02 18:30:00', '2023-01-02 18:35:00', 1, 1, 67.00, 5, '13800138002', '上海市黄浦区某某街道2号', '李四', '多放米饭', NOW(), NOW()),
(3, '202301030001', 3, 3, '2023-01-03 19:00:00', '2023-01-03 19:05:00', 2, 1, 108.00, 5, '13800138003', '广州市天河区某某街道3号', '王五', '不要香菜', NOW(), NOW()),
(4, '202301040001', 1, 1, '2023-01-04 12:30:00', '2023-01-04 12:35:00', 1, 1, 90.00, 5, '13800138001', '北京市东城区某某街道1号', '张三', '正常', NOW(), NOW()),
(5, '202301050001', 2, 2, '2023-01-05 19:15:00', '2023-01-05 19:20:00', 1, 1, 76.00, 5, '13800138002', '上海市黄浦区某某街道2号', '李四', '微辣', NOW(), NOW());

-- 插入测试订单详情
INSERT INTO order_detail (id, name, order_id, dish_id, setmeal_id, dish_flavor, number, amount, image) VALUES 
(1, '宫保鸡丁', 1, 1, NULL, '微辣', 1, 38.00, 'https://example.com/dish1.jpg'),
(2, '清炒时蔬', 1, 3, NULL, '清淡', 1, 18.00, 'https://example.com/dish3.jpg'),
(3, '米饭', 1, NULL, NULL, '', 2, 10.00, 'https://example.com/rice.jpg'),
(4, '鱼香肉丝', 2, 2, NULL, '微辣', 1, 32.00, 'https://example.com/dish2.jpg'),
(5, '蒜蓉西兰花', 2, 4, NULL, '清淡', 1, 22.00, 'https://example.com/dish4.jpg'),
(6, '米饭', 2, NULL, NULL, '', 1, 5.00, 'https://example.com/rice.jpg'),
(7, '红烧肉', 3, 5, NULL, '咸甜', 1, 48.00, 'https://example.com/dish5.jpg'),
(8, '糖醋排骨', 3, 6, NULL, '酸甜', 1, 42.00, 'https://example.com/dish6.jpg'),
(9, '清炒时蔬', 3, 3, NULL, '清淡', 2, 36.00, 'https://example.com/dish3.jpg'),
(10, '单人套餐A', 4, NULL, 1, '', 1, 48.00, 'https://example.com/setmeal1.jpg'),
(11, '单人套餐B', 4, NULL, 2, '', 1, 45.00, 'https://example.com/setmeal2.jpg'),
(12, '单人套餐A', 5, NULL, 1, '', 1, 48.00, 'https://example.com/setmeal1.jpg'),
(13, '米饭', 5, NULL, NULL, '', 1, 5.00, 'https://example.com/rice.jpg');

-- 插入测试购买历史
INSERT INTO purchase_history (id, user_id, order_id, order_number, total_amount, order_time, payment_time, status, payment_status, payment_method, create_time, update_time) VALUES 
(1, 1, 1, '202301010001', 76.00, '2023-01-01 12:00:00', '2023-01-01 12:05:00', 5, 1, 1, NOW(), NOW()),
(2, 2, 2, '202301020001', 67.00, '2023-01-02 18:30:00', '2023-01-02 18:35:00', 5, 1, 1, NOW(), NOW()),
(3, 3, 3, '202301030001', 108.00, '2023-01-03 19:00:00', '2023-01-03 19:05:00', 5, 1, 2, NOW(), NOW()),
(4, 1, 4, '202301040001', 90.00, '2023-01-04 12:30:00', '2023-01-04 12:35:00', 5, 1, 1, NOW(), NOW()),
(5, 2, 5, '202301050001', 76.00, '2023-01-05 19:15:00', '2023-01-05 19:20:00', 5, 1, 1, NOW(), NOW());

-- 插入测试购买历史详情
INSERT INTO purchase_history_detail (id, purchase_history_id, dish_id, setmeal_id, name, image, quantity, amount, flavor, create_time) VALUES 
(1, 1, 1, NULL, '宫保鸡丁', 'https://example.com/dish1.jpg', 1, 38.00, '微辣', NOW()),
(2, 1, 3, NULL, '清炒时蔬', 'https://example.com/dish3.jpg', 1, 18.00, '清淡', NOW()),
(3, 1, NULL, NULL, '米饭', 'https://example.com/rice.jpg', 2, 10.00, '', NOW()),
(4, 2, 2, NULL, '鱼香肉丝', 'https://example.com/dish2.jpg', 1, 32.00, '微辣', NOW()),
(5, 2, 4, NULL, '蒜蓉西兰花', 'https://example.com/dish4.jpg', 1, 22.00, '清淡', NOW()),
(6, 2, NULL, NULL, '米饭', 'https://example.com/rice.jpg', 1, 5.00, '', NOW()),
(7, 3, 5, NULL, '红烧肉', 'https://example.com/dish5.jpg', 1, 48.00, '咸甜', NOW()),
(8, 3, 6, NULL, '糖醋排骨', 'https://example.com/dish6.jpg', 1, 42.00, '酸甜', NOW()),
(9, 3, 3, NULL, '清炒时蔬', 'https://example.com/dish3.jpg', 2, 36.00, '清淡', NOW()),
(10, 4, NULL, 1, '单人套餐A', 'https://example.com/setmeal1.jpg', 1, 48.00, '', NOW()),
(11, 4, NULL, 2, '单人套餐B', 'https://example.com/setmeal2.jpg', 1, 45.00, '', NOW()),
(12, 5, NULL, 1, '单人套餐A', 'https://example.com/setmeal1.jpg', 1, 48.00, '', NOW()),
(13, 5, NULL, NULL, '米饭', 'https://example.com/rice.jpg', 1, 5.00, '', NOW());

-- 插入测试菜品销售统计
INSERT INTO dish_sales_statistics (id, dish_id, dish_name, dish_image, total_quantity, total_amount, order_count, last_order_time, create_time, update_time) VALUES 
(1, 1, '宫保鸡丁', 'https://example.com/dish1.jpg', 1, 38.00, 1, '2023-01-01 12:00:00', NOW(), NOW()),
(2, 2, '鱼香肉丝', 'https://example.com/dish2.jpg', 1, 32.00, 1, '2023-01-02 18:30:00', NOW(), NOW()),
(3, 3, '清炒时蔬', 'https://example.com/dish3.jpg', 3, 54.00, 2, '2023-01-03 19:00:00', NOW(), NOW()),
(4, 4, '蒜蓉西兰花', 'https://example.com/dish4.jpg', 1, 22.00, 1, '2023-01-02 18:30:00', NOW(), NOW()),
(5, 5, '红烧肉', 'https://example.com/dish5.jpg', 1, 48.00, 1, '2023-01-03 19:00:00', NOW(), NOW()),
(6, 6, '糖醋排骨', 'https://example.com/dish6.jpg', 1, 42.00, 1, '2023-01-03 19:00:00', NOW(), NOW());

-- 插入测试套餐销售统计
INSERT INTO setmeal_sales_statistics (id, setmeal_id, setmeal_name, setmeal_image, total_quantity, total_amount, order_count, last_order_time, create_time, update_time) VALUES 
(1, 1, '单人套餐A', 'https://example.com/setmeal1.jpg', 2, 96.00, 2, '2023-01-05 19:15:00', NOW(), NOW()),
(2, 2, '单人套餐B', 'https://example.com/setmeal2.jpg', 1, 45.00, 1, '2023-01-04 12:30:00', NOW(), NOW());