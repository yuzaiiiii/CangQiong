# 配送功能接口文档

## 一、用户端接口

### 1. 检查配送距离

**接口地址**: `POST /user/delivery/checkDistance`

**接口描述**: 根据用户地址计算与商家的距离，判断是否在配送范围内（5公里）

**请求参数**:
```json
{
    "addressBookId": 1,
    "shopLatitude": 39.9042,
    "shopLongitude": 116.4074
}
```

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| addressBookId | Long | 是 | 地址簿ID |
| shopLatitude | Double | 否 | 商家纬度（可选，不传则使用默认值） |
| shopLongitude | Double | 否 | 商家经度（可选，不传则使用默认值） |

**响应示例**:
```json
{
    "code": 1,
    "msg": null,
    "data": {
        "distance": 3.5,
        "withinDeliveryRange": true,
        "message": "配送距离：3.50公里，在配送范围内"
    }
}
```

**超出配送范围响应**:
```json
{
    "code": 1,
    "msg": null,
    "data": {
        "distance": 6.2,
        "withinDeliveryRange": false,
        "message": "配送距离：6.20公里，超出配送范围（最大5公里）"
    }
}
```

---

### 2. 获取骑手实时位置

**接口地址**: `GET /user/delivery/riderLocation/{orderId}`

**接口描述**: 获取订单对应骑手的实时位置和剩余配送时间

**路径参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| orderId | Long | 是 | 订单ID |

**响应示例**:
```json
{
    "code": 1,
    "msg": null,
    "data": {
        "riderId": 1,
        "riderName": "张三",
        "riderPhone": "13800138001",
        "riderAvatar": "https://example.com/avatar/rider1.jpg",
        "latitude": 39.9142,
        "longitude": 116.4074,
        "address": "北京市东城区王府井大街",
        "remainingTime": 15,
        "remainingDistance": 2.3
    }
}
```

**响应字段说明**:
| 字段名 | 类型 | 说明 |
|--------|------|------|
| riderId | Long | 骑手ID |
| riderName | String | 骑手姓名 |
| riderPhone | String | 骑手电话 |
| riderAvatar | String | 骑手头像 |
| latitude | Double | 骑手当前纬度 |
| longitude | Double | 骑手当前经度 |
| address | String | 骑手当前地址 |
| remainingTime | Integer | 剩余配送时间（分钟） |
| remainingDistance | Double | 剩余配送距离（公里） |

---

## 二、管理端接口

### 1. 获取所有骑手列表

**接口地址**: `GET /admin/delivery/riders`

**接口描述**: 获取所有骑手信息列表

**响应示例**:
```json
{
    "code": 1,
    "msg": null,
    "data": [
        {
            "id": 1,
            "name": "张三",
            "phone": "13800138001",
            "avatar": "https://example.com/avatar/rider1.jpg",
            "status": 1,
            "currentOrderCount": 2
        },
        {
            "id": 2,
            "name": "李四",
            "phone": "13800138002",
            "avatar": "https://example.com/avatar/rider2.jpg",
            "status": 1,
            "currentOrderCount": 1
        }
    ]
}
```

---

### 2. 获取可用骑手列表

**接口地址**: `GET /admin/delivery/riders/available`

**接口描述**: 获取状态为可用的骑手列表

**响应示例**:
```json
{
    "code": 1,
    "msg": null,
    "data": [
        {
            "id": 1,
            "name": "张三",
            "phone": "13800138001",
            "avatar": "https://example.com/avatar/rider1.jpg",
            "status": 1,
            "currentOrderCount": 2
        },
        {
            "id": 3,
            "name": "王五",
            "phone": "13800138003",
            "avatar": "https://example.com/avatar/rider3.jpg",
            "status": 1,
            "currentOrderCount": 0
        }
    ]
}
```

---

### 3. 分配骑手

**接口地址**: `POST /admin/delivery/assign`

**接口描述**: 为订单分配骑手

**请求参数**:
```json
{
    "orderId": 1,
    "riderId": 1
}
```

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| orderId | Long | 是 | 订单ID |
| riderId | Long | 是 | 骑手ID |

**响应示例**:
```json
{
    "code": 1,
    "msg": null,
    "data": null
}
```

---

### 4. 获取订单骑手位置

**接口地址**: `GET /admin/delivery/riderLocation/{orderId}`

**接口描述**: 管理端获取订单骑手位置信息

**路径参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| orderId | Long | 是 | 订单ID |

**响应示例**: 同用户端骑手位置接口

---

### 5. 更新骑手位置（骑手端调用）

**接口地址**: `POST /admin/delivery/riderLocation`

**接口描述**: 骑手端更新当前位置

**请求参数**:
```json
{
    "riderId": 1,
    "latitude": 39.9142,
    "longitude": 116.4074,
    "address": "北京市东城区王府井大街"
}
```

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| riderId | Long | 是 | 骑手ID |
| latitude | Double | 是 | 当前纬度 |
| longitude | Double | 是 | 当前经度 |
| address | String | 否 | 当前地址 |

**响应示例**:
```json
{
    "code": 1,
    "msg": null,
    "data": null
}
```

---

### 6. 骑手取餐

**接口地址**: `PUT /admin/delivery/pickup/{orderId}`

**接口描述**: 骑手确认取餐

**路径参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| orderId | Long | 是 | 订单ID |

**响应示例**:
```json
{
    "code": 1,
    "msg": null,
    "data": null
}
```

---

### 7. 骑手送达

**接口地址**: `PUT /admin/delivery/deliver/{orderId}`

**接口描述**: 骑手确认送达，完成订单

**路径参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| orderId | Long | 是 | 订单ID |

**响应示例**:
```json
{
    "code": 1,
    "msg": null,
    "data": null
}
```

---

### 8. 新增骑手

**接口地址**: `POST /admin/delivery/rider`

**接口描述**: 新增骑手信息

**请求参数**:
```json
{
    "name": "新骑手",
    "phone": "13800138006",
    "avatar": "https://example.com/avatar/rider6.jpg",
    "status": 1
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

---

### 9. 修改骑手信息

**接口地址**: `PUT /admin/delivery/rider`

**接口描述**: 修改骑手信息

**请求参数**:
```json
{
    "id": 1,
    "name": "张三",
    "phone": "13800138001",
    "avatar": "https://example.com/avatar/rider1.jpg",
    "status": 1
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

---

### 10. 修改骑手状态

**接口地址**: `PUT /admin/delivery/rider/status/{id}?status=0`

**接口描述**: 修改骑手状态（上线/下线）

**路径参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| id | Long | 是 | 骑手ID |

**查询参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| status | Integer | 是 | 状态：0-休息，1-可用 |

**响应示例**:
```json
{
    "code": 1,
    "msg": null,
    "data": null
}
```

---

### 11. 删除骑手

**接口地址**: `DELETE /admin/delivery/rider/{id}`

**接口描述**: 删除骑手信息

**路径参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| id | Long | 是 | 骑手ID |

**响应示例**:
```json
{
    "code": 1,
    "msg": null,
    "data": null
}
```

---

## 三、业务流程说明

### 配送流程
1. 用户下单前调用 `checkDistance` 检查配送距离
2. 商家接单后调用 `assignRider` 分配骑手
3. 骑手端定时调用 `updateRiderLocation` 更新位置
4. 骑手到店后调用 `riderPickup` 确认取餐
5. 用户/管理端调用 `getRiderLocation` 查看骑手位置
6. 骑手送达后调用 `riderDeliver` 完成订单

### 配送状态说明
| 状态值 | 说明 |
|--------|------|
| 1 | 已分配，待取餐 |
| 2 | 配送中 |
| 3 | 已完成 |

### 骑手状态说明
| 状态值 | 说明 |
|--------|------|
| 0 | 休息中 |
| 1 | 可接单 |

---

## 四、测试数据

### 测试骑手账号
| ID | 姓名 | 电话 | 状态 |
|----|------|------|------|
| 1 | 张三 | 13800138001 | 可用 |
| 2 | 李四 | 13800138002 | 可用 |
| 3 | 王五 | 13800138003 | 可用 |
| 4 | 赵六 | 13800138004 | 休息 |
| 5 | 钱七 | 13800138005 | 可用 |

### 测试配送订单
| ID | 订单ID | 骑手ID | 状态 | 距离(km) | 预计时间(分钟) |
|----|--------|--------|------|----------|----------------|
| 1 | 1 | 1 | 配送中 | 3.50 | 25 |
| 2 | 2 | 2 | 待取餐 | 4.20 | 30 |
| 3 | 3 | 3 | 已完成 | 2.80 | 20 |

### 商家位置
- 纬度: 39.9042
- 经度: 116.4074
- 地址: 北京市东城区天安门广场
- 最大配送距离: 5公里
