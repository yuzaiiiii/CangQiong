package com.sky.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseHistoryVO implements Serializable {

    private Long id;

    private Long userId;

    private Long orderId;

    private String orderNumber;

    private LocalDateTime orderTime;

    private BigDecimal amount;

    private Integer status;

    private LocalDateTime createTime;

    private String statusName;

    private List<String> dishNames;
}
