### 接口测试数据

#### 1. 用户端接口

##### 1.1 分页查询购买历史
**请求方式**: GET
**请求路径**: `/user/purchase-history/page`
**请求头**: 
- `token`: 用户登录token

**请求参数**:
| 参数名 | 类型 | 是否必填 | 说明 |
|--------|------|----------|------|
| page | int | 是 | 页码，从1开始 |
| pageSize | int | 是 | 每页记录数 |
| name | string | 否 | 商品名称(模糊查询) |
| status | int | 否 | 订单状态 1待付款 2待接单 3已接单 4派送中 5已完成 6已取消 |
| beginTime | string | 否 | 开始时间 (yyyy-MM-dd HH:mm:ss) |
| endTime | string | 否 | 结束时间 (yyyy-MM-dd HH:mm:ss) |

**测试示例**:
```
GET /user/purchase-history/page?page=1&pageSize=10&name=烤鱼&status=5
```

**期望返回**:
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "total": 3,
    "records": [
      {
        "id": 1,
        "userId": 1,
        "orderId": 1,
        "dishId": 1,
        "setmealId": null,
        "name": "香辣烤鱼",
        "image": "https://example.com/fish.jpg",
        "number": 1,
        "amount": 68.00,
        "dishFlavor": "中辣",
        "purchaseTime": "2024-01-15 12:30:00",
        "status": 5
      }
    ]
  }
}
```

##### 1.2 根据ID查询购买历史详情
**请求方式**: GET
**请求路径**: `/user/purchase-history/{id}`
**请求头**: 
- `token`: 用户登录token

**测试示例**:
```
GET /user/purchase-history/1
```

**期望返回**:
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "id": 1,
    "userId": 1,
    "orderId": 1,
    "dishId": 1,
    "setmealId": null,
    "name": "香辣烤鱼",
    "image": "https://example.com/fish.jpg",
    "number": 1,
    "amount": 68.00,
    "dishFlavor": "中辣",
    "purchaseTime": "2024-01-15 12:30:00",
    "status": 5
  }
}
```

---

#### 2. 管理端接口

##### 2.1 获取菜品销售统计
**请求方式**: GET
**请求路径**: `/admin/purchase-history/dish-sales-statistics`
**请求头**: 
- `token`: 管理员登录token

**测试示例**:
```
GET /admin/purchase-history/dish-sales-statistics
```

**期望返回**:
```json
{
  "code": 1,
  "msg": null,
  "data": [
    {
      "dishId": 1,
      "name": "香辣烤鱼",
      "totalQuantity": 5,
      "totalAmount": 340.00
    },
    {
      "dishId": 2,
      "name": "宫保鸡丁",
      "totalQuantity": 3,
      "totalAmount": 54.00
    },
    {
      "dishId": 3,
      "name": "红烧肉",
      "totalQuantity": 3,
      "totalAmount": 174.00
    }
  ]
}
```

---

#### 3. 测试数据说明

测试数据包含以下场景：
- **5个不同用户** 的购买记录
- **11个不同订单** 的历史记录
- **12种不同菜品** 的销售数据
- **2种套餐** 的销售数据
- 时间跨度从 **2024-01-15 到 2024-01-25**

**统计数据预期**:
| 菜品名称 | 销售数量 | 销售金额 |
|----------|----------|----------|
| 香辣烤鱼 | 5 | 340.00 |
| 宫保鸡丁 | 3 | 54.00 |
| 红烧肉 | 3 | 174.00 |
| 米饭 | 6 | 12.00 |
| 麻婆豆腐 | 2 | 36.00 |

---

#### 4. CURL 测试命令

**用户端分页查询**:
```bash
curl -X GET 'http://localhost:8080/user/purchase-history/page?page=1&pageSize=10' \
  -H 'token: your_user_token'
```

**用户端查询详情**:
```bash
curl -X GET 'http://localhost:8080/user/purchase-history/1' \
  -H 'token: your_user_token'
```

**管理端统计查询**:
```bash
curl -X GET 'http://localhost:8080/admin/purchase-history/dish-sales-statistics' \
  -H 'token: your_admin_token'
```
