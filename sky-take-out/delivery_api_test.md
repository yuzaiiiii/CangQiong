# 配送功能接口测试文档

## 一、用户端接口

### 1. 检查配送范围
- **接口地址**: `POST /user/delivery/checkRange`
- **请求头**: `Content-Type: application/json`
- **请求参数**:
```json
{
  "userLat": 39.9042,
  "userLng": 116.4074,
  "merchantLat": 39.9142,
  "merchantLng": 116.4174
}
```
- **响应示例(在范围内)**:
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "outOfRange": false,
    "distance": 1.41,
    "estimatedTime": 38,
    "deliveryFee": 4.41,
    "message": "距离1.41公里，预计38分钟送达"
  }
}
```
- **响应示例(超出范围)**:
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "outOfRange": true,
    "distance": 6.50,
    "estimatedTime": 45,
    "deliveryFee": 9.50,
    "message": "超出配送范围，无法配送"
  }
}
```

### 2. 获取骑手实时位置
- **接口地址**: `GET /user/delivery/riderLocation/{orderId}`
- **请求示例**: `GET /user/delivery/riderLocation/1`
- **响应示例**:
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "riderId": 1,
    "riderName": "张骑手",
    "riderPhone": "13800138001",
    "latitude": 39.9042,
    "longitude": 116.4074,
    "updateTime": "2024-01-15T14:30:00"
  }
}
```

### 3. 获取订单配送信息
- **接口地址**: `GET /user/delivery/info/{orderId}`
- **请求示例**: `GET /user/delivery/info/1`
- **响应示例**:
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "orderId": 1,
    "orderStatus": 4,
    "riderInfo": {
      "riderId": 1,
      "riderName": "张骑手",
      "riderPhone": "13800138001",
      "latitude": 39.9042,
      "longitude": 116.4074,
      "updateTime": "2024-01-15T14:30:00"
    },
    "riderLocation": {
      "riderId": 1,
      "riderName": "张骑手",
      "riderPhone": "13800138001",
      "latitude": 39.9042,
      "longitude": 116.4074,
      "updateTime": "2024-01-15T14:30:00"
    },
    "remainingDistance": 0.85,
    "remainingTime": 3,
    "deliveryProgress": 3,
    "estimatedArrivalTime": "2024-01-15T14:33:00",
    "merchantAddress": "北京市朝阳区xxx街道xxx号",
    "userAddress": "北京市朝阳区xxx小区xxx号楼"
  }
}
```

---

## 二、管理端接口

### 1. 分配骑手
- **接口地址**: `POST /admin/delivery/assignRider`
- **请求头**: `Content-Type: application/json`
- **请求参数**:
```json
{
  "orderId": 1,
  "riderId": 1,
  "merchantLat": 39.9042,
  "merchantLng": 116.4074,
  "userLat": 39.9142,
  "userLng": 116.4174
}
```
- **响应示例**:
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```

### 2. 更新骑手位置
- **接口地址**: `POST /admin/delivery/updateRiderLocation`
- **请求头**: `Content-Type: application/json`
- **请求参数**:
```json
{
  "riderId": 1,
  "latitude": 39.9050,
  "longitude": 116.4080
}
```
- **响应示例**:
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```

### 3. 获取骑手实时位置
- **接口地址**: `GET /admin/delivery/riderLocation/{orderId}`
- **请求示例**: `GET /admin/delivery/riderLocation/1`
- **响应示例**: 同用户端

### 4. 骑手取餐
- **接口地址**: `PUT /admin/delivery/pickup/{orderId}`
- **请求示例**: `PUT /admin/delivery/pickup/1`
- **响应示例**:
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```

### 5. 完成配送
- **接口地址**: `PUT /admin/delivery/complete/{orderId}`
- **请求示例**: `PUT /admin/delivery/complete/1`
- **响应示例**:
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```

### 6. 获取可用骑手列表
- **接口地址**: `GET /admin/delivery/availableRiders`
- **响应示例**:
```json
{
  "code": 1,
  "msg": null,
  "data": [
    {
      "id": 1,
      "name": "张骑手",
      "phone": "13800138001",
      "avatar": "https://example.com/avatar1.jpg",
      "status": 1,
      "currentLat": 39.9042,
      "currentLng": 116.4074,
      "locationUpdateTime": "2024-01-15T14:30:00",
      "currentOrderCount": 0
    },
    {
      "id": 2,
      "name": "李骑手",
      "phone": "13800138002",
      "avatar": "https://example.com/avatar2.jpg",
      "status": 1,
      "currentLat": 39.9142,
      "currentLng": 116.4174,
      "locationUpdateTime": "2024-01-15T14:25:00",
      "currentOrderCount": 1
    }
  ]
}
```

### 7. 获取推荐骑手
- **接口地址**: `GET /admin/delivery/recommendedRider/{orderId}`
- **请求示例**: `GET /admin/delivery/recommendedRider/1`
- **响应示例**:
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "id": 1,
    "name": "张骑手",
    "phone": "13800138001",
    "avatar": "https://example.com/avatar1.jpg",
    "status": 1,
    "currentLat": 39.9042,
    "currentLng": 116.4074,
    "locationUpdateTime": "2024-01-15T14:30:00",
    "currentOrderCount": 0
  }
}
```

---

## 三、订单状态说明

| 状态值 | 状态名称 | 说明 |
|--------|----------|------|
| 1 | 待付款 | 订单已创建，等待用户支付 |
| 2 | 待接单 | 已支付，等待商家接单 |
| 3 | 已接单 | 商家已接单，等待分配骑手 |
| 4 | 派送中 | 骑手已取餐，正在配送 |
| 5 | 已完成 | 订单已送达完成 |
| 6 | 已取消 | 订单已取消 |

## 四、配送进度说明

| 进度值 | 进度名称 | 说明 |
|--------|----------|------|
| 1 | 已接单 | 骑手已接单，前往商家 |
| 2 | 已取餐 | 骑手已取餐(预留) |
| 3 | 配送中 | 骑手正在配送中 |
| 4 | 即将到达 | 距离用户小于0.5公里 |

## 五、骑手状态说明

| 状态值 | 状态名称 | 说明 |
|--------|----------|------|
| 0 | 休息中 | 骑手休息，不接单 |
| 1 | 接单中 | 骑手可接单 |
| 2 | 配送中 | 骑手正在配送 |

---

## 六、测试用例

### 测试场景1: 正常下单流程
1. 用户检查配送范围 - 预期: 在范围内
2. 用户提交订单 - 预期: 成功
3. 管理端分配骑手 - 预期: 成功
4. 用户查看骑手位置 - 预期: 返回骑手位置
5. 骑手更新位置 - 预期: 成功
6. 用户查看配送信息 - 预期: 返回配送进度
7. 骑手取餐 - 预期: 成功
8. 骑手完成配送 - 预期: 成功

### 测试场景2: 超出配送范围
1. 用户检查配送范围(距离>5km) - 预期: outOfRange=true
2. 用户提交订单(距离>5km) - 预期: 抛出异常"超出配送范围"

### 测试场景3: 骑手位置实时更新
1. 骑手更新位置 - 发送位置坐标
2. 用户查询骑手位置 - 返回最新位置
3. 剩余距离和时间自动计算
