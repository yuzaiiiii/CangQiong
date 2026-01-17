# 外卖小程序用户注册登录接口测试数据

## 1. 用户注册接口

### 接口信息
- **接口地址**: `POST /user/user/register`
- **Content-Type**: `application/json`

### 1.1 正常注册（地址在范围内）

**请求数据：**
```json
{
  "name": "张三",
  "phone": "13900139001",
  "sex": "1",
  "idNumber": "110101199001011234",
  "avatar": "https://example.com/avatar.jpg",
  "longitude": 116.4075,
  "latitude": 39.9043,
  "consignee": "张三",
  "consigneePhone": "13900139001",
  "provinceCode": "110000",
  "provinceName": "北京市",
  "cityCode": "110100",
  "cityName": "北京市",
  "districtCode": "110101",
  "districtName": "东城区",
  "detail": "王府井大街1号院1号楼1单元101",
  "label": "家"
}
```

**预期响应：**
```json
{
  "code": 1,
  "msg": "成功",
  "data": {
    "id": 1,
    "name": "张三",
    "phone": "13900139001",
    "token": "eyJhbGciOiJIUzI1NiJ9.xxx"
  }
}
```

**说明：** 此用户地址距离商家（116.4074, 39.9042）约0.12公里，在5公里范围内。

### 1.2 手机号已注册

**请求数据：**
```json
{
  "name": "李四",
  "phone": "13900139001",
  "sex": "0",
  "idNumber": "110101199001011235",
  "avatar": "https://example.com/avatar2.jpg",
  "longitude": 116.4076,
  "latitude": 39.9044,
  "consignee": "李四",
  "consigneePhone": "13900139001",
  "provinceCode": "110000",
  "provinceName": "北京市",
  "cityCode": "110100",
  "cityName": "北京市",
  "districtCode": "110102",
  "districtName": "西城区",
  "detail": "西单北大街1号院1号楼1单元101",
  "label": "家"
}
```

**预期响应：**
```json
{
  "code": 0,
  "msg": "该手机号已被注册",
  "data": null
}
```

### 1.3 地址不在配送范围内

**请求数据：**
```json
{
  "name": "王五",
  "phone": "13900139002",
  "sex": "1",
  "idNumber": "110101199001011236",
  "avatar": "https://example.com/avatar3.jpg",
  "longitude": 117.2000,
  "latitude": 39.1300,
  "consignee": "王五",
  "consigneePhone": "13900139002",
  "provinceCode": "120000",
  "provinceName": "天津市",
  "cityCode": "120100",
  "cityName": "天津市",
  "districtCode": "120101",
  "districtName": "和平区",
  "detail": "南京路100号",
  "label": "公司"
}
```

**预期响应：**
```json
{
  "code": 0,
  "msg": "您的地址不在配送范围内，请更换地址后再注册",
  "data": null
}
```

**说明：** 天津距离北京约120公里，超过5公里配送范围。

### 1.4 手机号为空

**请求数据：**
```json
{
  "name": "赵六",
  "phone": "",
  "sex": "1",
  "idNumber": "110101199001011237",
  "avatar": "https://example.com/avatar4.jpg",
  "longitude": 116.4077,
  "latitude": 39.9045,
  "consignee": "赵六",
  "consigneePhone": "13900139003",
  "provinceCode": "110000",
  "provinceName": "北京市",
  "cityCode": "110100",
  "cityName": "北京市",
  "districtCode": "110105",
  "districtName": "朝阳区",
  "detail": "建国路88号",
  "label": "家"
}
```

**预期响应：**
```json
{
  "code": 0,
  "msg": "手机号不能为空",
  "data": null
}
```

### 1.5 缺少必填字段

**请求数据：**
```json
{
  "name": "孙七",
  "phone": "13900139004",
  "longitude": 116.4078,
  "latitude": 39.9046
}
```

**预期响应：**
```json
{
  "code": 0,
  "msg": "缺少收货人信息",
  "data": null
}
```

**说明：** 根据后端校验规则，可能返回不同的错误信息。

## 2. 用户登录接口（微信登录）

### 接口信息
- **接口地址**: `POST /user/user/login`
- **Content-Type**: `application/json`

### 2.1 正常登录

**请求数据：**
```json
{
  "code": "003123456789ABCDEFGHIJKLMNOPQRSTUVWXY"
}
```

**预期响应：**
```json
{
  "code": 1,
  "msg": "成功",
  "data": {
    "id": 1,
    "openid": "oZxxx1234567890abcdefghijklmnopqrstuvw",
    "token": "eyJhbGciOiJIUzI1NiJ9.xxx"
  }
}
```

### 2.2 无效的code

**请求数据：**
```json
{
  "code": "invalid_code"
}
```

**预期响应：**
```json
{
  "code": 0,
  "msg": "登录失败",
  "data": null
}
```

## 3. 商家位置参考

### 商家1：美食天地总店
- **经度**: 116.4074
- **纬度**: 39.9042
- **地址**: 北京市东城区王府井大街1号

### 商家2：美食天地分店
- **经度**: 116.4174
- **纬度**: 39.9142
- **地址**: 北京市朝阳区建国路88号

### 5公里范围测试点

#### 范围内（约2.5公里）
- **经度**: 116.4274
- **纬度**: 39.9242
- **距离总店**: 约2.5公里

#### 边界（约5公里）
- **经度**: 116.4574
- **纬度**: 39.9542
- **距离总店**: 约5.0公里

#### 范围外（约8公里）
- **经度**: 116.5074
- **纬度**: 39.9842
- **距离总店**: 约8.0公里

## 4. 测试用例汇总

| 用例ID | 测试场景 | 手机号 | 预期结果 |
|--------|----------|--------|----------|
| TC001 | 正常注册（在范围内） | 13900139001 | 注册成功，返回token |
| TC002 | 手机号已注册 | 13900139001 | 注册失败，提示已注册 |
| TC003 | 地址不在范围内 | 13900139002 | 注册失败，提示超出范围 |
| TC004 | 手机号为空 | 空 | 注册失败，提示手机号不能为空 |
| TC005 | 缺少必填字段 | 13900139004 | 注册失败，提示缺少字段 |
| TC006 | 微信正常登录 | - | 登录成功，返回token |
| TC007 | 微信登录失败 | - | 登录失败，提示登录失败 |

## 5. 注意事项

1. **经纬度精度**: 建议使用至少6位小数的经纬度数据
2. **距离计算**: 使用Haversine公式计算球面距离
3. **配送范围**: 系统设置的最大配送距离为5公里
4. **多商家支持**: 系统会检查用户地址是否在任意一个营业中商家的5公里范围内
5. **默认地址**: 注册成功后自动创建一个默认地址（is_default=1）
6. **事务处理**: 用户注册和地址创建在同一个事务中，要么都成功，要么都失败
