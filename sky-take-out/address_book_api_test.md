# 地址簿接口测试数据

## 一、用户端接口（/user/addressBook）

### 1. 查询当前登录用户的所有地址信息
**GET** `/user/addressBook/list`

**请求头：**
```
token: 用户登录后的token
```

**响应示例：**
```json
{
    "code": 1,
    "msg": null,
    "data": [
        {
            "id": 1,
            "userId": 1,
            "consignee": "张三",
            "phone": "13800138001",
            "sex": "1",
            "provinceCode": "110000",
            "provinceName": "北京市",
            "cityCode": "110100",
            "cityName": "北京市",
            "districtCode": "110101",
            "districtName": "东城区",
            "detail": "某某街道某某小区1号楼1单元101室",
            "label": "家",
            "isDefault": 1
        }
    ]
}
```

### 2. 新增地址
**POST** `/user/addressBook`

**请求头：**
```
token: 用户登录后的token
Content-Type: application/json
```

**请求体：**
```json
{
    "consignee": "王五",
    "phone": "13800138005",
    "sex": "1",
    "provinceCode": "440000",
    "provinceName": "广东省",
    "cityCode": "440100",
    "cityName": "广州市",
    "districtCode": "440106",
    "districtName": "天河区",
    "detail": "某某路某某巷8号",
    "label": "家"
}
```

### 3. 根据id查询地址
**GET** `/user/addressBook/{id}`

**请求头：**
```
token: 用户登录后的token
```

### 4. 根据id修改地址
**PUT** `/user/addressBook`

**请求头：**
```
token: 用户登录后的token
Content-Type: application/json
```

**请求体：**
```json
{
    "id": 1,
    "consignee": "张三",
    "phone": "13800138001",
    "sex": "1",
    "provinceCode": "110000",
    "provinceName": "北京市",
    "cityCode": "110100",
    "cityName": "北京市",
    "districtCode": "110101",
    "districtName": "东城区",
    "detail": "某某街道某某小区1号楼1单元101室（修改后）",
    "label": "家"
}
```

### 5. 设置默认地址
**PUT** `/user/addressBook/default`

**请求头：**
```
token: 用户登录后的token
Content-Type: application/json
```

**请求体：**
```json
{
    "id": 2
}
```

### 6. 根据id删除地址
**DELETE** `/user/addressBook?id={id}`

**请求头：**
```
token: 用户登录后的token
```

### 7. 查询默认地址
**GET** `/user/addressBook/default`

**请求头：**
```
token: 用户登录后的token
```

---

## 二、管理端接口（/admin/addressBook）

### 1. 分页查询地址簿
**GET** `/admin/addressBook/page?page=1&pageSize=10&consignee=张三&phone=138`

**请求头：**
```
token: 管理员登录后的token
```

**响应示例：**
```json
{
    "code": 1,
    "msg": null,
    "data": {
        "total": 5,
        "records": [
            {
                "id": 1,
                "userId": 1,
                "consignee": "张三",
                "phone": "13800138001",
                "sex": "1",
                "provinceCode": "110000",
                "provinceName": "北京市",
                "cityCode": "110100",
                "cityName": "北京市",
                "districtCode": "110101",
                "districtName": "东城区",
                "detail": "某某街道某某小区1号楼1单元101室",
                "label": "家",
                "isDefault": 1
            }
        ]
    }
}
```

### 2. 条件查询地址簿
**GET** `/admin/addressBook/list?userId=1`

**请求头：**
```
token: 管理员登录后的token
```

### 3. 新增地址
**POST** `/admin/addressBook`

**请求头：**
```
token: 管理员登录后的token
Content-Type: application/json
```

**请求体：**
```json
{
    "userId": 3,
    "consignee": "赵六",
    "phone": "13800138006",
    "sex": "0",
    "provinceCode": "330000",
    "provinceName": "浙江省",
    "cityCode": "330100",
    "cityName": "杭州市",
    "districtCode": "330106",
    "districtName": "西湖区",
    "detail": "某某路123号",
    "label": "公司",
    "isDefault": 0
}
```

### 4. 根据id查询地址
**GET** `/admin/addressBook/{id}`

**请求头：**
```
token: 管理员登录后的token
```

### 5. 根据id修改地址
**PUT** `/admin/addressBook`

**请求头：**
```
token: 管理员登录后的token
Content-Type: application/json
```

**请求体：**
```json
{
    "id": 1,
    "consignee": "张三",
    "phone": "13800138001",
    "sex": "1",
    "provinceCode": "110000",
    "provinceName": "北京市",
    "cityCode": "110100",
    "cityName": "北京市",
    "districtCode": "110101",
    "districtName": "东城区",
    "detail": "某某街道某某小区1号楼1单元101室（管理员修改）",
    "label": "家",
    "isDefault": 1
}
```

### 6. 根据id删除地址
**DELETE** `/admin/addressBook?id={id}`

**请求头：**
```
token: 管理员登录后的token
```
