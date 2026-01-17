# 外卖小程序系统 - 收货地址功能 API 测试数据

## 一、地址簿接口测试数据

### 1. 新增收货地址
- **接口地址**: `POST /user/addressBook`
- **请求头**: 
  ```
  Content-Type: application/json
  token: {{user_token}}
  ```
- **请求体**:
  ```json
  {
    "consignee": "张三",
    "phone": "13800138001",
    "sex": "1",
    "provinceCode": "110000",
    "provinceName": "北京市",
    "cityCode": "110100",
    "cityName": "北京市",
    "districtCode": "110101",
    "districtName": "东城区",
    "detail": "建国门内大街18号",
    "label": "公司"
  }
  ```
- **响应示例**:
  ```json
  {
    "code": 1,
    "msg": "成功",
    "data": null
  }
  ```

### 2. 查询当前用户所有地址
- **接口地址**: `GET /user/addressBook/list`
- **请求头**:
  ```
  token: {{user_token}}
  ```
- **响应示例**:
  ```json
  {
    "code": 1,
    "msg": "成功",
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
        "detail": "建国门内大街18号",
        "label": "公司",
        "isDefault": 1
      },
      {
        "id": 2,
        "userId": 1,
        "consignee": "张三",
        "phone": "13800138001",
        "sex": "1",
        "provinceCode": "110000",
        "provinceName": "北京市",
        "cityCode": "110100",
        "cityName": "北京市",
        "districtCode": "110105",
        "districtName": "朝阳区",
        "detail": "光华路8号和乔大厦",
        "label": "家",
        "isDefault": 0
      }
    ]
  }
  ```

### 3. 查询默认地址
- **接口地址**: `GET /user/addressBook/default`
- **请求头**:
  ```
  token: {{user_token}}
  ```
- **响应示例**:
  ```json
  {
    "code": 1,
    "msg": "成功",
    "data": {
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
      "detail": "建国门内大街18号",
      "label": "公司",
      "isDefault": 1
    }
  }
  ```

### 4. 设置默认地址
- **接口地址**: `PUT /user/addressBook/default`
- **请求头**:
  ```
  Content-Type: application/json
  token: {{user_token}}
  ```
- **请求体**:
  ```json
  {
    "id": 2
  }
  ```
- **响应示例**:
  ```json
  {
    "code": 1,
    "msg": "成功",
    "data": null
  }
  ```

### 5. 根据ID查询地址
- **接口地址**: `GET /user/addressBook/{id}`
- **请求头**:
  ```
  token: {{user_token}}
  ```
- **路径参数**: `id=1`
- **响应示例**:
  ```json
  {
    "code": 1,
    "msg": "成功",
    "data": {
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
      "detail": "建国门内大街18号",
      "label": "公司",
      "isDefault": 1
    }
  }
  ```

### 6. 修改地址
- **接口地址**: `PUT /user/addressBook`
- **请求头**:
  ```
  Content-Type: application/json
  token: {{user_token}}
  ```
- **请求体**:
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
    "detail": "建国门内大街18号A座",
    "label": "公司"
  }
  ```
- **响应示例**:
  ```json
  {
    "code": 1,
    "msg": "成功",
    "data": null
  }
  ```

### 7. 删除地址
- **接口地址**: `DELETE /user/addressBook`
- **请求头**:
  ```
  token: {{user_token}}
  ```
- **请求参数**: `id=1`
- **响应示例**:
  ```json
  {
    "code": 1,
    "msg": "成功",
    "data": null
  }
  ```

## 二、下单接口测试数据

### 1. 用户下单（选择收货地址）
- **接口地址**: `POST /user/order/submit`
- **请求头**:
  ```
  Content-Type: application/json
  token: {{user_token}}
  ```
- **请求体**:
  ```json
  {
    "addressBookId": 1,
    "payMethod": 1,
    "remark": "少放辣",
    "estimatedDeliveryTime": "2024-01-18 12:30:00",
    "deliveryStatus": 1,
    "tablewareNumber": 2,
    "tablewareStatus": 1,
    "packAmount": 2,
    "amount": 68.00
  }
  ```
- **响应示例**:
  ```json
  {
    "code": 1,
    "msg": "成功",
    "data": {
      "id": 1,
      "orderTime": "2024-01-17 10:30:00",
      "orderNumber": "1705467000000",
      "orderAmount": 68.00
    }
  }
  ```

### 2. 查询订单详情（包含收货地址）
- **接口地址**: `GET /user/order/orderDetail/{id}`
- **请求头**:
  ```
  token: {{user_token}}
  ```
- **路径参数**: `id=1`
- **响应示例**:
  ```json
  {
    "code": 1,
    "msg": "成功",
    "data": {
      "id": 1,
      "number": "1705467000000",
      "status": 1,
      "userId": 1,
      "addressBookId": 1,
      "orderTime": "2024-01-17 10:30:00",
      "payMethod": 1,
      "payStatus": 0,
      "amount": 68.00,
      "remark": "少放辣",
      "userName": "张三",
      "phone": "13800138001",
      "provinceName": "北京市",
      "cityName": "北京市",
      "districtName": "东城区",
      "address": "建国门内大街18号",
      "consignee": "张三",
      "packAmount": 2,
      "tablewareNumber": 2,
      "tablewareStatus": 1,
      "orderDetailList": [
        {
          "id": 1,
          "orderId": 1,
          "name": "宫保鸡丁",
          "image": "/dish/gongbao.jpg",
          "copies": 1,
          "amount": 38.00
        },
        {
          "id": 2,
          "orderId": 1,
          "name": "鱼香肉丝",
          "image": "/dish/yuxiang.jpg",
          "copies": 1,
          "amount": 28.00
        }
      ]
    }
  }
  ```

## 三、管理端接口测试数据

### 1. 订单搜索（查看用户收货地址）
- **接口地址**: `GET /admin/order/conditionSearch`
- **请求头**:
  ```
  token: {{admin_token}}
  ```
- **请求参数**:
  ```
  page=1
  pageSize=10
  status=1
  ```
- **响应示例**:
  ```json
  {
    "code": 1,
    "msg": "成功",
    "data": {
      "total": 3,
      "records": [
        {
          "id": 1,
          "number": "1705467000000",
          "status": 1,
          "userId": 1,
          "userName": "张三",
          "phone": "13800138001",
          "provinceName": "北京市",
          "cityName": "北京市",
          "districtName": "东城区",
          "address": "建国门内大街18号",
          "consignee": "张三",
          "orderTime": "2024-01-17 10:30:00",
          "amount": 68.00
        }
      ]
    }
  }
  ```

### 2. 查询订单详情（管理端）
- **接口地址**: `GET /admin/order/details/{id}`
- **请求头**:
  ```
  token: {{admin_token}}
  ```
- **路径参数**: `id=1`
- **响应示例**:
  ```json
  {
    "code": 1,
    "msg": "成功",
    "data": {
      "id": 1,
      "number": "1705467000000",
      "status": 1,
      "userId": 1,
      "addressBookId": 1,
      "orderTime": "2024-01-17 10:30:00",
      "payMethod": 1,
      "payStatus": 0,
      "amount": 68.00,
      "remark": "少放辣",
      "userName": "张三",
      "phone": "13800138001",
      "provinceName": "北京市",
      "cityName": "北京市",
      "districtName": "东城区",
      "address": "建国门内大街18号",
      "consignee": "张三",
      "packAmount": 2,
      "tablewareNumber": 2,
      "tablewareStatus": 1,
      "orderDetailList": [
        {
          "id": 1,
          "orderId": 1,
          "name": "宫保鸡丁",
          "image": "/dish/gongbao.jpg",
          "copies": 1,
          "amount": 38.00
        }
      ]
    }
  }
  ```

## 四、测试场景说明

### 场景1：新增收货地址并下单
1. 调用新增地址接口创建地址
2. 调用下单接口选择该地址
3. 调用查询订单详情接口确认地址信息正确

### 场景2：设置默认地址
1. 调用查询所有地址接口获取地址列表
2. 调用设置默认地址接口
3. 调用查询默认地址接口确认设置成功

### 场景3：管理端查看用户地址
1. 用户下单（选择地址）
2. 管理端调用订单搜索接口
3. 管理端调用订单详情接口查看完整地址信息

## 五、状态码说明
- `1`: 成功
- `0`: 失败
- `-1`: 未登录
- `1001`: 地址簿为空
- `1002`: 购物车为空
- `1003`: 订单不存在
- `1004`: 订单状态错误
