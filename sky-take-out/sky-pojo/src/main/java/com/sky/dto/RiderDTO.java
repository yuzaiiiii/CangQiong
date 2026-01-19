package com.sky.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class RiderDTO implements Serializable {

    private Long id;

    private String username;

    private String password;

    private String name;

    private String phone;

    private String sex;

    private String idNumber;

    private String vehicleType;

    private String vehicleNumber;

    private Integer status;
}
