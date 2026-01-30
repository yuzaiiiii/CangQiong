# 收货地址管理接口测试文档

## 用户端接口 (C端)

### 1. 新增地址
**请求方式**: POST
**请求路径**: `/user/addressBook`
**请求头**: 需要携带用户token
**请求参数**:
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
  "detail": "某某街道123号",
  "label": "家"
}
```
**响应**:
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```

### 2. 查询当前用户所有地址
**请求方式**: GET
**请求路径**: `/user/addressBook/list`
**请求头**: 需要携带用户token
**响应**:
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
      "detail": "某某街道123号",
      "label": "家",
      "isDefault": 1
    }
  ]
}
```

### 3. 根据ID查询地址
**请求方式**: GET
**请求路径**: `/user/addressBook/{id}`
**请求头**: 需要携带用户token
**响应**:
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
    "detail": "某某街道123号",
    "label": "家",
    "isDefault": 1
  }
}
```

### 4. 修改地址
**请求方式**: PUT
**请求路径**: `/user/addressBook`
**请求头**: 需要携带用户token
**请求参数**:
```json
{
  "id": 1,
  "consignee": "张三",
  "phone": "13800138000",
  "sex": "1",
  "provinceCode": "110000",
  "provinceName": "北京市",
  "cityCode": "110100",
  "cityName": "北京市",
  "districtCode": "110101",
  "districtName": "东城区",
  "detail": "某某街道456号(修改后)",
  "label": "家"
}
```
**响应**:
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```

### 5. 删除地址
**请求方式**: DELETE
**请求路径**: `/user/addressBook?id=1`
**请求头**: 需要携带用户token
**响应**:
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```

### 6. 设置默认地址
**请求方式**: PUT
**请求路径**: `/user/addressBook/default`
**请求头**: 需要携带用户token
**请求参数**:
```json
{
  "id": 1
}
```
**响应**:
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```

### 7. 查询默认地址
**请求方式**: GET
**请求路径**: `/user/addressBook/default`
**请求头**: 需要携带用户token
**响应**:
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
    "detail": "某某街道123号",
    "label": "家",
    "isDefault": 1
  }
}
```

---

## 管理端接口 (Admin)

### 1. 分页查询地址
**请求方式**: GET
**请求路径**: `/admin/addressBook/page`
**请求头**: 需要携带管理员token
**请求参数**:
- page: 页码 (必填)
- pageSize: 每页记录数 (必填)
- userId: 用户ID (可选)
- consignee: 收货人姓名 (可选,模糊查询)
- phone: 手机号 (可选,模糊查询)
- provinceName: 省份名称 (可选,模糊查询)
- cityName: 城市名称 (可选,模糊查询)
- districtName: 区县名称 (可选,模糊查询)

**示例请求**: `/admin/addressBook/page?page=1&pageSize=10&consignee=张`

**响应**:
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "total": 10,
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
        "detail": "某某街道123号",
        "label": "家",
        "isDefault": 1
      }
    ]
  }
}
```

### 2. 条件查询地址列表
**请求方式**: GET
**请求路径**: `/admin/addressBook/list`
**请求头**: 需要携带管理员token
**请求参数**:
- userId: 用户ID (可选)
- phone: 手机号 (可选)
- isDefault: 是否默认 (可选)

**示例请求**: `/admin/addressBook/list?userId=1&isDefault=1`

**响应**:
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
      "detail": "某某街道123号",
      "label": "家",
      "isDefault": 1
    }
  ]
}
```

### 3. 根据ID查询地址
**请求方式**: GET
**请求路径**: `/admin/addressBook/{id}`
**请求头**: 需要携带管理员token
**响应**:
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
    "detail": "某某街道123号",
    "label": "家",
    "isDefault": 1
  }
}
```

### 4. 新增地址
**请求方式**: POST
**请求路径**: `/admin/addressBook`
**请求头**: 需要携带管理员token
**请求参数**:
```json
{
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
  "detail": "某某街道123号",
  "label": "家",
  "isDefault": 0
}
```
**响应**:
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```

### 5. 修改地址
**请求方式**: PUT
**请求路径**: `/admin/addressBook`
**请求头**: 需要携带管理员token
**请求参数**:
```json
{
  "id": 1,
  "consignee": "张三",
  "phone": "13800138000",
  "sex": "1",
  "provinceCode": "110000",
  "provinceName": "北京市",
  "cityCode": "110100",
  "cityName": "北京市",
  "districtCode": "110101",
  "districtName": "东城区",
  "detail": "某某街道456号(修改后)",
  "label": "家"
}
```
**响应**:
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```

### 6. 删除地址
**请求方式**: DELETE
**请求路径**: `/admin/addressBook?id=1`
**请求头**: 需要携带管理员token
**响应**:
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```
