package com.sky.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * 地址簿分页查询DTO
 */
@Data
public class AddressBookPageQueryDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    //页码
    private int page;

    //每页显示记录数
    private int pageSize;

    //用户id
    private Long userId;

    //收货人
    private String consignee;

    //手机号
    private String phone;

    //是否默认 0否 1是
    private Integer isDefault;
}
