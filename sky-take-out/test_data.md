# 用户注册接口测试数据

## 接口信息
- **接口地址**: POST /user/user/register
- **Content-Type**: application/json

## 测试场景

### 1. 正常注册（地址在商家配送范围内）
```json
{
  "code": "test_code_001",
  "phone": "13800138001",
  "name": "张三",
  "sex": "1",
  "provinceCode": "110000",
  "provinceName": "北京市",
  "cityCode": "110100",
  "cityName": "北京市",
  "districtCode": "110105",
  "districtName": "朝阳区",
  "detail": "建国路100号",
  "label": "家",
  "longitude": 116.456789,
  "latitude": 39.912345
}
```
**预期结果**: 注册成功，返回用户信息和token

### 2. 地址在商家配送范围内（距离约3公里）
```json
{
  "code": "test_code_002",
  "phone": "13800138002",
  "name": "李四",
  "sex": "0",
  "provinceCode": "110000",
  "provinceName": "北京市",
  "cityCode": "110100",
  "cityName": "北京市",
  "districtCode": "110105",
  "districtName": "朝阳区",
  "detail": "国贸中心",
  "label": "公司",
  "longitude": 116.458789,
  "latitude": 39.914345
}
```
**预期结果**: 注册成功，返回用户信息和token

### 3. 地址在商家配送范围内（距离约5公里，边界测试）
```json
{
  "code": "test_code_003",
  "phone": "13800138003",
  "name": "王五",
  "sex": "1",
  "provinceCode": "110000",
  "provinceName": "北京市",
  "cityCode": "110100",
  "cityName": "北京市",
  "districtCode": "110105",
  "districtName": "朝阳区",
  "detail": "三里屯",
  "label": "家",
  "longitude": 116.456789,
  "latitude": 39.950345
}
```
**预期结果**: 注册成功，返回用户信息和token

### 4. 地址超出商家配送范围（距离约6公里）
```json
{
  "code": "test_code_004",
  "phone": "13800138004",
  "name": "赵六",
  "sex": "1",
  "provinceCode": "110000",
  "provinceName": "北京市",
  "cityCode": "110100",
  "cityName": "北京市",
  "districtCode": "110108",
  "districtName": "海淀区",
  "detail": "颐和园",
  "label": "家",
  "longitude": 116.276789,
  "latitude": 39.992345
}
```
**预期结果**: 注册失败，提示"注册地址不在商家配送范围内（方圆5公里）"

### 5. 手机号已存在
```json
{
  "code": "test_code_005",
  "phone": "13800138001",
  "name": "钱七",
  "sex": "1",
  "provinceCode": "110000",
  "provinceName": "北京市",
  "cityCode": "110100",
  "cityName": "北京市",
  "districtCode": "110105",
  "districtName": "朝阳区",
  "detail": "建国路101号",
  "label": "家",
  "longitude": 116.456789,
  "latitude": 39.912345
}
```
**预期结果**: 注册失败，提示"该手机号已被注册"

### 6. 微信openid已存在
```json
{
  "code": "test_code_001",
  "phone": "13800138005",
  "name": "孙八",
  "sex": "1",
  "provinceCode": "110000",
  "provinceName": "北京市",
  "cityCode": "110100",
  "cityName": "北京市",
  "districtCode": "110105",
  "districtName": "朝阳区",
  "detail": "建国路102号",
  "label": "家",
  "longitude": 116.456789,
  "latitude": 39.912345
}
```
**预期结果**: 注册失败，提示"该微信账号已注册"

### 7. 缺少经纬度信息
```json
{
  "code": "test_code_006",
  "phone": "13800138006",
  "name": "周九",
  "sex": "1",
  "provinceCode": "110000",
  "provinceName": "北京市",
  "cityCode": "110100",
  "cityName": "北京市",
  "districtCode": "110105",
  "districtName": "朝阳区",
  "detail": "建国路103号",
  "label": "家"
}
```
**预期结果**: 注册失败，提示"地址坐标不能为空"

### 8. 上海浦东店附近注册
```json
{
  "code": "test_code_007",
  "phone": "13800138007",
  "name": "吴十",
  "sex": "0",
  "provinceCode": "310000",
  "provinceName": "上海市",
  "cityCode": "310100",
  "cityName": "上海市",
  "districtCode": "310115",
  "districtName": "浦东新区",
  "detail": "陆家嘴环路1001号",
  "label": "公司",
  "longitude": 121.506876,
  "latitude": 31.235567
}
```
**预期结果**: 注册成功，返回用户信息和token

### 9. 广州天河店附近注册
```json
{
  "code": "test_code_008",
  "phone": "13800138008",
  "name": "郑十一",
  "sex": "1",
  "provinceCode": "440000",
  "provinceName": "广东省",
  "cityCode": "440100",
  "cityName": "广州市",
  "districtCode": "440106",
  "districtName": "天河区",
  "detail": "天河路124号",
  "label": "家",
  "longitude": 113.346678,
  "latitude": 23.124456
}
```
**预期结果**: 注册成功，返回用户信息和token

### 10. 深圳南山店附近注册
```json
{
  "code": "test_code_009",
  "phone": "13800138009",
  "name": "王十二",
  "sex": "1",
  "provinceCode": "440000",
  "provinceName": "广东省",
  "cityCode": "440300",
  "cityName": "深圳市",
  "districtCode": "440305",
  "districtName": "南山区",
  "detail": "科技园南区1号",
  "label": "公司",
  "longitude": 113.946678,
  "latitude": 22.544210
}
```
**预期结果**: 注册成功，返回用户信息和token

## 成功响应示例
```json
{
  "code": 1,
  "msg": null,
  "data": {
    "id": 1,
    "openid": "o1234567890abcdef",
    "token": "eyJhbGciOiJIUzI1NiJ9.eyJ1c2VySWQiOjF9.xxx"
  }
}
```

## 失败响应示例
```json
{
  "code": 0,
  "msg": "注册地址不在商家配送范围内（方圆5公里）",
  "data": null
}
```

## 测试说明
1. 测试前请确保数据库已执行 `database_script.sql` 脚本
2. 测试时请根据实际微信小程序获取的code替换测试数据中的code字段
3. 经纬度计算使用Haversine公式，基于地球半径6371公里
4. 所有商家地址的status字段必须为1（启用状态）才会被用于距离计算
5. 注册成功后会自动创建一个默认地址（is_default=1）
