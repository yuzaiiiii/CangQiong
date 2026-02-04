# 收货地址管理接口文档

## 一、数据库表结构

```sql
-- 地址簿表
CREATE TABLE address_book (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键id',
    user_id BIGINT NOT NULL COMMENT '用户id',
    consignee VARCHAR(50) NOT NULL COMMENT '收货人姓名',
    phone VARCHAR(20) NOT NULL COMMENT '手机号',
    sex VARCHAR(2) DEFAULT '1' COMMENT '性别 0 女 1 男',
    province_code VARCHAR(12) COMMENT '省级区划编号',
    province_name VARCHAR(50) COMMENT '省级名称',
    city_code VARCHAR(12) COMMENT '市级区划编号',
    city_name VARCHAR(50) COMMENT '市级名称',
    district_code VARCHAR(12) COMMENT '区级区划编号',
    district_name VARCHAR(50) COMMENT '区级名称',
    detail VARCHAR(200) NOT NULL COMMENT '详细地址',
    label VARCHAR(20) COMMENT '标签（家/公司/学校）',
    is_default TINYINT DEFAULT 0 COMMENT '是否默认 0否 1是',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='地址簿表';

-- 创建索引
CREATE INDEX idx_user_id ON address_book(user_id);
CREATE INDEX idx_phone ON address_book(phone);
```

## 二、用户端接口（C端）

### 1. 查询当前登录用户的所有地址信息
- **接口地址**: `GET /user/addressBook/list`
- **请求头**: `Authorization: Bearer {token}`
- **响应示例**:
```json
{
    "code": 1,
    "msg": null,
    "data": [
        {
            "id": 1,
            "userId": 1,
            "consignee": "张三",
            "phone": "13800138000",
            "sex": "1",
            "provinceCode": "110000",
            "provinceName": "北京市",
            "cityCode": "110100",
            "cityName": "北京市",
            "districtCode": "110101",
            "districtName": "东城区",
            "detail": "某某街道某某小区1号楼1单元101",
            "label": "家",
            "isDefault": 1
        }
    ]
}
```

### 2. 新增地址
- **接口地址**: `POST /user/addressBook`
- **请求头**: `Authorization: Bearer {token}`
- **Content-Type**: `application/json`
- **请求参数**:
```json
{
    "consignee": "张三",
    "phone": "13800138000",
    "sex": "1",
    "provinceCode": "110000",
    "provinceName": "北京市",
    "cityCode": "110100",
    "cityName": "北京市",
    "districtCode": "110101",
    "districtName": "东城区",
    "detail": "某某街道某某小区1号楼1单元101",
    "label": "家"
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

### 3. 根据id查询地址
- **接口地址**: `GET /user/addressBook/{id}`
- **请求头**: `Authorization: Bearer {token}`
- **响应示例**:
```json
{
    "code": 1,
    "msg": null,
    "data": {
        "id": 1,
        "userId": 1,
        "consignee": "张三",
        "phone": "13800138000",
        "sex": "1",
        "provinceCode": "110000",
        "provinceName": "北京市",
        "cityCode": "110100",
        "cityName": "北京市",
        "districtCode": "110101",
        "districtName": "东城区",
        "detail": "某某街道某某小区1号楼1单元101",
        "label": "家",
        "isDefault": 1
    }
}
```

### 4. 根据id修改地址
- **接口地址**: `PUT /user/addressBook`
- **请求头**: `Authorization: Bearer {token}`
- **Content-Type**: `application/json`
- **请求参数**:
```json
{
    "id": 1,
    "consignee": "张三（修改后）",
    "phone": "13800138001",
    "sex": "1",
    "provinceCode": "110000",
    "provinceName": "北京市",
    "cityCode": "110100",
    "cityName": "北京市",
    "districtCode": "110102",
    "districtName": "西城区",
    "detail": "某某街道某某小区2号楼2单元202",
    "label": "公司"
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

### 5. 设置默认地址
- **接口地址**: `PUT /user/addressBook/default`
- **请求头**: `Authorization: Bearer {token}`
- **Content-Type**: `application/json`
- **请求参数**:
```json
{
    "id": 1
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

### 6. 根据id删除地址
- **接口地址**: `DELETE /user/addressBook?id={id}`
- **请求头**: `Authorization: Bearer {token}`
- **响应示例**:
```json
{
    "code": 1,
    "msg": null,
    "data": null
}
```

### 7. 查询默认地址
- **接口地址**: `GET /user/addressBook/default`
- **请求头**: `Authorization: Bearer {token}`
- **响应示例**:
```json
{
    "code": 1,
    "msg": null,
    "data": {
        "id": 1,
        "userId": 1,
        "consignee": "张三",
        "phone": "13800138000",
        "sex": "1",
        "provinceCode": "110000",
        "provinceName": "北京市",
        "cityCode": "110100",
        "cityName": "北京市",
        "districtCode": "110101",
        "districtName": "东城区",
        "detail": "某某街道某某小区1号楼1单元101",
        "label": "家",
        "isDefault": 1
    }
}
```

## 三、管理端接口

### 1. 分页查询地址信息
- **接口地址**: `GET /admin/addressBook/page`
- **请求头**: `Authorization: Bearer {token}`
- **请求参数**:
  - `userId`: 用户id（可选）
  - `consignee`: 收货人姓名（可选，支持模糊查询）
  - `phone`: 手机号（可选，支持模糊查询）
  - `page`: 页码（必填，默认1）
  - `pageSize`: 每页记录数（必填，默认10）
- **请求示例**: `GET /admin/addressBook/page?page=1&pageSize=10&consignee=张三`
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
                "userId": 1,
                "consignee": "张三",
                "phone": "13800138000",
                "sex": "1",
                "provinceCode": "110000",
                "provinceName": "北京市",
                "cityCode": "110100",
                "cityName": "北京市",
                "districtCode": "110101",
                "districtName": "东城区",
                "detail": "某某街道某某小区1号楼1单元101",
                "label": "家",
                "isDefault": 1
            },
            {
                "id": 2,
                "userId": 2,
                "consignee": "李四",
                "phone": "13900139000",
                "sex": "0",
                "provinceCode": "310000",
                "provinceName": "上海市",
                "cityCode": "310100",
                "cityName": "上海市",
                "districtCode": "310101",
                "districtName": "黄浦区",
                "detail": "某某路某某大厦10层",
                "label": "公司",
                "isDefault": 0
            }
        ]
    }
}
```

### 2. 条件查询地址信息
- **接口地址**: `GET /admin/addressBook/list`
- **请求头**: `Authorization: Bearer {token}`
- **请求参数**:
  - `userId`: 用户id（可选）
  - `consignee`: 收货人姓名（可选）
  - `phone`: 手机号（可选）
  - `isDefault`: 是否默认地址 0否 1是（可选）
- **请求示例**: `GET /admin/addressBook/list?userId=1&isDefault=1`
- **响应示例**:
```json
{
    "code": 1,
    "msg": null,
    "data": [
        {
            "id": 1,
            "userId": 1,
            "consignee": "张三",
            "phone": "13800138000",
            "sex": "1",
            "provinceCode": "110000",
            "provinceName": "北京市",
            "cityCode": "110100",
            "cityName": "北京市",
            "districtCode": "110101",
            "districtName": "东城区",
            "detail": "某某街道某某小区1号楼1单元101",
            "label": "家",
            "isDefault": 1
        }
    ]
}
```

### 3. 新增地址
- **接口地址**: `POST /admin/addressBook`
- **请求头**: `Authorization: Bearer {token}`
- **Content-Type**: `application/json`
- **请求参数**:
```json
{
    "userId": 1,
    "consignee": "张三（管理端新增）",
    "phone": "13800138002",
    "sex": "1",
    "provinceCode": "440000",
    "provinceName": "广东省",
    "cityCode": "440100",
    "cityName": "广州市",
    "districtCode": "440106",
    "districtName": "天河区",
    "detail": "某某路某某科技园B栋",
    "label": "学校"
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

### 4. 根据id查询地址
- **接口地址**: `GET /admin/addressBook/{id}`
- **请求头**: `Authorization: Bearer {token}`
- **响应示例**:
```json
{
    "code": 1,
    "msg": null,
    "data": {
        "id": 1,
        "userId": 1,
        "consignee": "张三",
        "phone": "13800138000",
        "sex": "1",
        "provinceCode": "110000",
        "provinceName": "北京市",
        "cityCode": "110100",
        "cityName": "北京市",
        "districtCode": "110101",
        "districtName": "东城区",
        "detail": "某某街道某某小区1号楼1单元101",
        "label": "家",
        "isDefault": 1
    }
}
```

### 5. 修改地址信息
- **接口地址**: `PUT /admin/addressBook`
- **请求头**: `Authorization: Bearer {token}`
- **Content-Type**: `application/json`
- **请求参数**:
```json
{
    "id": 1,
    "consignee": "张三（管理端修改）",
    "phone": "13800138001",
    "sex": "1",
    "provinceCode": "110000",
    "provinceName": "北京市",
    "cityCode": "110100",
    "cityName": "北京市",
    "districtCode": "110102",
    "districtName": "西城区",
    "detail": "某某街道某某小区3号楼3单元303",
    "label": "学校",
    "isDefault": 0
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

### 6. 根据id删除地址
- **接口地址**: `DELETE /admin/addressBook/{id}`
- **请求头**: `Authorization: Bearer {token}`
- **响应示例**:
```json
{
    "code": 1,
    "msg": null,
    "data": null
}
```

### 7. 根据用户id查询该用户的所有地址
- **接口地址**: `GET /admin/addressBook/user/{userId}`
- **请求头**: `Authorization: Bearer {token}`
- **响应示例**:
```json
{
    "code": 1,
    "msg": null,
    "data": [
        {
            "id": 1,
            "userId": 1,
            "consignee": "张三",
            "phone": "13800138000",
            "sex": "1",
            "provinceCode": "110000",
            "provinceName": "北京市",
            "cityCode": "110100",
            "cityName": "北京市",
            "districtCode": "110101",
            "districtName": "东城区",
            "detail": "某某街道某某小区1号楼1单元101",
            "label": "家",
            "isDefault": 1
        }
    ]
}
```

### 8. 设置默认地址
- **接口地址**: `PUT /admin/addressBook/default`
- **请求头**: `Authorization: Bearer {token}`
- **Content-Type**: `application/json`
- **请求参数**:
```json
{
    "id": 2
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

## 四、测试数据

```sql
-- 插入测试数据
INSERT INTO address_book (user_id, consignee, phone, sex, province_code, province_name, city_code, city_name, district_code, district_name, detail, label, is_default) VALUES
(1, '张三', '13800138000', '1', '110000', '北京市', '110100', '北京市', '110101', '东城区', '某某街道某某小区1号楼1单元101', '家', 1),
(1, '张三', '13800138001', '1', '110000', '北京市', '110100', '北京市', '110102', '西城区', '某某路某某大厦10层', '公司', 0),
(2, '李四', '13900139000', '0', '310000', '上海市', '310100', '上海市', '310101', '黄浦区', '某某路某某广场5层', '公司', 1),
(2, '李四', '13900139001', '0', '310000', '上海市', '310100', '上海市', '310104', '徐汇区', '某某路某某小区2号楼', '家', 0),
(3, '王五', '13700137000', '1', '440000', '广东省', '440100', '广州市', '440106', '天河区', '某某路某某科技园A栋', '公司', 1);
```
