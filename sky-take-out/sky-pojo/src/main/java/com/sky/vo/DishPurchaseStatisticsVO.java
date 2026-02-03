package com.sky.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 菜品购买统计VO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DishPurchaseStatisticsVO implements Serializable {

    private static final long serialVersionUID = 1L;

    //菜品ID
    private Long dishId;

    //套餐ID
    private Long setmealId;

    //类型 1-菜品 2-套餐
    private Integer type;

    //菜品/套餐名称
    private String dishName;

    //菜品/套餐图片
    private String dishImage;

    //购买次数（有多少个订单包含此菜品）
    private Integer purchaseCount;

    //总购买数量
    private Integer totalQuantity;

    //总购买金额
    private BigDecimal totalAmount;
}
