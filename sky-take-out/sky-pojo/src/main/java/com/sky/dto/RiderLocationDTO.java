package com.sky.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class RiderLocationDTO implements Serializable {

    private Long riderId;

    private Double latitude;

    private Double longitude;

    private String address;
}
