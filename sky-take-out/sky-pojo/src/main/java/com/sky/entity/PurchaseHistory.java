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

    //用户ID
    private Long userId;

    //菜品ID
    private Long dishId;

    //套餐ID
    private Long setmealId;

    //订单ID
    private Long orderId;

    //菜品/套餐名称
    private String dishName;

    //菜品/套餐图片
    private String dishImage;

    //口味
    private String dishFlavor;

    //购买数量
    private Integer quantity;

    //单价
    private BigDecimal unitPrice;

    //总价
    private BigDecimal totalAmount;

    //购买时间
    private LocalDateTime purchaseTime;

    //创建时间
    private LocalDateTime createTime;
}
