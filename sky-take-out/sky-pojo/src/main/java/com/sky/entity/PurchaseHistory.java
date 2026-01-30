package com.sky.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 购买历史
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseHistory implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    // 用户ID
    private Long userId;

    // 订单ID
    private Long orderId;

    // 订单号
    private String orderNumber;

    // 订单总金额
    private BigDecimal totalAmount;

    // 下单时间
    private LocalDateTime orderTime;

    // 支付时间
    private LocalDateTime paymentTime;

    // 订单状态 1待付款 2待接单 3已接单 4派送中 5已完成 6已取消
    private Integer status;

    // 支付状态 0未支付 1已支付 2退款
    private Integer paymentStatus;

    // 支付方式 1微信 2支付宝
    private Integer paymentMethod;

    // 创建时间
    private LocalDateTime createTime;

    // 更新时间
    private LocalDateTime updateTime;
}