package com.sky.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * C端用户注册DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserRegisterDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    // 微信登录code
    private String code;

    // 手机号
    private String phone;

    // 用户姓名
    private String name;

    // 地址详情
    private String address;

    // 经度
    private Double longitude;

    // 纬度
    private Double latitude;

    // 收货人
    private String consignee;

    // 性别
    private String sex;

    // 身份证号
    private String idNumber;

    // 头像
    private String avatar;
}
