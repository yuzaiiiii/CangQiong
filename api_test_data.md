# 购物车功能接口测试数据

## 1. 获取用户历史备注列表
```http
GET /user/noteHistory/list
Content-Type: application/json

Response:
{
  "code": 1,
  "msg": "成功",
  "data": [
    "少辣",
    "不要香菜",
    "多放醋"
  ]
}
```

## 2. 添加商品到购物车
```http
POST /user/shoppingCart/add
Content-Type: application/json

{
  "dishId": 1,
  "dishFlavor": "微辣",
  "number": 2,
  "note": "少辣，不要香菜"
}

Response:
{
  "code": 1,
  "msg": "成功"
}
```

## 3. 查看购物车
```http
GET /user/shoppingCart/list
Content-Type: application/json

Response:
{
  "code": 1,
  "msg": "成功",
  "data": [
    {
      "id": 1,
      "name": "麻婆豆腐",
      "userId": 1,
      "dishId": 1,
      "setmealId": null,
      "dishFlavor": "微辣",
      "number": 2,
      "amount": 28.00,
      "image": "/images/mapo.jpg",
      "note": "少辣，不要香菜",
      "createTime": "2024-01-17 12:30:00"
    }
  ]
}
```

## 4. 下单(自动从购物车获取备注)
```http
POST /user/order/submit
Content-Type: application/json

{
  "addressBookId": 1,
  "payMethod": 1
}

Response:
{
  "code": 1,
  "msg": "成功",
  "data": {
    "id": 1001,
    "orderNumber": "20240117123000123",
    "orderTime": "2024-01-17 12:30:00",
    "orderAmount": 28.00
  }
}
```

## 5. 管理端查看订单详情
```http
GET /admin/order/details/1001
Content-Type: application/json

Response:
{
  "code": 1,
  "msg": "成功",
  "data": {
    "id": 1001,
    "number": "20240117123000123",
    "status": 1,
    "orderTime": "2024-01-17 12:30:00",
    "amount": 28.00,
    "orderDetailList": [
      {
        "id": 1,
        "name": "麻婆豆腐",
        "orderId": 1001,
        "dishId": 1,
        "setmealId": null,
        "dishFlavor": "微辣",
        "number": 2,
        "amount": 28.00,
        "image": "/images/mapo.jpg",
        "note": "少辣，不要香菜"
      }
    ]
  }
}
```

## 6. 删除购物车中一个商品
```http
POST /user/shoppingCart/sub
Content-Type: application/json

{
  "dishId": 1,
  "dishFlavor": "微辣"
}

Response:
{
  "code": 1,
  "msg": "成功"
}
```

## 7. 清空购物车
```http
DELETE /user/shoppingCart/clean
Content-Type: application/json

Response:
{
  "code": 1,
  "msg": "成功"
}
```
