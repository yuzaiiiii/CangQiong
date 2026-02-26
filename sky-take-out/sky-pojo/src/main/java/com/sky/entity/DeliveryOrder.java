package com.sky.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 配送订单关联表
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long orderId;

    private Long riderId;

    private Integer status;

    private BigDecimal deliveryDistance;

    private Integer estimatedTime;

    private LocalDateTime assignTime;

    private LocalDateTime pickupTime;

    private LocalDateTime completeTime;

    private LocalDateTime createTime;
}
