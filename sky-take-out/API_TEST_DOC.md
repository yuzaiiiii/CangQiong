# 外卖小程序 - 购物车功能接口测试文档

## 数据库变更

执行以下SQL脚本完成数据库更新：
```sql
-- 为购物车表添加备注字段
ALTER TABLE shopping_cart ADD COLUMN remark VARCHAR(500) NULL COMMENT '商品备注';

-- 为订单明细表添加备注字段
ALTER TABLE order_detail ADD COLUMN remark VARCHAR(500) NULL COMMENT '商品备注';

-- 创建历史备注表
CREATE TABLE history_remark (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    user_id BIGINT NOT NULL COMMENT '用户id',
    remark_content VARCHAR(500) NOT NULL COMMENT '备注内容',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_user_id (user_id)
) COMMENT '历史备注表';

-- 插入测试数据
INSERT INTO history_remark (user_id, remark_content, create_time) VALUES 
(1, '不要辣', '2026-01-17 10:00:00'),
(1, '少辣', '2026-01-17 10:30:00'),
(1, '多加香菜', '2026-01-17 11:00:00'),
(1, '少糖', '2026-01-17 11:30:00'),
(1, '加醋', '2026-01-17 12:00:00'),
(1, '多放蒜', '2026-01-17 12:30:00'),
(1, '不要葱', '2026-01-17 13:00:00'),
(1, '打包', '2026-01-17 13:30:00'),
(1, '尽快送达', '2026-01-17 14:00:00'),
(1, '谢谢', '2026-01-17 14:30:00');
```

## 接口测试数据

### 1. 添加购物车（支持选择口味、数量和备注）

**接口地址：** `POST /user/shoppingCart/add`

**请求头：**
```
Authorization: Bearer {token}
Content-Type: application/json
```

**请求示例1 - 菜品（带口味和备注）：**
```json
{
    "dishId": 1,
    "dishFlavor": "中辣",
    "number": 2,
    "remark": "不要辣，少放葱"
}
```

**请求示例2 - 套餐（带备注）：**
```json
{
    "setmealId": 1,
    "number": 1,
    "remark": "打包，尽快送达"
}
```

**成功响应：**
```json
{
    "code": 1,
    "msg": "操作成功",
    "data": null
}
```

### 2. 查看购物车

**接口地址：** `GET /user/shoppingCart/list`

**请求头：**
```
Authorization: Bearer {token}
```

**成功响应示例：**
```json
{
    "code": 1,
    "msg": "操作成功",
    "data": [
        {
            "id": 1,
            "name": "麻婆豆腐",
            "userId": 1,
            "dishId": 1,
            "setmealId": null,
            "dishFlavor": "中辣",
            "number": 2,
            "amount": 28.00,
            "image": "/images/dish1.jpg",
            "remark": "不要辣，少放葱",
            "createTime": "2026-01-17T15:30:00"
        },
        {
            "id": 2,
            "name": "双人套餐A",
            "userId": 1,
            "dishId": null,
            "setmealId": 1,
            "dishFlavor": null,
            "number": 1,
            "amount": 158.00,
            "image": "/images/setmeal1.jpg",
            "remark": "打包，尽快送达",
            "createTime": "2026-01-17T15:31:00"
        }
    ]
}
```

### 3. 更新购物车商品备注

**接口地址：** `PUT /user/shoppingCart/remark/{id}`

**请求头：**
```
Authorization: Bearer {token}
Content-Type: text/plain
```

**请求示例：**
```
PUT /user/shoppingCart/remark/1

请求体（plain text）：
少辣，多加香菜
```

**成功响应：**
```json
{
    "code": 1,
    "msg": "操作成功",
    "data": null
}
```

### 4. 获取历史备注

**接口地址：** `GET /user/shoppingCart/history/remarks`

**请求头：**
```
Authorization: Bearer {token}
```

**成功响应示例：**
```json
{
    "code": 1,
    "msg": "操作成功",
    "data": [
        "不要辣",
        "少辣",
        "多加香菜",
        "少糖",
        "加醋",
        "多放蒜",
        "不要葱",
        "打包",
        "尽快送达",
        "谢谢"
    ]
}
```

### 5. 删除购物车商品

**接口地址：** `POST /user/shoppingCart/sub`

**请求头：**
```
Authorization: Bearer {token}
Content-Type: application/json
```

**请求示例：**
```json
{
    "dishId": 1,
    "dishFlavor": "中辣"
}
```

**成功响应：**
```json
{
    "code": 1,
    "msg": "操作成功",
    "data": null
}
```

### 6. 清空购物车

**接口地址：** `DELETE /user/shoppingCart/clean`

**请求头：**
```
Authorization: Bearer {token}
```

**成功响应：**
```json
{
    "code": 1,
    "msg": "操作成功",
    "data": null
}
```

### 7. 用户下单

**接口地址：** `POST /user/order/submit`

**请求头：**
```
Authorization: Bearer {token}
Content-Type: application/json
```

**请求示例：**
```json
{
    "addressBookId": 1,
    "payMethod": 1,
    "remark": "整体备注",
    "deliveryStatus": 1,
    "tablewareNumber": 2,
    "tablewareStatus": 1,
    "packAmount": 2,
    "amount": 188.00
}
```

**成功响应示例：**
```json
{
    "code": 1,
    "msg": "操作成功",
    "data": {
        "id": 100,
        "orderTime": "2026-01-17T15:35:00",
        "orderNumber": "1705455300000",
        "orderAmount": 188.00
    }
}
```

### 8. 订单详情查询（用户端）

**接口地址：** `GET /user/order/details/{id}`

**请求头：**
```
Authorization: Bearer {token}
```

**成功响应示例：**
```json
{
    "code": 1,
    "msg": "操作成功",
    "data": {
        "id": 100,
        "number": "1705455300000",
        "status": 2,
        "payStatus": 2,
        "orderTime": "2026-01-17T15:35:00",
        "payTime": "2026-01-17T15:36:00",
        "checkoutTime": null,
        "deliveryTime": null,
        "estimatedDeliveryTime": null,
        "deliveryStatus": 1,
        "packAmount": 2,
        "tablewareStatus": 1,
        "tablewareNumber": 2,
        "remark": "整体备注",
        "userId": 1,
        "orderDetailList": [
            {
                "id": 1,
                "name": "麻婆豆腐",
                "orderId": 100,
                "dishId": 1,
                "setmealId": null,
                "dishFlavor": "中辣",
                "number": 2,
                "amount": 28.00,
                "image": "/images/dish1.jpg",
                "remark": "不要辣，少放葱"
            },
            {
                "id": 2,
                "name": "双人套餐A",
                "orderId": 100,
                "dishId": null,
                "setmealId": 1,
                "dishFlavor": null,
                "number": 1,
                "amount": 158.00,
                "image": "/images/setmeal1.jpg",
                "remark": "打包，尽快送达"
            }
        ]
    }
}
```

### 9. 订单搜索（管理端）

**接口地址：** `GET /admin/order/conditionSearch`

**请求头：**
```
Authorization: Bearer {admin_token}
```

**请求参数：**
- page: 1
- pageSize: 10
- number: 订单号（可选）
- phone: 手机号（可选）
- status: 订单状态（可选）
- beginTime: 开始时间（可选）
- endTime: 结束时间（可选）

**成功响应示例：**
```json
{
    "code": 1,
    "msg": "操作成功",
    "data": {
        "records": [
            {
                "id": 100,
                "number": "1705455300000",
                "status": 2,
                "payStatus": 2,
                "orderTime": "2026-01-17T15:35:00",
                "remark": "整体备注",
                "consignee": "张三",
                "phone": "13800138000",
                "orderDetailList": [
                    {
                        "id": 1,
                        "name": "麻婆豆腐",
                        "dishId": 1,
                        "dishFlavor": "中辣",
                        "number": 2,
                        "amount": 28.00,
                        "remark": "不要辣，少放葱"
                    },
                    {
                        "id": 2,
                        "name": "双人套餐A",
                        "setmealId": 1,
                        "number": 1,
                        "amount": 158.00,
                        "remark": "打包，尽快送达"
                    }
                ]
            }
        ],
        "total": 1,
        "page": 1,
        "pageSize": 10
    }
}
```

## 功能说明

1. **购物车添加**：用户可以选择菜品/套餐的口味、数量，并添加备注
2. **历史备注**：系统会自动保存用户的备注内容，用户下次可以快速选择历史备注
3. **订单备注展示**：
   - 用户端查看订单时，可以看到每个商品的单独备注
   - 管理端查看订单时，可以看到订单整体备注以及每个商品的单独备注
4. **备注更新**：用户在购物车中可以随时修改商品的备注信息
