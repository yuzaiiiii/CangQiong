package com.sky.vo;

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
public class PurchaseHistoryVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long userId;

    private Long orderId;

    private Long dishId;

    private Long setmealId;

    private String dishName;

    private String dishImage;

    private Integer quantity;

    private BigDecimal amount;

    private LocalDateTime purchaseTime;

    private String orderNumber;

    private Integer orderStatus;
}
