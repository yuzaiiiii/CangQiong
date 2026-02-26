package com.sky.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 菜品统计VO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DishStatisticsVO implements Serializable {

    private static final long serialVersionUID = 1L;

    // 菜品id
    private Long dishId;

    // 菜品名称
    private String dishName;

    // 菜品图片
    private String image;

    // 菜品分类名称
    private String categoryName;

    // 销售数量
    private Integer totalQuantity;

    // 销售金额
    private BigDecimal totalAmount;

    // 订单次数（该菜品被多少订单购买过）
    private Integer orderCount;
}
