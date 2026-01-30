package com.sky.dto;

import lombok.Data;
import java.io.Serializable;

@Data
public class AddressBookPageQueryDTO implements Serializable {

    private int page;

    private int pageSize;

    private Long userId;

    private String consignee;

    private String phone;

    private String provinceName;

    private String cityName;

    private String districtName;

}
