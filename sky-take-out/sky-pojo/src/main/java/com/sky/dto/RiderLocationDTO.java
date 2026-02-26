package com.sky.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 骑手位置更新DTO
 */
@Data
public class RiderLocationDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    //骑手id
    private Long riderId;

    //纬度
    private BigDecimal latitude;

    //经度
    private BigDecimal longitude;
}
