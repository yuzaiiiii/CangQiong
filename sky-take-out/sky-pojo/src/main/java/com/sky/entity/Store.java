package com.sky.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Store implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    //商家名称
    private String name;

    //商家电话
    private String phone;

    //经度
    private BigDecimal longitude;

    //纬度
    private BigDecimal latitude;

    //商家地址
    private String address;

    //商家状态 0 营业 1 休息
    private Integer status;

    //创建时间
    private LocalDateTime createTime;

    //更新时间
    private LocalDateTime updateTime;

    //创建人
    private Long createUser;

    //更新人
    private Long updateUser;
}
