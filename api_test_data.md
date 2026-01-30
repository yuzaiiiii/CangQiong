# 外卖小程序购物车功能接口测试数据

## 1. 获取菜品口味列表
**接口地址**: GET /user/shoppingCart/flavors/{dishId}

**请求示例**:
```
GET /user/shoppingCart/flavors/1
```

**响应示例**:
```json
{
  "code": 1,
  "msg": null,
  "data": [
    {
      "id": 1,
      "dishId": 1,
      "name": "辣度",
      "value": "不辣,微辣,中辣,特辣",
      "createTime": "2023-06-15 10:30:00",
      "updateTime": null
    }
  ]
}
```

## 2. 获取历史备注列表
**接口地址**: GET /user/shoppingCart/remarks

**请求示例**:
```
GET /user/shoppingCart/remarks?dishId=1
```

**响应示例**:
```json
{
  "code": 1,
  "msg": null,
  "data": [
    {
      "id": 1,
      "userId": 1,
      "dishId": 1,
      "setmealId": null,
      "remarkContent": "不要辣",
      "createTime": "2023-06-15 10:30:00",
      "updateTime": null,
      "useCount": 5
    },
    {
      "id": 2,
      "userId": 1,
      "dishId": 1,
      "setmealId": null,
      "remarkContent": "多放葱",
      "createTime": "2023-06-15 11:20:00",
      "updateTime": null,
      "useCount": 3
    }
  ]
}
```

## 3. 添加购物车（带口味和备注）
**接口地址**: POST /user/shoppingCart/add

**请求示例**:
```json
{
  "dishId": 1,
  "setmealId": null,
  "dishFlavor": "微辣",
  "remark": "不要香菜，多放葱",
  "number": 2
}
```

**响应示例**:
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```

## 4. 更新购物车商品数量和备注
**接口地址**: POST /user/shoppingCart/update

**请求示例**:
```json
{
  "dishId": 1,
  "setmealId": null,
  "dishFlavor": "中辣",
  "remark": "不要香菜，多放葱，少放盐",
  "number": 3
}
```

**响应示例**:
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```

## 5. 查看购物车
**接口地址**: GET /user/shoppingCart/list

**请求示例**:
```
GET /user/shoppingCart/list
```

**响应示例**:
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
      "dishFlavor": "中辣",
      "remark": "不要香菜，多放葱，少放盐",
      "number": 3,
      "amount": 38.00,
      "image": "https://example.com/image1.jpg",
      "createTime": "2023-06-15 12:30:00"
    },
    {
      "id": 2,
      "name": "鱼香肉丝",
      "userId": 1,
      "dishId": 2,
      "setmealId": null,
      "dishFlavor": "不辣",
      "remark": "少放盐",
      "number": 1,
      "amount": 28.00,
      "image": "https://example.com/image2.jpg",
      "createTime": "2023-06-15 12:35:00"
    }
  ]
}
```

## 6. 用户下单
**接口地址**: POST /user/order/submit

**请求示例**:
```json
{
  "addressBookId": 1,
  "payMethod": 1,
  "remark": "尽快送达"
}
```

**响应示例**:
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "id": 1001,
    "orderTime": "2023-06-15 12:45:00",
    "orderNumber": "20230615124500123",
    "orderAmount": 142.00
  }
}
```

## 7. 管理端查看订单详情
**接口地址**: GET /admin/order/details/{id}

**请求示例**:
```
GET /admin/order/details/1001
```

**响应示例**:
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "id": 1001,
    "number": "20230615124500123",
    "status": 2,
    "userId": 1,
    "addressBookId": 1,
    "orderTime": "2023-06-15 12:45:00",
    "checkoutTime": null,
    "payMethod": 1,
    "payStatus": 0,
    "amount": 142.00,
    "phone": "13800138000",
    "address": "北京市朝阳区xxx街道xxx号",
    "userName": "张三",
    "consignee": "张三",
    "cancelReason": null,
    "rejectionReason": null,
    "cancelTime": null,
    "estimatedDeliveryTime": null,
    "deliveryStatus": 0,
    "deliveryTime": null,
    "packAmount": 5.00,
    "tablewareNumber": 1,
    "tablewareStatus": 1,
    "orderDishes": "宫保鸡丁*3,鱼香肉丝*1",
    "orderDetailList": [
      {
        "id": 1001,
        "name": "宫保鸡丁",
        "orderId": 1001,
        "dishId": 1,
        "setmealId": null,
        "dishFlavor": "中辣,加热",
        "remark": "不要香菜，多放葱，少放盐",
        "number": 3,
        "amount": 38.00,
        "image": "https://example.com/image1.jpg"
      },
      {
        "id": 1002,
        "name": "鱼香肉丝",
        "orderId": 1001,
        "dishId": 2,
        "setmealId": null,
        "dishFlavor": "不辣",
        "remark": "少放盐",
        "number": 1,
        "amount": 28.00,
        "image": "https://example.com/image2.jpg"
      }
    ]
  }
}
```

## 8. 添加用户备注
**接口地址**: POST /user/remark/add

**请求示例**:
```json
{
  "dishId": 1,
  "setmealId": null,
  "remarkContent": "不要辣，多放葱"
}
```

**响应示例**:
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```

## 9. 使用备注（增加使用次数）
**接口地址**: POST /user/remark/use/{id}

**请求示例**:
```
POST /user/remark/use/1
```

**响应示例**:
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```

## 10. 删除用户备注
**接口地址**: DELETE /user/remark/delete/{id}

**请求示例**:
```
DELETE /user/remark/delete/1
```

**响应示例**:
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```