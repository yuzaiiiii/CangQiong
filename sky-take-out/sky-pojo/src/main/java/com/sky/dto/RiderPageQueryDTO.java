package com.sky.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class RiderPageQueryDTO implements Serializable {

    private String phone;

    private String name;

    private Integer status;

    private int page;

    private int pageSize;
}