package com.sky.dto;

import lombok.Data;
import java.io.Serializable;

@Data
public class AddressBookPageQueryDTO implements Serializable {

    private int page;
    private int pageSize;
    
    //用户id
    private Long userId;
    
    //收货人
    private String consignee;
    
    //手机号
    private String phone;
    
    //是否默认
    private Integer isDefault;
}