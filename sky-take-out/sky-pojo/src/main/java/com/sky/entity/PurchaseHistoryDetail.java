package com.sky.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 购买历史详情
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseHistoryDetail implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    // 购买历史ID
    private Long purchaseHistoryId;

    // 菜品ID
    private Long dishId;

    // 套餐ID
    private Long setmealId;

    // 名称
    private String name;

    // 图片
    private String image;

    // 数量
    private Integer quantity;

    // 金额
    private BigDecimal amount;

    // 口味
    private String flavor;

    // 创建时间
    private LocalDateTime createTime;
}