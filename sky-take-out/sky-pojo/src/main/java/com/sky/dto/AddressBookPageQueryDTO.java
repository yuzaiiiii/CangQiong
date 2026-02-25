package com.sky.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class AddressBookPageQueryDTO implements Serializable {

    private int page;

    private int pageSize;

    private Long userId;

    private String phone;

    private String consignee;

}
