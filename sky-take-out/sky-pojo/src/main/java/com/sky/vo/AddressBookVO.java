package com.sky.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressBookVO implements Serializable {

    private Long id;

    //用户id
    private Long userId;

    //用户姓名
    private String userName;

    //收货人
    private String consignee;

    //手机号
    private String phone;

    //性别 0 女 1 男
    private String sex;

    //省级名称
    private String provinceName;

    //市级名称
    private String cityName;

    //区级名称
    private String districtName;

    //详细地址
    private String detail;

    //完整地址
    private String fullAddress;

    //标签
    private String label;

    //是否默认 0否 1是
    private Integer isDefault;

    //创建时间
    private LocalDateTime createTime;
}
