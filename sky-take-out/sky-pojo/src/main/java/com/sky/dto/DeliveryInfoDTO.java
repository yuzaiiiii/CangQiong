package com.sky.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class DeliveryInfoDTO implements Serializable {

    private BigDecimal shopLongitude;

    private BigDecimal shopLatitude;

    private BigDecimal userLongitude;

    private BigDecimal userLatitude;
}
