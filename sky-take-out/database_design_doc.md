# 外卖系统数据库设计文档

## 一、数据库表结构

### 1. 商家地址表（shop_address）

#### 表说明
存储所有商家的地址信息，包括地理位置、联系方式、营业时间等。

#### 表结构
| 字段名 | 类型 | 长度 | 允许NULL | 默认值 | 说明 |
|--------|------|------|----------|--------|------|
| id | bigint | 20 | NO | AUTO_INCREMENT | 主键ID |
| name | varchar | 100 | NO | - | 商家名称 |
| address | varchar | 255 | NO | - | 商家详细地址 |
| longitude | double | - | NO | - | 经度 |
| latitude | double | - | NO | - | 纬度 |
| province_code | varchar | 20 | YES | NULL | 省级区划编号 |
| province_name | varchar | 50 | YES | NULL | 省级名称 |
| city_code | varchar | 20 | YES | NULL | 市级区划编号 |
| city_name | varchar | 50 | YES | NULL | 市级名称 |
| district_code | varchar | 20 | YES | NULL | 区级区划编号 |
| district_name | varchar | 50 | YES | NULL | 区级名称 |
| phone | varchar | 20 | YES | NULL | 联系电话 |
| status | tinyint | 1 | NO | 1 | 状态 0禁用 1启用 |
| delivery_radius | double | - | YES | 5.0 | 配送半径（公里） |
| business_hours | varchar | 100 | YES | NULL | 营业时间 |
| description | varchar | 500 | YES | NULL | 商家描述 |
| create_time | datetime | - | YES | CURRENT_TIMESTAMP | 创建时间 |
| update_time | datetime | - | YES | CURRENT_TIMESTAMP ON UPDATE | 更新时间 |

#### 索引
- PRIMARY KEY: `id`
- KEY `idx_status`: `status` - 快速查询可用商家
- KEY `idx_city`: `city_code` - 按城市查询商家
- KEY `idx_location`: `longitude`, `latitude` - 优化地理位置查询

#### 示例数据
```sql
INSERT INTO shop_address (name, address, longitude, latitude, province_code, province_name, city_code, city_name, district_code, district_name, phone, status, delivery_radius, business_hours, description) 
VALUES ('北京朝阳店', '北京市朝阳区建国路88号', 116.456789, 39.912345, '110000', '北京市', '110100', '北京市', '110105', '朝阳区', '010-12345678', 1, 5.0, '09:00-22:00', '位于朝阳区核心商圈，交通便利');
```

---

### 2. 用户地址表（address_book）

#### 表说明
存储用户的收货地址信息，每个用户可以有多个地址。

#### 表结构
| 字段名 | 类型 | 长度 | 允许NULL | 默认值 | 说明 |
|--------|------|------|----------|--------|------|
| id | bigint | 20 | NO | AUTO_INCREMENT | 主键ID |
| user_id | bigint | 20 | NO | - | 用户ID |
| consignee | varchar | 50 | NO | - | 收货人 |
| phone | varchar | 20 | NO | - | 手机号 |
| sex | varchar | 2 | YES | NULL | 性别 0女 1男 |
| province_code | varchar | 20 | YES | NULL | 省级区划编号 |
| province_name | varchar | 50 | YES | NULL | 省级名称 |
| city_code | varchar | 20 | YES | NULL | 市级区划编号 |
| city_name | varchar | 50 | YES | NULL | 市级名称 |
| district_code | varchar | 20 | YES | NULL | 区级区划编号 |
| district_name | varchar | 50 | YES | NULL | 区级名称 |
| detail | varchar | 255 | NO | - | 详细地址 |
| label | varchar | 50 | YES | NULL | 标签（家、公司、学校等） |
| longitude | double | - | YES | NULL | 经度 |
| latitude | double | - | YES | NULL | 纬度 |
| is_default | tinyint | 1 | NO | 0 | 是否默认 0否 1是 |
| create_time | datetime | - | YES | CURRENT_TIMESTAMP | 创建时间 |
| update_time | datetime | - | YES | CURRENT_TIMESTAMP ON UPDATE | 更新时间 |

#### 索引
- PRIMARY KEY: `id`
- KEY `idx_user_id`: `user_id` - 快速查询用户地址
- KEY `idx_phone`: `phone` - 按手机号查询
- KEY `idx_is_default`: `is_default` - 查询默认地址
- KEY `idx_location`: `longitude`, `latitude` - 优化地理位置查询

#### 示例数据
```sql
INSERT INTO address_book (user_id, consignee, phone, sex, province_code, province_name, city_code, city_name, district_code, district_name, detail, label, longitude, latitude, is_default) 
VALUES (1, '张三', '13800138001', '1', '110000', '北京市', '110100', '北京市', '110105', '朝阳区', '建国路100号', '家', 116.456789, 39.912345, 1);
```

---

### 3. 用户表（user）- 更新字段

#### 新增字段
| 字段名 | 类型 | 允许NULL | 默认值 | 说明 |
|--------|------|----------|--------|------|
| longitude | double | YES | NULL | 经度 |
| latitude | double | YES | NULL | 纬度 |

#### 新增索引
- KEY `idx_phone`: `phone` - 快速查询手机号
- KEY `idx_openid`: `openid` - 快速查询微信用户
- KEY `idx_location`: `longitude`, `latitude` - 优化地理位置查询

---

## 二、数据库视图

### 1. v_user_shop_distance - 用户地址与商家距离视图

#### 说明
显示所有用户地址与所有启用状态商家的距离信息。

#### 视图字段
| 字段名 | 说明 |
|--------|------|
| address_id | 地址ID |
| user_id | 用户ID |
| consignee | 收货人 |
| phone | 手机号 |
| user_address | 用户地址 |
| user_longitude | 用户经度 |
| user_latitude | 用户纬度 |
| shop_id | 商家ID |
| shop_name | 商家名称 |
| shop_address | 商家地址 |
| shop_longitude | 商家经度 |
| shop_latitude | 商家纬度 |
| delivery_radius | 配送半径 |
| distance | 距离（公里） |

#### 使用示例
```sql
-- 查询用户1的所有地址与所有商家的距离
SELECT * FROM v_user_shop_distance WHERE user_id = 1;

-- 查询北京朝阳店5公里内的用户地址
SELECT * FROM v_user_shop_distance 
WHERE shop_id = 1 AND distance <= 5.0;
```

---

### 2. v_user_available_shops - 用户可配送商家视图

#### 说明
显示用户地址可配送的商家列表（距离在配送半径内）。

#### 视图字段
| 字段名 | 说明 |
|--------|------|
| user_id | 用户ID |
| address_id | 地址ID |
| shop_id | 商家ID |
| shop_name | 商家名称 |
| shop_address | 商家地址 |
| shop_phone | 商家电话 |
| business_hours | 营业时间 |
| description | 商家描述 |
| distance | 距离（公里） |

#### 使用示例
```sql
-- 查询用户1可配送的商家
SELECT * FROM v_user_available_shops WHERE user_id = 1;

-- 查询距离最近的商家
SELECT * FROM v_user_available_shops 
WHERE user_id = 1 
ORDER BY distance 
LIMIT 1;
```

---

## 三、存储过程

### calculate_distance - 计算两点距离

#### 说明
使用Haversine公式计算地球表面两点之间的球面距离。

#### 参数
- IN lat1: 第一点的纬度
- IN lon1: 第一点的经度
- IN lat2: 第二点的纬度
- IN lon2: 第二点的经度
- OUT distance: 两点之间的距离（公里）

#### 使用示例
```sql
CALL calculate_distance(39.912345, 116.456789, 39.914345, 116.458789, @distance);
SELECT @distance;
```

---

## 四、常用SQL查询

### 1. 商家相关查询

```sql
-- 查询所有启用的商家
SELECT * FROM shop_address WHERE status = 1;

-- 查询指定城市的商家
SELECT * FROM shop_address WHERE city_code = '110100' AND status = 1;

-- 查询指定配送半径内的商家（以某点为中心）
SELECT *, 
    (6371 * ACOS(
        COS(RADIANS(39.912345)) * COS(RADIANS(latitude)) *
        COS(RADIANS(longitude) - RADIANS(116.456789)) +
        SIN(RADIANS(39.912345)) * SIN(RADIANS(latitude))
    )) AS distance
FROM shop_address
WHERE status = 1
HAVING distance <= 5.0;
```

### 2. 用户地址相关查询

```sql
-- 查询用户的所有地址
SELECT * FROM address_book WHERE user_id = 1;

-- 查询用户的默认地址
SELECT * FROM address_book WHERE user_id = 1 AND is_default = 1;

-- 查询指定手机号的地址
SELECT * FROM address_book WHERE phone = '13800138001';
```

### 3. 距离计算查询

```sql
-- 计算用户地址与商家的距离
SELECT 
    ab.id AS address_id,
    ab.detail AS user_address,
    sa.name AS shop_name,
    sa.address AS shop_address,
    (6371 * ACOS(
        COS(RADIANS(ab.latitude)) * COS(RADIANS(sa.latitude)) *
        COS(RADIANS(sa.longitude) - RADIANS(ab.longitude)) +
        SIN(RADIANS(ab.latitude)) * SIN(RADIANS(sa.latitude))
    )) AS distance
FROM address_book ab
JOIN shop_address sa ON sa.status = 1
WHERE ab.user_id = 1;
```

---

## 五、Java实体类映射

### ShopAddress.java
```java
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShopAddress implements Serializable {
    private Long id;
    private String name;
    private String address;
    private Double longitude;
    private Double latitude;
    private String provinceCode;
    private String provinceName;
    private String cityCode;
    private String cityName;
    private String districtCode;
    private String districtName;
    private String phone;
    private Integer status;
    private Double deliveryRadius;
    private String businessHours;
    private String description;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
```

### AddressBook.java
```java
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressBook implements Serializable {
    private Long id;
    private Long userId;
    private String consignee;
    private String phone;
    private String sex;
    private String provinceCode;
    private String provinceName;
    private String cityCode;
    private String cityName;
    private String districtCode;
    private String districtName;
    private String detail;
    private String label;
    private Double longitude;
    private Double latitude;
    private Integer isDefault;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
```

---

## 六、注意事项

1. **经纬度格式**
   - 经度范围：-180 到 180
   - 纬度范围：-90 到 90
   - 中国地区经度范围：73 到 135
   - 中国地区纬度范围：18 到 54

2. **距离计算**
   - 使用Haversine公式计算球面距离
   - 地球半径设定为6371公里
   - 计算结果单位为公里

3. **索引优化**
   - 地理位置查询建议使用复合索引（longitude, latitude）
   - 频繁查询的字段建议添加索引
   - 注意索引对写入性能的影响

4. **数据一致性**
   - 用户地址的经纬度应与详细地址一致
   - 商家地址的经纬度应与详细地址一致
   - 建议使用地图API获取准确的经纬度

5. **性能优化**
   - 大量数据时建议使用空间索引
   - 距离计算建议在应用层完成
   - 可考虑使用Redis缓存常用查询结果
