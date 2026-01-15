package com.sky.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 用户购买历史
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

    // 菜品ID
    private Long dishId;

    // 菜品名称
    private String dishName;

    // 菜品口味
    private String dishFlavor;

    // 购买数量
    private Integer number;

    // 购买金额
    private BigDecimal amount;

    // 菜品图片
    private String image;

    // 关联订单ID
    private Long orderId;

    // 订单号
    private String orderNumber;

    // 购买时间
    private LocalDateTime purchaseTime;

    // 创建时间
    private LocalDateTime createTime;

    // 更新时间
    private LocalDateTime updateTime;
}