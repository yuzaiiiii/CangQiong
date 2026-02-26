package com.sky.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 购买历史明细项VO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseHistoryItemVO implements Serializable {

    private static final long serialVersionUID = 1L;

    // 明细id
    private Long id;

    // 菜品/套餐名称
    private String name;

    // 菜品id
    private Long dishId;

    // 套餐id
    private Long setmealId;

    // 口味
    private String dishFlavor;

    // 数量
    private Integer number;

    // 金额
    private BigDecimal amount;

    // 图片
    private String image;
}
