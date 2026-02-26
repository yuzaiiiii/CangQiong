package com.sky.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class RiderAssignDTO implements Serializable {

    private Long orderId;

    private Long riderId;
}
