package com.sky.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderWithRiderVO implements Serializable {

    private Long id;

    private String number;

    private Integer status;

    private Integer payStatus;

    private String consignee;

    private String phone;

    private String address;

    private BigDecimal amount;

    private LocalDateTime orderTime;

    private LocalDateTime checkoutTime;

    private LocalDateTime estimatedDeliveryTime;

    private LocalDateTime deliveryTime;

    private Integer packAmount;

    private String remark;

    private List<OrderDetail> orderDetailList;

    private RiderVO rider;
}
