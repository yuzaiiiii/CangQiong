package com.sky.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class DeliveryDistanceDTO implements Serializable {

    private Long addressBookId;

    private Double shopLatitude;

    private Double shopLongitude;
}
