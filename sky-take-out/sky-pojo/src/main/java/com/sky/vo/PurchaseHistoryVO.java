package com.sky.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 购买历史VO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseHistoryVO implements Serializable {

    private static final long serialVersionUID = 1L;

    // 订单id
    private Long id;

    // 订单号
    private String number;

    // 订单状态 1待付款 2待接单 3已接单 4派送中 5已完成 6已取消
    private Integer status;

    // 订单状态描述
    private String statusDesc;

    // 下单时间
    private LocalDateTime orderTime;

    // 结账时间
    private LocalDateTime checkoutTime;

    // 实收金额
    private BigDecimal amount;

    // 订单明细
    private List<PurchaseHistoryItemVO> orderItems;
}
