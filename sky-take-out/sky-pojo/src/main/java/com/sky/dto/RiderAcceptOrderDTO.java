package com.sky.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class RiderAcceptOrderDTO implements Serializable {

    private Long riderId;

    private Long orderId;
}
