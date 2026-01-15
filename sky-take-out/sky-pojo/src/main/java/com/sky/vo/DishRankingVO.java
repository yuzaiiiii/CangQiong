package com.sky.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DishRankingVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long dishId;

    private String dishName;

    private String dishImage;

    private BigDecimal price;

    private Integer totalPurchases;

    private BigDecimal totalSales;
}
