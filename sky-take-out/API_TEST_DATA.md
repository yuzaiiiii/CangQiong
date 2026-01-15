# 接口测试数据

## 1. 用户端购买历史接口

### 1.1 分页查询购买历史

**接口地址：** `GET /user/purchaseHistory/page`

**请求参数：**
```json
{
  "page": 1,
  "pageSize": 10,
  "beginTime": "2024-01-01 00:00:00",
  "endTime": "2024-12-31 23:59:59",
  "status": 5
}
```

**响应示例：**
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "total": 100,
    "records": [
      {
        "id": 1,
        "userId": 1,
        "orderId": 1001,
        "orderNumber": "20240115123456789",
        "orderTime": "2024-01-15 12:34:56",
        "amount": 58.00,
        "status": 5,
        "createTime": "2024-01-15 12:34:56",
        "statusName": "已完成",
        "dishNames": [
          "宫保鸡丁",
          "鱼香肉丝",
          "米饭"
        ]
      },
      {
        "id": 2,
        "userId": 1,
        "orderId": 1002,
        "orderNumber": "20240114111222333",
        "orderTime": "2024-01-14 11:12:22",
        "amount": 45.50,
        "status": 5,
        "createTime": "2024-01-14 11:12:22",
        "statusName": "已完成",
        "dishNames": [
          "麻婆豆腐",
          "青菜"
        ]
      }
    ]
  }
}
```

### 1.2 根据id查询购买历史详情

**接口地址：** `GET /user/purchaseHistory/{id}`

**请求参数：**
- 路径参数：`id` (购买历史记录ID)

**响应示例：**
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "id": 1,
    "userId": 1,
    "orderId": 1001,
    "orderNumber": "20240115123456789",
    "orderTime": "2024-01-15 12:34:56",
    "amount": 58.00,
    "status": 5,
    "createTime": "2024-01-15 12:34:56",
    "statusName": "已完成",
    "dishNames": [
      "宫保鸡丁",
      "鱼香肉丝",
      "米饭"
    ]
  }
}
```

## 2. 管理端菜品统计接口

### 2.1 分页查询菜品统计

**接口地址：** `GET /admin/dishStatistics/page`

**请求参数：**
- `page`: 页码，默认1
- `pageSize`: 每页数量，默认10

**请求示例：**
```
GET /admin/dishStatistics/page?page=1&pageSize=10
```

**响应示例：**
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "total": 50,
    "records": [
      {
        "id": 1,
        "dishId": 10,
        "dishName": "宫保鸡丁",
        "categoryId": 2,
        "categoryName": "川菜",
        "totalSales": 520,
        "totalAmount": 15600.00,
        "orderCount": 320,
        "createTime": "2024-01-01 10:00:00",
        "updateTime": "2024-01-15 18:30:00"
      },
      {
        "id": 2,
        "dishId": 11,
        "dishName": "鱼香肉丝",
        "categoryId": 2,
        "categoryName": "川菜",
        "totalSales": 480,
        "totalAmount": 14400.00,
        "orderCount": 290,
        "createTime": "2024-01-01 10:00:00",
        "updateTime": "2024-01-15 18:30:00"
      },
      {
        "id": 3,
        "dishId": 12,
        "dishName": "麻婆豆腐",
        "categoryId": 2,
        "categoryName": "川菜",
        "totalSales": 350,
        "totalAmount": 8750.00,
        "orderCount": 210,
        "createTime": "2024-01-01 10:00:00",
        "updateTime": "2024-01-15 18:30:00"
      }
    ]
  }
}
```

### 2.2 根据菜品id查询统计信息

**接口地址：** `GET /admin/dishStatistics/dish/{dishId}`

**请求参数：**
- 路径参数：`dishId` (菜品ID)

**响应示例：**
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "id": 1,
    "dishId": 10,
    "dishName": "宫保鸡丁",
    "categoryId": 2,
    "categoryName": "川菜",
    "totalSales": 520,
    "totalAmount": 15600.00,
    "orderCount": 320,
    "createTime": "2024-01-01 10:00:00",
    "updateTime": "2024-01-15 18:30:00"
  }
}
```

## 3. 数据库初始化SQL

```sql
-- 购买历史表
CREATE TABLE IF NOT EXISTS purchase_history (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    order_id BIGINT NOT NULL COMMENT '订单ID',
    order_number VARCHAR(50) NOT NULL COMMENT '订单号',
    order_time DATETIME NOT NULL COMMENT '下单时间',
    amount DECIMAL(10, 2) NOT NULL COMMENT '订单金额',
    status INT NOT NULL COMMENT '订单状态 1待付款 2待接单 3已接单 4派送中 5已完成 6已取消',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_user_id (user_id),
    INDEX idx_order_id (order_id),
    INDEX idx_order_time (order_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='购买历史表';

-- 菜品统计表
CREATE TABLE IF NOT EXISTS dish_statistics (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
    dish_id BIGINT NOT NULL COMMENT '菜品ID',
    dish_name VARCHAR(100) NOT NULL COMMENT '菜品名称',
    category_id BIGINT COMMENT '分类ID',
    total_sales INT DEFAULT 0 COMMENT '总销量',
    total_amount DECIMAL(10, 2) DEFAULT 0.00 COMMENT '总金额',
    order_count INT DEFAULT 0 COMMENT '订单数',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    UNIQUE KEY uk_dish_id (dish_id),
    INDEX idx_category_id (category_id),
    INDEX idx_total_sales (total_sales)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜品统计表';
```

## 4. 测试说明

### 4.1 用户端购买历史功能
1. 用户下单并支付成功后，系统会自动在 `purchase_history` 表中创建购买历史记录
2. 用户可以通过分页接口查询自己的购买历史
3. 可以根据时间范围和订单状态进行筛选
4. 每条购买历史记录包含订单基本信息和菜品名称列表

### 4.2 管理端菜品统计功能
1. 每次订单支付成功后，系统会自动更新 `dish_statistics` 表中的菜品统计数据
2. 如果是第一次购买该菜品，会创建新的统计记录
3. 如果该菜品已有统计记录，会更新销量、金额和订单数
4. 管理员可以查看所有菜品的销售统计信息
5. 统计数据按销量降序排列，方便查看热门菜品

### 4.3 订单状态说明
- 1: 待付款
- 2: 待接单
- 3: 已接单
- 4: 派送中
- 5: 已完成
- 6: 已取消

### 4.4 注意事项
1. 购买历史记录只在订单支付成功后创建
2. 菜品统计只在订单支付成功后更新
3. 购买历史查询会自动获取当前登录用户的ID
4. 菜品统计按销量降序排列，方便查看热门菜品
5. 所有金额字段保留两位小数
