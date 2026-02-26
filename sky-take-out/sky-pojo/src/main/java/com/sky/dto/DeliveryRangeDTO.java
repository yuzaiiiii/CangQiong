package com.sky.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 配送范围检查DTO
 */
@Data
public class DeliveryRangeDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    //用户地址纬度
    private BigDecimal userLat;

    //用户地址经度
    private BigDecimal userLng;

    //商家纬度
    private BigDecimal merchantLat;

    //商家经度
    private BigDecimal merchantLng;
}
