package com.sky.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class RiderLocationDTO implements Serializable {

    private Long riderId;

    private Long orderId;

    private BigDecimal longitude;

    private BigDecimal latitude;
}
