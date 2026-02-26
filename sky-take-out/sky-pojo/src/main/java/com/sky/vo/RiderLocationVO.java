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
public class RiderLocationVO implements Serializable {

    private Long riderId;

    private String riderName;

    private String riderPhone;

    private BigDecimal longitude;

    private BigDecimal latitude;

    private Long orderId;

    private Integer remainingTime;

    private BigDecimal distanceToUser;

    private LocalDateTime updateTime;
}
