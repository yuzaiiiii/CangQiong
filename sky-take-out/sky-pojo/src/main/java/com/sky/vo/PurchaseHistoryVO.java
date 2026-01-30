package com.sky.vo;

import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 购买历史VO
 */
@Data
public class PurchaseHistoryVO implements Serializable {

    // 主键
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

    // 购买历史详情列表
    private List<PurchaseHistoryDetailVO> purchaseHistoryDetails;
}