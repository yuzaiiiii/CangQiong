package com.sky.dto;

import lombok.Data;
import java.io.Serializable;
import java.util.Map;

@Data
public class ShoppingCartDTO implements Serializable {

    private Long dishId;
    private Long setmealId;
    private String dishFlavor;

    //口味详情（Map格式，如：{"辣度":"微辣","甜度":"少糖"}）
    private Map<String, String> flavorDetails;

    //数量（添加购物车时指定数量）
    private Integer number;

    //备注
    private String remark;

}
