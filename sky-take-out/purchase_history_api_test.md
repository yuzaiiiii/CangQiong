# 购买历史功能接口测试文档

## 一、数据库表结构

### purchase_history 表

```sql
CREATE TABLE purchase_history (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    dish_id BIGINT COMMENT '菜品ID',
    setmeal_id BIGINT COMMENT '套餐ID',
    order_id BIGINT NOT NULL COMMENT '订单ID',
    dish_name VARCHAR(100) NOT NULL COMMENT '菜品/套餐名称',
    dish_image VARCHAR(255) COMMENT '菜品/套餐图片',
    dish_flavor VARCHAR(50) COMMENT '口味',
    quantity INT NOT NULL DEFAULT 1 COMMENT '购买数量',
    unit_price DECIMAL(10,2) NOT NULL COMMENT '单价',
    total_amount DECIMAL(10,2) NOT NULL COMMENT '总价',
    purchase_time DATETIME NOT NULL COMMENT '购买时间',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT '购买历史表';
```

## 二、用户端接口

### 1. 查看购买历史

**接口地址：** `GET /user/purchase-history/list`

**请求参数：**

| 参数名 | 类型 | 是否必填 | 说明 |
|--------|------|----------|------|
| page | int | 否 | 页码，默认1 |
| pageSize | int | 否 | 每页记录数，默认10 |
| dishName | String | 否 | 菜品名称（模糊查询） |

**请求示例：**
```
GET http://localhost:8080/user/purchase-history/list?page=1&pageSize=10&dishName=宫保
```

**响应示例：**
```json
{
    "code": 1,
    "msg": null,
    "data": {
        "total": 14,
        "records": [
            {
                "id": 13,
                "orderId": 9,
                "dishId": 1,
                "setmealId": null,
                "type": 1,
                "dishName": "宫保鸡丁",
                "dishImage": "https://example.com/dish1.jpg",
                "dishFlavor": "微辣",
                "quantity": 2,
                "unitPrice": 38.00,
                "totalAmount": 76.00,
                "purchaseTime": "2024-02-20T19:00:00"
            },
            {
                "id": 12,
                "orderId": 8,
                "dishId": 7,
                "setmealId": null,
                "type": 1,
                "dishName": "番茄鸡蛋汤",
                "dishImage": "https://example.com/dish7.jpg",
                "dishFlavor": null,
                "quantity": 1,
                "unitPrice": 15.00,
                "totalAmount": 15.00,
                "purchaseTime": "2024-02-15T11:30:00"
            }
        ]
    }
}
```

## 三、管理端接口

### 1. 购买历史查询

**接口地址：** `GET /admin/purchase-history/list`

**请求参数：**

| 参数名 | 类型 | 是否必填 | 说明 |
|--------|------|----------|------|
| page | int | 否 | 页码，默认1 |
| pageSize | int | 否 | 每页记录数，默认10 |
| userId | Long | 否 | 用户ID |
| dishName | String | 否 | 菜品名称（模糊查询） |
| beginDate | Date | 否 | 开始日期，格式：yyyy-MM-dd |
| endDate | Date | 否 | 结束日期，格式：yyyy-MM-dd |

**请求示例：**
```
GET http://localhost:8080/admin/purchase-history/list?page=1&pageSize=10&userId=1&beginDate=2024-01-01&endDate=2024-02-28
```

**响应示例：**
```json
{
    "code": 1,
    "msg": null,
    "data": {
        "total": 9,
        "records": [
            {
                "id": 13,
                "orderId": 9,
                "dishId": 1,
                "setmealId": null,
                "type": 1,
                "dishName": "宫保鸡丁",
                "dishImage": "https://example.com/dish1.jpg",
                "dishFlavor": "微辣",
                "quantity": 2,
                "unitPrice": 38.00,
                "totalAmount": 76.00,
                "purchaseTime": "2024-02-20T19:00:00"
            }
        ]
    }
}
```

### 2. 菜品购买统计

**接口地址：** `GET /admin/purchase-history/statistics`

**请求参数：**

| 参数名 | 类型 | 是否必填 | 说明 |
|--------|------|----------|------|
| page | int | 否 | 页码，默认1 |
| pageSize | int | 否 | 每页记录数，默认10 |
| dishName | String | 否 | 菜品名称（模糊查询） |
| beginDate | Date | 否 | 开始日期，格式：yyyy-MM-dd |
| endDate | Date | 否 | 结束日期，格式：yyyy-MM-dd |
| sortType | int | 否 | 排序方式：1-按购买次数降序 2-按购买数量降序 3-按购买金额降序，默认2 |

**请求示例：**
```
GET http://localhost:8080/admin/purchase-history/statistics?page=1&pageSize=10&sortType=2&beginDate=2024-01-01&endDate=2024-02-28
```

**响应示例：**
```json
{
    "code": 1,
    "msg": null,
    "data": {
        "total": 8,
        "records": [
            {
                "dishId": 1,
                "setmealId": null,
                "type": 1,
                "dishName": "宫保鸡丁",
                "dishImage": "https://example.com/dish1.jpg",
                "purchaseCount": 4,
                "totalQuantity": 6,
                "totalAmount": 228.00
            },
            {
                "dishId": 3,
                "setmealId": null,
                "type": 1,
                "dishName": "糖醋里脊",
                "dishImage": "https://example.com/dish3.jpg",
                "purchaseCount": 3,
                "totalQuantity": 3,
                "totalAmount": 126.00
            },
            {
                "dishId": 2,
                "setmealId": null,
                "type": 1,
                "dishName": "麻婆豆腐",
                "dishImage": "https://example.com/dish2.jpg",
                "purchaseCount": 2,
                "totalQuantity": 3,
                "totalAmount": 66.00
            },
            {
                "dishId": null,
                "setmealId": 1,
                "type": 2,
                "dishName": "超值双人套餐",
                "dishImage": "https://example.com/setmeal1.jpg",
                "purchaseCount": 1,
                "totalQuantity": 1,
                "totalAmount": 128.00
            }
        ]
    }
}
```

## 四、测试数据

### 测试数据SQL

```sql
-- 插入测试数据
INSERT INTO purchase_history (user_id, dish_id, setmeal_id, order_id, dish_name, dish_image, dish_flavor, quantity, unit_price, total_amount, purchase_time) VALUES
(1, 1, NULL, 1, '宫保鸡丁', 'https://example.com/dish1.jpg', '微辣', 2, 38.00, 76.00, '2024-01-15 12:30:00'),
(1, 2, NULL, 1, '麻婆豆腐', 'https://example.com/dish2.jpg', '麻辣', 1, 22.00, 22.00, '2024-01-15 12:30:00'),
(1, NULL, 1, 2, '超值双人套餐', 'https://example.com/setmeal1.jpg', NULL, 1, 128.00, 128.00, '2024-01-20 18:45:00'),
(1, 3, NULL, 3, '糖醋里脊', 'https://example.com/dish3.jpg', '酸甜', 1, 42.00, 42.00, '2024-02-01 19:00:00'),
(1, 1, NULL, 4, '宫保鸡丁', 'https://example.com/dish1.jpg', '中辣', 1, 38.00, 38.00, '2024-02-10 12:15:00'),
(2, 4, NULL, 5, '水煮鱼', 'https://example.com/dish4.jpg', '特辣', 1, 68.00, 68.00, '2024-01-18 19:30:00'),
(2, 2, NULL, 5, '麻婆豆腐', 'https://example.com/dish2.jpg', '微辣', 2, 22.00, 44.00, '2024-01-18 19:30:00'),
(2, 1, NULL, 6, '宫保鸡丁', 'https://example.com/dish1.jpg', '微辣', 1, 38.00, 38.00, '2024-02-05 12:00:00'),
(3, 5, NULL, 7, '红烧肉', 'https://example.com/dish5.jpg', NULL, 1, 58.00, 58.00, '2024-01-25 18:00:00'),
(3, 3, NULL, 7, '糖醋里脊', 'https://example.com/dish3.jpg', '酸甜', 1, 42.00, 42.00, '2024-01-25 18:00:00'),
(1, 6, NULL, 8, '清炒时蔬', 'https://example.com/dish6.jpg', NULL, 1, 18.00, 18.00, '2024-02-15 11:30:00'),
(1, 7, NULL, 8, '番茄鸡蛋汤', 'https://example.com/dish7.jpg', NULL, 1, 15.00, 15.00, '2024-02-15 11:30:00'),
(1, 1, NULL, 9, '宫保鸡丁', 'https://example.com/dish1.jpg', '微辣', 2, 38.00, 76.00, '2024-02-20 19:00:00'),
(2, 3, NULL, 10, '糖醋里脊', 'https://example.com/dish3.jpg', '酸甜', 1, 42.00, 42.00, '2024-02-18 12:30:00');
```

### 测试场景

1. **用户查看自己的购买历史**
   - 接口：`GET /user/purchase-history/list?page=1&pageSize=10`
   - 预期：返回当前登录用户的购买历史列表

2. **用户按菜品名称搜索购买历史**
   - 接口：`GET /user/purchase-history/list?page=1&pageSize=10&dishName=宫保`
   - 预期：返回包含"宫保"的购买记录

3. **管理员查看所有购买历史**
   - 接口：`GET /admin/purchase-history/list?page=1&pageSize=10`
   - 预期：返回所有用户的购买历史

4. **管理员按用户ID查询购买历史**
   - 接口：`GET /admin/purchase-history/list?page=1&pageSize=10&userId=1`
   - 预期：返回用户ID为1的购买历史

5. **管理员按日期范围查询购买历史**
   - 接口：`GET /admin/purchase-history/list?page=1&pageSize=10&beginDate=2024-01-01&endDate=2024-01-31`
   - 预期：返回2024年1月份的购买历史

6. **菜品购买统计（按购买数量排序）**
   - 接口：`GET /admin/purchase-history/statistics?page=1&pageSize=10&sortType=2`
   - 预期：返回按购买数量降序排列的统计结果

7. **菜品购买统计（按购买金额排序）**
   - 接口：`GET /admin/purchase-history/statistics?page=1&pageSize=10&sortType=3`
   - 预期：返回按购买金额降序排列的统计结果

8. **菜品购买统计（按购买次数排序）**
   - 接口：`GET /admin/purchase-history/statistics?page=1&pageSize=10&sortType=1`
   - 预期：返回按购买次数降序排列的统计结果

## 五、订单完成时自动记录购买历史

需要在订单完成时自动将订单明细记录到购买历史表中。修改 `OrderServiceImpl` 的 `complete` 方法：

```java
@Autowired
private PurchaseHistoryMapper purchaseHistoryMapper;

/**
 * 完成订单
 * @param id
 */
public void complete(Long id) {
    // 根据id查询订单
    Orders ordersDB = orderMapper.getById(id);

    // 校验订单是否存在，并且状态为4
    if (ordersDB == null || !ordersDB.getStatus().equals(Orders.DELIVERY_IN_PROGRESS)) {
        throw new OrderBusinessException(MessageConstant.ORDER_STATUS_ERROR);
    }

    Orders orders = new Orders();
    orders.setId(ordersDB.getId());
    // 更新订单状态,状态转为完成
    orders.setStatus(Orders.COMPLETED);
    orders.setDeliveryTime(LocalDateTime.now());

    orderMapper.update(orders);

    // 记录购买历史
    List<OrderDetail> orderDetailList = orderDetailMapper.getByOrderId(id);
    if (orderDetailList != null && !orderDetailList.isEmpty()) {
        List<PurchaseHistory> purchaseHistoryList = new ArrayList<>();
        for (OrderDetail orderDetail : orderDetailList) {
            PurchaseHistory purchaseHistory = PurchaseHistory.builder()
                    .userId(ordersDB.getUserId())
                    .dishId(orderDetail.getDishId())
                    .setmealId(orderDetail.getSetmealId())
                    .orderId(id)
                    .dishName(orderDetail.getName())
                    .dishImage(orderDetail.getImage())
                    .dishFlavor(orderDetail.getDishFlavor())
                    .quantity(orderDetail.getNumber())
                    .unitPrice(orderDetail.getAmount().divide(new BigDecimal(orderDetail.getNumber()), 2, RoundingMode.HALF_UP))
                    .totalAmount(orderDetail.getAmount())
                    .purchaseTime(LocalDateTime.now())
                    .build();
            purchaseHistoryList.add(purchaseHistory);
        }
        purchaseHistoryMapper.insertBatch(purchaseHistoryList);
    }
}
```
