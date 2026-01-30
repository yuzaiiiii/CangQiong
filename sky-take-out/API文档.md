# 购买历史和销售统计API文档

## 用户端购买历史接口

### 1. 分页查询购买历史
- **请求路径**: `/user/purchaseHistory/page`
- **请求方法**: GET
- **请求参数**:
  - `userId`: 用户ID（可选，不填则查询当前登录用户）
  - `orderNumber`: 订单号（可选）
  - `beginTime`: 开始时间（可选）
  - `endTime`: 结束时间（可选）
  - `status`: 订单状态（可选，1待付款 2待接单 3已接单 4派送中 5已完成 6已取消）
  - `paymentStatus`: 支付状态（可选，0未支付 1已支付 2退款）
  - `page`: 页码（默认1）
  - `pageSize`: 每页记录数（默认10）

- **请求示例**:
```
GET /user/purchaseHistory/page?page=1&pageSize=10&status=5
```

- **响应示例**:
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "total": 5,
    "records": [
      {
        "id": 1,
        "userId": 1,
        "orderId": 1,
        "orderNumber": "202301010001",
        "totalAmount": 76.00,
        "orderTime": "2023-01-01T12:00:00",
        "paymentTime": "2023-01-01T12:05:00",
        "status": 5,
        "paymentStatus": 1,
        "paymentMethod": 1,
        "purchaseHistoryDetails": [
          {
            "id": 1,
            "purchaseHistoryId": 1,
            "dishId": 1,
            "setmealId": null,
            "name": "宫保鸡丁",
            "image": "https://example.com/dish1.jpg",
            "quantity": 1,
            "amount": 38.00,
            "flavor": "微辣"
          },
          {
            "id": 2,
            "purchaseHistoryId": 1,
            "dishId": 3,
            "setmealId": null,
            "name": "清炒时蔬",
            "image": "https://example.com/dish3.jpg",
            "quantity": 1,
            "amount": 18.00,
            "flavor": "清淡"
          }
        ]
      }
    ]
  }
}
```

### 2. 根据ID查询购买历史详情
- **请求路径**: `/user/purchaseHistory/{id}`
- **请求方法**: GET
- **请求参数**:
  - `id`: 购买历史ID

- **请求示例**:
```
GET /user/purchaseHistory/1
```

- **响应示例**:
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "id": 1,
    "userId": 1,
    "orderId": 1,
    "orderNumber": "202301010001",
    "totalAmount": 76.00,
    "orderTime": "2023-01-01T12:00:00",
    "paymentTime": "2023-01-01T12:05:00",
    "status": 5,
    "paymentStatus": 1,
    "paymentMethod": 1,
    "purchaseHistoryDetails": [
      {
        "id": 1,
        "purchaseHistoryId": 1,
        "dishId": 1,
        "setmealId": null,
        "name": "宫保鸡丁",
        "image": "https://example.com/dish1.jpg",
        "quantity": 1,
        "amount": 38.00,
        "flavor": "微辣"
      }
    ]
  }
}
```

### 3. 查询当前用户的购买历史
- **请求路径**: `/user/purchaseHistory/list`
- **请求方法**: GET
- **请求参数**: 无

- **请求示例**:
```
GET /user/purchaseHistory/list
```

- **响应示例**:
```json
{
  "code": 1,
  "msg": null,
  "data": [
    {
      "id": 1,
      "userId": 1,
      "orderId": 1,
      "orderNumber": "202301010001",
      "totalAmount": 76.00,
      "orderTime": "2023-01-01T12:00:00",
      "paymentTime": "2023-01-01T12:05:00",
      "status": 5,
      "paymentStatus": 1,
      "paymentMethod": 1,
      "purchaseHistoryDetails": [
        {
          "id": 1,
          "purchaseHistoryId": 1,
          "dishId": 1,
          "setmealId": null,
          "name": "宫保鸡丁",
          "image": "https://example.com/dish1.jpg",
          "quantity": 1,
          "amount": 38.00,
          "flavor": "微辣"
        }
      ]
    }
  ]
}
```

## 管理端销售统计接口

### 1. 分页查询菜品销售统计
- **请求路径**: `/admin/salesStatistics/dish/page`
- **请求方法**: GET
- **请求参数**:
  - `beginTime`: 开始时间（可选）
  - `endTime`: 结束时间（可选）
  - `sortBy`: 排序字段（可选，quantity数量 amount金额 orderCount订单数，默认quantity）
  - `sortOrder`: 排序方式（可选，asc升序 desc降序，默认desc）
  - `page`: 页码（默认1）
  - `pageSize`: 每页记录数（默认10）

- **请求示例**:
```
GET /admin/salesStatistics/dish/page?page=1&pageSize=10&sortBy=quantity&sortOrder=desc
```

- **响应示例**:
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "total": 6,
    "records": [
      {
        "id": 3,
        "dishId": 3,
        "dishName": "清炒时蔬",
        "dishImage": "https://example.com/dish3.jpg",
        "totalQuantity": 3,
        "totalAmount": 54.00,
        "orderCount": 2,
        "lastOrderTime": "2023-01-03T19:00:00",
        "createTime": "2023-01-30T10:00:00",
        "updateTime": "2023-01-30T10:00:00"
      }
    ]
  }
}
```

### 2. 分页查询套餐销售统计
- **请求路径**: `/admin/salesStatistics/setmeal/page`
- **请求方法**: GET
- **请求参数**:
  - `beginTime`: 开始时间（可选）
  - `endTime`: 结束时间（可选）
  - `sortBy`: 排序字段（可选，quantity数量 amount金额 orderCount订单数，默认quantity）
  - `sortOrder`: 排序方式（可选，asc升序 desc降序，默认desc）
  - `page`: 页码（默认1）
  - `pageSize`: 每页记录数（默认10）

- **请求示例**:
```
GET /admin/salesStatistics/setmeal/page?page=1&pageSize=10&sortBy=amount&sortOrder=desc
```

- **响应示例**:
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "total": 2,
    "records": [
      {
        "id": 1,
        "setmealId": 1,
        "setmealName": "单人套餐A",
        "setmealImage": "https://example.com/setmeal1.jpg",
        "totalQuantity": 2,
        "totalAmount": 96.00,
        "orderCount": 2,
        "lastOrderTime": "2023-01-05T19:15:00",
        "createTime": "2023-01-30T10:00:00",
        "updateTime": "2023-01-30T10:00:00"
      }
    ]
  }
}
```

### 3. 获取销售数量前N的菜品
- **请求路径**: `/admin/salesStatistics/dish/topQuantity`
- **请求方法**: GET
- **请求参数**:
  - `limit`: 前N条（默认10）

- **请求示例**:
```
GET /admin/salesStatistics/dish/topQuantity?limit=5
```

- **响应示例**:
```json
{
  "code": 1,
  "msg": null,
  "data": [
    {
      "id": 3,
      "dishId": 3,
      "dishName": "清炒时蔬",
      "dishImage": "https://example.com/dish3.jpg",
      "totalQuantity": 3,
      "totalAmount": 54.00,
      "orderCount": 2,
      "lastOrderTime": "2023-01-03T19:00:00",
      "createTime": "2023-01-30T10:00:00",
      "updateTime": "2023-01-30T10:00:00"
    }
  ]
}
```

### 4. 获取销售金额前N的菜品
- **请求路径**: `/admin/salesStatistics/dish/topAmount`
- **请求方法**: GET
- **请求参数**:
  - `limit`: 前N条（默认10）

- **请求示例**:
```
GET /admin/salesStatistics/dish/topAmount?limit=5
```

### 5. 获取销售数量前N的套餐
- **请求路径**: `/admin/salesStatistics/setmeal/topQuantity`
- **请求方法**: GET
- **请求参数**:
  - `limit`: 前N条（默认10）

- **请求示例**:
```
GET /admin/salesStatistics/setmeal/topQuantity?limit=5
```

### 6. 获取销售金额前N的套餐
- **请求路径**: `/admin/salesStatistics/setmeal/topAmount`
- **请求方法**: GET
- **请求参数**:
  - `limit`: 前N条（默认10）

- **请求示例**:
```
GET /admin/salesStatistics/setmeal/topAmount?limit=5
```

## 使用说明

1. 首先执行 `purchase_history_tables.sql` 创建数据库表
2. 然后执行 `test_data.sql` 插入测试数据
3. 启动项目后，可以使用上述API进行测试

## 功能说明

1. 购买历史功能：
   - 用户可以查看自己的购买历史记录
   - 支持按订单号、时间、状态等条件筛选
   - 可以查看每笔订单的详细信息，包括菜品/套餐详情

2. 销售统计功能：
   - 管理员可以查看菜品和套餐的销售统计
   - 支持按销售数量、销售金额、订单数等维度排序
   - 可以查看销售排行榜

3. 自动更新机制：
   - 当订单状态变为"已完成"时，系统会自动创建购买历史记录
   - 同时更新菜品和套餐的销售统计数据