package com.sky.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 菜品销售统计
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DishSalesStatistics implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    // 菜品ID
    private Long dishId;

    // 菜品名称
    private String dishName;

    // 菜品图片
    private String dishImage;

    // 总销售数量
    private Integer totalQuantity;

    // 总销售金额
    private BigDecimal totalAmount;

    // 订单数量
    private Integer orderCount;

    // 最后下单时间
    private LocalDateTime lastOrderTime;

    // 创建时间
    private LocalDateTime createTime;

    // 更新时间
    private LocalDateTime updateTime;
}