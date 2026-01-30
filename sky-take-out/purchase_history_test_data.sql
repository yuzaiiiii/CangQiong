USE sky_take_out;

INSERT INTO `purchase_history` (`user_id`, `order_id`, `dish_id`, `setmeal_id`, `name`, `image`, `number`, `amount`, `dish_flavor`, `purchase_time`, `status`) VALUES
(1, 1, 1, NULL, '香辣烤鱼', 'https://example.com/fish.jpg', 1, 68.00, '中辣', '2024-01-15 12:30:00', 5),
(1, 1, 2, NULL, '宫保鸡丁', 'https://example.com/kungpao.jpg', 2, 36.00, '微辣', '2024-01-15 12:30:00', 5),
(1, 2, NULL, 1, '商务套餐A', 'https://example.com/setmealA.jpg', 1, 88.00, NULL, '2024-01-16 19:20:00', 5),
(2, 3, 3, NULL, '红烧肉', 'https://example.com/hongshaorou.jpg', 1, 58.00, '不辣', '2024-01-17 11:45:00', 5),
(2, 3, 4, NULL, '清蒸鲈鱼', 'https://example.com/qingzhengluyu.jpg', 1, 78.00, '原味', '2024-01-17 11:45:00', 5),
(2, 3, 5, NULL, '蒜蓉西兰花', 'https://example.com/xilanhua.jpg', 1, 22.00, '清淡', '2024-01-17 11:45:00', 5),
(3, 4, 1, NULL, '香辣烤鱼', 'https://example.com/fish.jpg', 2, 136.00, '特辣', '2024-01-18 18:30:00', 5),
(3, 4, 6, NULL, '米饭', 'https://example.com/rice.jpg', 4, 8.00, NULL, '2024-01-18 18:30:00', 5),
(1, 5, 7, NULL, '麻婆豆腐', 'https://example.com/mapo.jpg', 1, 18.00, '中辣', '2024-01-19 12:00:00', 5),
(1, 5, 8, NULL, '番茄炒蛋', 'https://example.com/tomatoegg.jpg', 1, 16.00, '不辣', '2024-01-19 12:00:00', 5),
(4, 6, NULL, 2, '双人套餐B', 'https://example.com/setmealB.jpg', 1, 128.00, NULL, '2024-01-20 19:00:00', 5),
(4, 6, 9, NULL, '可乐', 'https://example.com/cola.jpg', 2, 10.00, NULL, '2024-01-20 19:00:00', 5),
(5, 7, 10, NULL, '酸辣土豆丝', 'https://example.com/tudousi.jpg', 1, 18.00, '微辣', '2024-01-21 12:30:00', 5),
(5, 7, 2, NULL, '宫保鸡丁', 'https://example.com/kungpao.jpg', 1, 18.00, '中辣', '2024-01-21 12:30:00', 5),
(1, 8, 1, NULL, '香辣烤鱼', 'https://example.com/fish.jpg', 1, 68.00, '微辣', '2024-01-22 18:00:00', 5),
(2, 9, 3, NULL, '红烧肉', 'https://example.com/hongshaorou.jpg', 2, 116.00, '不辣', '2024-01-23 12:15:00', 5),
(3, 10, 11, NULL, '水煮牛肉', 'https://example.com/shuizhu.jpg', 1, 68.00, '特辣', '2024-01-24 19:30:00', 5),
(3, 10, 6, NULL, '米饭', 'https://example.com/rice.jpg', 2, 4.00, NULL, '2024-01-24 19:30:00', 5),
(1, 11, 12, NULL, '拍黄瓜', 'https://example.com/cucumber.jpg', 1, 12.00, '微辣', '2024-01-25 12:00:00', 5),
(1, 11, 7, NULL, '麻婆豆腐', 'https://example.com/mapo.jpg', 1, 18.00, '中辣', '2024-01-25 12:00:00', 5);
