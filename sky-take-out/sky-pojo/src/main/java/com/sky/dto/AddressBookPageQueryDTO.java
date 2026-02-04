package com.sky.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class AddressBookPageQueryDTO implements Serializable {

    //用户id
    private Long userId;

    //收货人
    private String consignee;

    //手机号
    private String phone;

    //页码
    private int page;

    //每页显示记录数
    private int pageSize;
}
