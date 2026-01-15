package com.sky.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DishStatistics implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long dishId;

    private String dishName;

    private Long categoryId;

    private Integer totalSales;

    private BigDecimal totalAmount;

    private Integer orderCount;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
