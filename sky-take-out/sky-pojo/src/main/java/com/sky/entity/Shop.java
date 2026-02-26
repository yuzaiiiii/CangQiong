package com.sky.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 商家店铺信息
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Shop implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    //店铺名称
    private String name;

    //店铺地址
    private String address;

    //纬度
    private BigDecimal latitude;

    //经度
    private BigDecimal longitude;

    //联系电话
    private String phone;

    //营业时间
    private String businessHours;

    //店铺状态 0休息中 1营业中
    private Integer status;

    //配送范围(公里)
    private BigDecimal deliveryRange;
}
