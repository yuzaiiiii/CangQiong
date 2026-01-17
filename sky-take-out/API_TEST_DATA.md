# 外卖小程序收货地址功能接口测试数据

## 一、数据库初始化

### 1. 执行SQL脚本
文件位置：`database.sql`

执行该脚本将创建以下表并插入测试数据：
- `address_book` - 地址簿表
- `orders` - 订单表
- `user` - 用户表

### 2. 测试数据概览

#### 用户数据
| 用户ID | 姓名 | 手机号 | 性别 |
|--------|------|--------|------|
| 1 | 张三 | 13800138000 | 男 |
| 2 | 李四 | 13900139000 | 女 |
| 3 | 王五 | 13700137000 | 男 |

#### 地址簿数据
| 地址ID | 用户ID | 收货人 | 手机号 | 省份 | 城市 | 区县 | 详细地址 | 标签 | 是否默认 |
|--------|--------|--------|--------|------|------|------|----------|------|----------|
| 1 | 1 | 张三 | 13800138000 | 北京市 | 北京市 | 东城区 | 朝阳门街道1号 | 家 | 是 |
| 2 | 1 | 张三 | 13800138000 | 北京市 | 北京市 | 朝阳区 | 望京街道2号 | 公司 | 否 |
| 3 | 1 | 张三 | 13800138000 | 上海市 | 上海市 | 徐汇区 | 徐家汇街道3号 | 学校 | 否 |
| 4 | 2 | 李四 | 13900139000 | 广东省 | 深圳市 | 南山区 | 科技园4号 | 家 | 是 |
| 5 | 2 | 李四 | 13900139000 | 广东省 | 深圳市 | 福田区 | 华强北5号 | 公司 | 否 |
| 6 | 3 | 王五 | 13700137000 | 浙江省 | 杭州市 | 上城区 | 西湖大道6号 | 家 | 是 |

#### 订单数据
| 订单号 | 用户ID | 地址ID | 收货人 | 手机号 | 完整地址 | 订单状态 | 金额 |
|--------|--------|--------|--------|--------|----------|----------|------|
| 20250117001 | 1 | 1 | 张三 | 13800138000 | 北京市东城区朝阳门街道1号 | 已完成 | 58.00 |
| 20250117002 | 1 | 2 | 张三 | 13800138000 | 北京市朝阳区望京街道2号 | 已完成 | 45.00 |
| 20250117003 | 2 | 4 | 李四 | 13900139000 | 广东省深圳市南山区科技园4号 | 已完成 | 72.50 |
| 20250117004 | 1 | 1 | 张三 | 13800138000 | 北京市东城区朝阳门街道1号 | 已接单 | 88.00 |
| 20250117005 | 3 | 6 | 王五 | 13700137000 | 浙江省杭州市上城区西湖大道6号 | 待接单 | 35.00 |

---

## 二、C端用户接口测试数据

### 1. 查询当前登录用户的所有地址信息
**接口地址：** `GET /user/addressBook/list`

**请求头：**
```
Authorization: Bearer {用户token}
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
      "phone": "13800138000",
      "sex": "1",
      "provinceCode": "110000",
      "provinceName": "北京市",
      "cityCode": "110100",
      "cityName": "北京市",
      "districtCode": "110101",
      "districtName": "东城区",
      "detail": "朝阳门街道1号",
      "label": "家",
      "isDefault": 1
    },
    {
      "id": 2,
      "userId": 1,
      "consignee": "张三",
      "phone": "13800138000",
      "sex": "1",
      "provinceCode": "110000",
      "provinceName": "北京市",
      "cityCode": "110100",
      "cityName": "北京市",
      "districtCode": "110105",
      "districtName": "朝阳区",
      "detail": "望京街道2号",
      "label": "公司",
      "isDefault": 0
    },
    {
      "id": 3,
      "userId": 1,
      "consignee": "张三",
      "phone": "13800138000",
      "sex": "1",
      "provinceCode": "310000",
      "provinceName": "上海市",
      "cityCode": "310100",
      "cityName": "上海市",
      "districtCode": "310104",
      "districtName": "徐汇区",
      "detail": "徐家汇街道3号",
      "label": "学校",
      "isDefault": 0
    }
  ]
}
```

---

### 2. 新增地址
**接口地址：** `POST /user/addressBook`

**请求头：**
```
Authorization: Bearer {用户token}
Content-Type: application/json
```

**请求体示例1（新增家庭地址）：**
```json
{
  "consignee": "张三",
  "phone": "13800138000",
  "sex": "1",
  "provinceCode": "440000",
  "provinceName": "广东省",
  "cityCode": "440300",
  "cityName": "深圳市",
  "districtCode": "440305",
  "districtName": "南山区",
  "detail": "科技园南区7号",
  "label": "家"
}
```

**请求体示例2（新增公司地址）：**
```json
{
  "consignee": "张三",
  "phone": "13800138000",
  "sex": "1",
  "provinceCode": "110000",
  "provinceName": "北京市",
  "cityCode": "110100",
  "cityName": "北京市",
  "districtCode": "110108",
  "districtName": "海淀区",
  "detail": "中关村大街8号",
  "label": "公司"
}
```

**响应示例：**
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```

---

### 3. 根据id查询地址
**接口地址：** `GET /user/addressBook/{id}`

**请求示例：** `GET /user/addressBook/1`

**响应示例：**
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
    "detail": "朝阳门街道1号",
    "label": "家",
    "isDefault": 1
  }
}
```

---

### 4. 根据id修改地址
**接口地址：** `PUT /user/addressBook`

**请求头：**
```
Authorization: Bearer {用户token}
Content-Type: application/json
```

**请求体示例：**
```json
{
  "id": 2,
  "consignee": "张三",
  "phone": "13800138000",
  "sex": "1",
  "provinceCode": "110000",
  "provinceName": "北京市",
  "cityCode": "110100",
  "cityName": "北京市",
  "districtCode": "110105",
  "districtName": "朝阳区",
  "detail": "望京街道2号A座",
  "label": "公司",
  "isDefault": 0
}
```

**响应示例：**
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```

---

### 5. 设置默认地址
**接口地址：** `PUT /user/addressBook/default`

**请求头：**
```
Authorization: Bearer {用户token}
Content-Type: application/json
```

**请求体示例：**
```json
{
  "id": 2,
  "userId": 1,
  "isDefault": 1
}
```

**响应示例：**
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```

---

### 6. 根据id删除地址
**接口地址：** `DELETE /user/addressBook?id={id}`

**请求示例：** `DELETE /user/addressBook?id=3`

**响应示例：**
```json
{
  "code": 1,
  "msg": null,
  "data": null
}
```

---

### 7. 查询默认地址
**接口地址：** `GET /user/addressBook/default`

**请求头：**
```
Authorization: Bearer {用户token}
```

**响应示例：**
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
    "detail": "朝阳门街道1号",
    "label": "家",
    "isDefault": 1
  }
}
```

---

### 8. 用户下单（选择收货地址）
**接口地址：** `POST /user/order/submit`

**请求头：**
```
Authorization: Bearer {用户token}
Content-Type: application/json
```

**请求体示例：**
```json
{
  "addressBookId": 1,
  "payMethod": 1,
  "remark": "不要辣",
  "estimatedDeliveryTime": "2025-01-17 12:30:00",
  "deliveryStatus": 1,
  "tablewareNumber": 1,
  "tablewareStatus": 1,
  "packAmount": 2,
  "amount": 58.00
}
```

**响应示例：**
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "id": 6,
    "orderTime": "2025-01-17T10:30:00",
    "orderNumber": "1737109800000",
    "orderAmount": 58.00
  }
}
```

---

## 三、管理端接口测试数据

### 1. 分页查询地址簿
**接口地址：** `GET /admin/addressBook/page`

**请求头：**
```
Authorization: Bearer {管理员token}
```

**请求参数：**
- `page`: 页码（从1开始）
- `pageSize`: 每页记录数
- `userId`: 用户ID（可选）
- `phone`: 手机号（可选）

**请求示例：** `GET /admin/addressBook/page?page=1&pageSize=10&userId=1`

**响应示例：**
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "total": 3,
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
        "detail": "朝阳门街道1号",
        "label": "家",
        "isDefault": 1
      },
      {
        "id": 2,
        "userId": 1,
        "consignee": "张三",
        "phone": "13800138000",
        "sex": "1",
        "provinceCode": "110000",
        "provinceName": "北京市",
        "cityCode": "110100",
        "cityName": "北京市",
        "districtCode": "110105",
        "districtName": "朝阳区",
        "detail": "望京街道2号",
        "label": "公司",
        "isDefault": 0
      },
      {
        "id": 3,
        "userId": 1,
        "consignee": "张三",
        "phone": "13800138000",
        "sex": "1",
        "provinceCode": "310000",
        "provinceName": "上海市",
        "cityCode": "310100",
        "cityName": "上海市",
        "districtCode": "310104",
        "districtName": "徐汇区",
        "detail": "徐家汇街道3号",
        "label": "学校",
        "isDefault": 0
      }
    ]
  }
}
```

---

### 2. 根据id查询地址
**接口地址：** `GET /admin/addressBook/{id}`

**请求示例：** `GET /admin/addressBook/1`

**响应示例：**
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
    "detail": "朝阳门街道1号",
    "label": "家",
    "isDefault": 1
  }
}
```

---

### 3. 根据用户id查询地址列表
**接口地址：** `GET /admin/addressBook/user/{userId}`

**请求示例：** `GET /admin/addressBook/user/1`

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
      "phone": "13800138000",
      "sex": "1",
      "provinceCode": "110000",
      "provinceName": "北京市",
      "cityCode": "110100",
      "cityName": "北京市",
      "districtCode": "110101",
      "districtName": "东城区",
      "detail": "朝阳门街道1号",
      "label": "家",
      "isDefault": 1
    },
    {
      "id": 2,
      "userId": 1,
      "consignee": "张三",
      "phone": "13800138000",
      "sex": "1",
      "provinceCode": "110000",
      "provinceName": "北京市",
      "cityCode": "110100",
      "cityName": "北京市",
      "districtCode": "110105",
      "districtName": "朝阳区",
      "detail": "望京街道2号",
      "label": "公司",
      "isDefault": 0
    },
    {
      "id": 3,
      "userId": 1,
      "consignee": "张三",
      "phone": "13800138000",
      "sex": "1",
      "provinceCode": "310000",
      "provinceName": "上海市",
      "cityCode": "310100",
      "cityName": "上海市",
      "districtCode": "310104",
      "districtName": "徐汇区",
      "detail": "徐家汇街道3号",
      "label": "学校",
      "isDefault": 0
    }
  ]
}
```

---

### 4. 查询订单详情（包含完整地址信息）
**接口地址：** `GET /admin/order/details/{id}`

**请求示例：** `GET /admin/order/details/1`

**响应示例：**
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "id": 1,
    "number": "20250117001",
    "status": 5,
    "userId": 1,
    "addressBookId": 1,
    "orderTime": "2025-01-17T10:00:00",
    "checkoutTime": null,
    "payMethod": null,
    "payStatus": 0,
    "amount": 58.00,
    "remark": "不要辣",
    "userName": null,
    "phone": "13800138000",
    "address": "北京市东城区朝阳门街道1号",
    "consignee": "张三",
    "cancelReason": null,
    "rejectionReason": null,
    "cancelTime": null,
    "estimatedDeliveryTime": null,
    "deliveryStatus": 1,
    "deliveryTime": null,
    "packAmount": 2,
    "tablewareNumber": 1,
    "tablewareStatus": 1,
    "orderDishes": "宫保鸡丁*2;红烧肉*1;",
    "orderDetailList": [
      {
        "id": 1,
        "orderId": 1,
        "dishId": 1,
        "setmealId": null,
        "dishName": "宫保鸡丁",
        "setmealName": null,
        "number": 2,
        "amount": 38.00
      },
      {
        "id": 2,
        "orderId": 1,
        "dishId": 2,
        "setmealId": null,
        "dishName": "红烧肉",
        "setmealName": null,
        "number": 1,
        "amount": 20.00
      }
    ],
    "addressBook": {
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
      "detail": "朝阳门街道1号",
      "label": "家",
      "isDefault": 1
    }
  }
}
```

---

### 5. 订单搜索（包含完整地址信息）
**接口地址：** `GET /admin/order/conditionSearch`

**请求头：**
```
Authorization: Bearer {管理员token}
```

**请求参数：**
- `page`: 页码
- `pageSize`: 每页记录数
- `number`: 订单号（可选）
- `phone`: 手机号（可选）
- `userId`: 用户ID（可选）
- `status`: 订单状态（可选）
- `beginTime`: 开始时间（可选）
- `endTime`: 结束时间（可选）

**请求示例：** `GET /admin/order/conditionSearch?page=1&pageSize=10&userId=1`

**响应示例：**
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "total": 3,
    "records": [
      {
        "id": 4,
        "number": "20250117004",
        "status": 3,
        "userId": 1,
        "addressBookId": 1,
        "orderTime": "2025-01-17T14:00:00",
        "phone": "13800138000",
        "address": "北京市东城区朝阳门街道1号",
        "consignee": "张三",
        "amount": 88.00,
        "orderDishes": "麻婆豆腐*3;回锅肉*2;",
        "addressBook": {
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
          "detail": "朝阳门街道1号",
          "label": "家",
          "isDefault": 1
        }
      },
      {
        "id": 2,
        "number": "20250117002",
        "status": 5,
        "userId": 1,
        "addressBookId": 2,
        "orderTime": "2025-01-17T12:00:00",
        "phone": "13800138000",
        "address": "北京市朝阳区望京街道2号",
        "consignee": "张三",
        "amount": 45.00,
        "orderDishes": "鱼香肉丝*1;",
        "addressBook": {
          "id": 2,
          "userId": 1,
          "consignee": "张三",
          "phone": "13800138000",
          "sex": "1",
          "provinceCode": "110000",
          "provinceName": "北京市",
          "cityCode": "110100",
          "cityName": "北京市",
          "districtCode": "110105",
          "districtName": "朝阳区",
          "detail": "望京街道2号",
          "label": "公司",
          "isDefault": 0
        }
      },
      {
        "id": 1,
        "number": "20250117001",
        "status": 5,
        "userId": 1,
        "addressBookId": 1,
        "orderTime": "2025-01-17T10:00:00",
        "phone": "13800138000",
        "address": "北京市东城区朝阳门街道1号",
        "consignee": "张三",
        "amount": 58.00,
        "orderDishes": "宫保鸡丁*2;红烧肉*1;",
        "addressBook": {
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
          "detail": "朝阳门街道1号",
          "label": "家",
          "isDefault": 1
        }
      }
    ]
  }
}
```

---

## 四、功能说明

### 1. 用户端功能
- ✅ 查询当前登录用户的所有地址信息
- ✅ 新增收货地址
- ✅ 修改收货地址
- ✅ 删除收货地址
- ✅ 设置默认地址
- ✅ 查询默认地址
- ✅ 下单时选择收货地址（通过addressBookId）
- ✅ 下单时自动保存完整地址信息（省市区+详细地址）

### 2. 管理端功能
- ✅ 分页查询地址簿（支持按用户ID和手机号筛选）
- ✅ 根据ID查询地址详情
- ✅ 根据用户ID查询地址列表
- ✅ 查询订单详情时显示完整地址信息
- ✅ 订单搜索时显示完整地址信息

### 3. 地址信息完整性
- 订单表中的address字段现在保存完整地址（省+市+区+详细地址）
- OrderVO中新增addressBook字段，保存完整的地址簿对象
- 管理端查询订单时可以看到用户选择的完整地址信息

---

## 五、测试注意事项

1. **用户登录**：所有C端接口都需要在请求头中携带有效的用户token
2. **管理员登录**：所有管理端接口都需要在请求头中携带有效的管理员token
3. **地址ID有效性**：下单时使用的addressBookId必须存在且属于当前用户
4. **默认地址唯一性**：设置默认地址时会自动将该用户的其他地址设为非默认
5. **地址完整性**：新增地址时建议填写完整的省市区信息，以便下单时生成完整地址

---

## 六、代码修改说明

### 修改的文件：
1. `sky-pojo/src/main/java/com/sky/vo/OrderVO.java` - 新增addressBook字段
2. `sky-server/src/main/java/com/sky/service/impl/OrderServiceImpl.java` - 完善下单逻辑和订单详情查询逻辑
3. 新增 `sky-server/src/main/java/com/sky/controller/admin/AddressBookController.java` - 管理端地址查询接口

### 新增的文件：
1. `database.sql` - 数据库建表语句和测试数据
2. `API_TEST_DATA.md` - 本文档，接口测试数据
