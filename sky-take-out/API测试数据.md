# 外卖小程序系统 - 接口测试数据

## 一、购物车相关接口

### 1. 添加商品到购物车

**接口**: `POST /user/shoppingCart/add`

**请求头**:
```
Authorization: {jwt_token}
Content-Type: application/json
```

**请求体示例1 - 添加菜品（带口味、数量、备注）**:
```json
{
  "dishId": 1,
  "dishFlavor": "少辣,少糖",
  "number": 2,
  "remark": "不要放葱蒜"
}
```

**请求体示例2 - 添加菜品（默认数量）**:
```json
{
  "dishId": 2,
  "dishFlavor": "中辣",
  "remark": "多放点肉"
}
```

**请求体示例3 - 添加套餐**:
```json
{
  "setmealId": 1,
  "number": 1,
  "remark": "套餐内的可乐换成雪碧"
}
```

**成功响应**:
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```

---

### 2. 查看购物车

**接口**: `GET /user/shoppingCart/list`

**请求头**:
```
Authorization: {jwt_token}
```

**成功响应**:
```json
{
  "code": 1,
  "msg": null,
  "data": [
    {
      "id": 1,
      "name": "宫保鸡丁",
      "userId": 1,
      "dishId": 1,
      "setmealId": null,
      "dishFlavor": "少辣,少糖",
      "number": 2,
      "amount": 38.00,
      "image": "xxx.jpg",
      "remark": "不要放葱蒜",
      "createTime": "2026-01-30T12:00:00"
    },
    {
      "id": 2,
      "name": "鱼香肉丝",
      "userId": 1,
      "dishId": 2,
      "setmealId": null,
      "dishFlavor": "中辣",
      "number": 1,
      "amount": 32.00,
      "image": "yyy.jpg",
      "remark": "多放点肉",
      "createTime": "2026-01-30T12:01:00"
    }
  ]
}
```

---

### 3. 减少购物车商品数量

**接口**: `POST /user/shoppingCart/sub`

**请求头**:
```
Authorization: {jwt_token}
Content-Type: application/json
```

**请求体**:
```json
{
  "dishId": 1,
  "dishFlavor": "少辣,少糖"
}
```

**成功响应**:
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```

---

### 4. 清空购物车

**接口**: `DELETE /user/shoppingCart/clean`

**请求头**:
```
Authorization: {jwt_token}
```

**成功响应**:
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```

---

## 二、历史备注相关接口

### 1. 获取历史备注列表

**接口**: `GET /user/remark/history`

**请求头**:
```
Authorization: {jwt_token}
```

**成功响应**:
```json
{
  "code": 1,
  "msg": null,
  "data": [
    {
      "id": 1,
      "userId": 1,
      "remark": "不要辣",
      "createTime": "2026-01-29T12:00:00"
    },
    {
      "id": 2,
      "userId": 1,
      "remark": "少糖",
      "createTime": "2026-01-28T12:00:00"
    },
    {
      "id": 3,
      "userId": 1,
      "remark": "多放餐具",
      "createTime": "2026-01-27T12:00:00"
    },
    {
      "id": 4,
      "userId": 1,
      "remark": "不要葱蒜",
      "createTime": "2026-01-26T12:00:00"
    },
    {
      "id": 5,
      "userId": 1,
      "remark": "尽快送达",
      "createTime": "2026-01-25T12:00:00"
    }
  ]
}
```

---

### 2. 保存备注到历史

**接口**: `POST /user/remark/save`

**请求头**:
```
Authorization: {jwt_token}
Content-Type: application/json
```

**请求体**:
```json
{
  "remark": "不要香菜"
}
```

**成功响应**:
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```

---

## 三、订单相关接口

### 1. 用户下单

**接口**: `POST /user/order/submit`

**请求头**:
```
Authorization: {jwt_token}
Content-Type: application/json
```

**请求体**:
```json
{
  "addressBookId": 1,
  "payMethod": 1,
  "remark": "不要辣，尽快送达",
  "amount": 70.00
}
```

**成功响应**:
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "id": 100,
    "orderNumber": "1643523456789",
    "orderAmount": 70.00,
    "orderTime": "2026-01-30T12:30:00"
  }
}
```

---

### 2. 查询订单详情（管理端查看）

**接口**: `GET /admin/order/details/{id}`

**请求头**:
```
Authorization: {admin_jwt_token}
```

**成功响应**:
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "id": 100,
    "number": "1643523456789",
    "status": 2,
    "userId": 1,
    "addressBookId": 1,
    "orderTime": "2026-01-30T12:30:00",
    "payMethod": 1,
    "payStatus": 1,
    "amount": 70.00,
    "remark": "不要辣，尽快送达",
    "userName": "张三",
    "phone": "13800138000",
    "address": "北京市朝阳区xxx街道xxx号",
    "consignee": "张三",
    "orderDetailList": [
      {
        "id": 200,
        "name": "宫保鸡丁",
        "orderId": 100,
        "dishId": 1,
        "setmealId": null,
        "dishFlavor": "少辣,少糖",
        "number": 2,
        "amount": 38.00,
        "image": "xxx.jpg",
        "remark": "不要放葱蒜"
      },
      {
        "id": 201,
        "name": "鱼香肉丝",
        "orderId": 100,
        "dishId": 2,
        "setmealId": null,
        "dishFlavor": "中辣",
        "number": 1,
        "amount": 32.00,
        "image": "yyy.jpg",
        "remark": "多放点肉"
      }
    ]
  }
}
```

---

### 3. 管理端订单搜索（带分页）

**接口**: `GET /admin/order/conditionSearch?page=1&pageSize=10&status=2`

**请求头**:
```
Authorization: {admin_jwt_token}
```

**成功响应**:
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "total": 15,
    "records": [
      {
        "id": 100,
        "number": "1643523456789",
        "status": 2,
        "userId": 1,
        "orderTime": "2026-01-30T12:30:00",
        "amount": 70.00,
        "remark": "不要辣，尽快送达",
        "userName": "张三",
        "phone": "13800138000",
        "address": "北京市朝阳区xxx街道xxx号",
        "consignee": "张三",
        "orderDishes": "宫保鸡丁*2;鱼香肉丝*1;"
      },
      {
        "id": 101,
        "number": "1643523456790",
        "status": 2,
        "userId": 2,
        "orderTime": "2026-01-30T12:35:00",
        "amount": 55.00,
        "remark": "多放餐具",
        "userName": "李四",
        "phone": "13900139000",
        "address": "北京市海淀区xxx街道xxx号",
        "consignee": "李四",
        "orderDishes": "香辣虾*1;"
      }
    ]
  }
}
```

---

## 四、数据库表结构说明

### shopping_cart 购物车表

| 字段名 | 类型 | 说明 |
|-------|------|------|
| id | bigint | 主键 |
| name | varchar(32) | 商品名称 |
| user_id | bigint | 用户id |
| dish_id | bigint | 菜品id |
| setmeal_id | bigint | 套餐id |
| dish_flavor | varchar(32) | 口味 |
| number | int | 数量 |
| amount | decimal(10,2) | 金额 |
| image | varchar(255) | 图片 |
| remark | varchar(255) | **新增：备注** |
| create_time | datetime | 创建时间 |

### order_detail 订单明细表

| 字段名 | 类型 | 说明 |
|-------|------|------|
| id | bigint | 主键 |
| name | varchar(32) | 商品名称 |
| order_id | bigint | 订单id |
| dish_id | bigint | 菜品id |
| setmeal_id | bigint | 套餐id |
| dish_flavor | varchar(32) | 口味 |
| number | int | 数量 |
| amount | decimal(10,2) | 金额 |
| image | varchar(255) | 图片 |
| remark | varchar(255) | **新增：备注** |

### user_remark 用户历史备注表（新增）

| 字段名 | 类型 | 说明 |
|-------|------|------|
| id | bigint | 主键 |
| user_id | bigint | 用户id |
| remark | varchar(255) | 备注内容 |
| create_time | datetime | 创建时间 |

---

## 五、测试流程建议

### 完整下单流程

1. **添加商品到购物车**
   - 调用 `POST /user/shoppingCart/add` 添加不同菜品，带上口味、数量和备注

2. **查看购物车**
   - 调用 `GET /user/shoppingCart/list` 确认商品信息和备注正确

3. **查看历史备注**
   - 调用 `GET /user/remark/history` 获取历史备注供选择

4. **提交订单**
   - 调用 `POST /user/order/submit` 提交订单，可选择或输入订单备注

5. **管理端查看订单**
   - 调用 `GET /admin/order/details/{id}` 查看订单详情
   - 验证：每个菜品的口味、备注都正确显示
   - 验证：订单级别的备注也正确显示

6. **再次下单验证历史备注**
   - 再次提交订单后
   - 调用 `GET /user/remark/history` 确认新备注已保存
