package com.sky.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DishStatisticsVO implements Serializable {

    private Long id;

    private Long dishId;

    private String dishName;

    private Long categoryId;

    private String categoryName;

    private Integer totalSales;

    private BigDecimal totalAmount;

    private Integer orderCount;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
