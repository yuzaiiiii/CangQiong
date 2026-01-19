package com.sky.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RiderLoginVO implements Serializable {

    private Long id;

    private String userName;

    private String name;

    private String phone;

    private String sex;

    private String idNumber;

    private String vehicleType;

    private String vehicleNumber;

    private Integer status;

    private Integer orderCount;

    private Integer completedOrders;

    private String token;
}
