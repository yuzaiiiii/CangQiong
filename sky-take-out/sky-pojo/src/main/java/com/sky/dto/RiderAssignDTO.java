package com.sky.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 骑手分配订单DTO
 */
@Data
public class RiderAssignDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    //订单id
    private Long orderId;

    //骑手id
    private Long riderId;

    //商家纬度
    private BigDecimal merchantLat;

    //商家经度
    private BigDecimal merchantLng;

    //用户纬度
    private BigDecimal userLat;

    //用户经度
    private BigDecimal userLng;
}
