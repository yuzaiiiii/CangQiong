# 配送功能开发文档

## 功能概述

本次开发实现了以下三个核心功能：

1. **配送范围检查** - 根据用户地址计算与商家的距离，超过5km显示超出配送范围
2. **骑手实时位置追踪** - 骑手接单后显示骑手实时位置
3. **剩余配送时间计算** - 根据骑手位置和目的地计算剩余配送时间

## 项目结构

```
sky-take-out/
├── sky-common/
│   └── src/main/java/com/sky/
│       ├── constant/
│       │   └── MessageConstant.java (新增常量)
│       └── utils/
│           └── DistanceUtil.java (新增距离计算工具)
│
├── sky-pojo/
│   └── src/main/java/com/sky/
│       ├── dto/
│       │   ├── DeliveryRangeDTO.java (配送范围检查DTO)
│       │   ├── RiderAssignDTO.java (骑手分配DTO)
│       │   ├── RiderDTO.java (骑手DTO)
│       │   └── RiderLocationDTO.java (骑手位置DTO)
│       ├── entity/
│       │   ├── Rider.java (骑手表实体)
│       │   ├── RiderOrder.java (骑手订单关联实体)
│       │   └── Shop.java (店铺信息实体)
│       └── vo/
│           ├── DeliveryInfoVO.java (配送信息VO)
│           ├── OrderDeliveryVO.java (订单配送VO)
│           ├── RiderLocationVO.java (骑手位置VO)
│           └── RiderVO.java (骑手VO)
│
└── sky-server/
    └── src/main/java/com/sky/
        ├── controller/
        │   ├── user/
        │   │   └── DeliveryController.java (用户端配送接口)
        │   └── admin/
        │       └── DeliveryController.java (管理端配送接口)
        ├── mapper/
        │   ├── RiderMapper.java (骑手Mapper)
        │   ├── RiderOrderMapper.java (骑手订单Mapper)
        │   └── ShopMapper.java (店铺Mapper)
        ├── service/
        │   ├── DeliveryService.java (配送服务接口)
        │   ├── RiderLocationService.java (骑手位置服务接口)
        │   └── impl/
        │       ├── DeliveryServiceImpl.java (配送服务实现)
        │       ├── RiderLocationServiceImpl.java (骑手位置服务实现)
        │       └── OrderServiceImpl.java (修改：添加配送范围检查)
        └── resources/mapper/
            ├── RiderMapper.xml
            └── ShopMapper.xml
```

## 数据库表结构

执行 `delivery_tables.sql` 文件创建以下表：

1. **rider** - 骑手表
2. **rider_order** - 骑手订单关联表
3. **shop** - 店铺信息表

## 接口列表

### 用户端接口

| 接口 | 方法 | 说明 |
|------|------|------|
| /user/delivery/checkRange | POST | 检查配送范围 |
| /user/delivery/riderLocation/{orderId} | GET | 获取骑手实时位置 |
| /user/delivery/info/{orderId} | GET | 获取订单配送信息 |

### 管理端接口

| 接口 | 方法 | 说明 |
|------|------|------|
| /admin/delivery/assignRider | POST | 分配骑手 |
| /admin/delivery/updateRiderLocation | POST | 更新骑手位置 |
| /admin/delivery/riderLocation/{orderId} | GET | 获取骑手实时位置 |
| /admin/delivery/pickup/{orderId} | PUT | 骑手取餐 |
| /admin/delivery/complete/{orderId} | PUT | 完成配送 |
| /admin/delivery/availableRiders | GET | 获取可用骑手列表 |
| /admin/delivery/recommendedRider/{orderId} | GET | 获取推荐骑手 |

## 核心算法

### 1. 距离计算 (Haversine公式)

```java
public static BigDecimal calculateDistance(BigDecimal lat1, BigDecimal lng1, 
                                           BigDecimal lat2, BigDecimal lng2) {
    double lat1Rad = Math.toRadians(lat1.doubleValue());
    double lat2Rad = Math.toRadians(lat2.doubleValue());
    double lng1Rad = Math.toRadians(lng1.doubleValue());
    double lng2Rad = Math.toRadians(lng2.doubleValue());

    double dLat = lat2Rad - lat1Rad;
    double dLng = lng2Rad - lng1Rad;

    double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
            Math.cos(lat1Rad) * Math.cos(lat2Rad) *
                    Math.sin(dLng / 2) * Math.sin(dLng / 2);

    double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

    double distance = EARTH_RADIUS * c; // EARTH_RADIUS = 6371.0 km

    return BigDecimal.valueOf(distance).setScale(2, RoundingMode.HALF_UP);
}
```

### 2. 配送时间计算

```java
public static Integer calculateDeliveryTime(BigDecimal distance) {
    //配送时间 = 准备时间(15分钟) + 距离/速度(25km/h) * 60
    BigDecimal deliveryTime = distance.divide(AVERAGE_SPEED, 2, RoundingMode.HALF_UP)
            .multiply(new BigDecimal("60"));

    int totalTime = PREPARATION_TIME + deliveryTime.intValue();

    //最少30分钟
    return Math.max(totalTime, 30);
}
```

## 使用流程

### 1. 用户下单流程

```
用户检查配送范围 → 提交订单(自动检查配送范围) → 支付 → 等待接单
```

### 2. 骑手配送流程

```
管理端分配骑手 → 骑手更新位置 → 用户查看位置 → 骑手取餐 → 
骑手更新位置 → 用户查看剩余时间 → 骑手完成配送
```

## 测试数据

### 骑手测试数据

| ID | 姓名 | 手机号 | 状态 | 当前位置 |
|----|------|--------|------|----------|
| 1 | 张骑手 | 13800138001 | 接单中 | 39.9042, 116.4074 |
| 2 | 李骑手 | 13800138002 | 接单中 | 39.9142, 116.4174 |
| 3 | 王骑手 | 13800138003 | 配送中 | 39.8942, 116.3974 |
| 4 | 赵骑手 | 13800138004 | 休息中 | 39.9242, 116.4274 |

### 店铺测试数据

| ID | 名称 | 地址 | 位置 | 配送范围 |
|----|------|------|------|----------|
| 1 | 苍穹外卖旗舰店 | 北京市朝阳区xxx街道 | 39.9042, 116.4074 | 5公里 |

## 测试文件

- `delivery_api_test.md` - 接口测试文档
- `delivery_postman_collection.json` - Postman测试集合
- `delivery_tables.sql` - 数据库表结构和测试数据

## 注意事项

1. **地址经纬度**: 实际项目中地址簿应该存储经纬度信息，当前示例使用模拟数据
2. **Redis**: 骑手实时位置同时存储在Redis(30分钟过期)和MySQL中
3. **配送范围**: 默认5公里，可在shop表中配置
4. **配送费**: 基础3元 + 每公里1元

## 扩展建议

1. 集成地图SDK(如高德、百度)获取更精确的路线和距离
2. 添加WebSocket支持实时推送骑手位置
3. 实现骑手路径规划功能
4. 添加配送异常处理机制
