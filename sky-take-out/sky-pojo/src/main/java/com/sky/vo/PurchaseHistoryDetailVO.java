package com.sky.vo;

import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 购买历史详情VO
 */
@Data
public class PurchaseHistoryDetailVO implements Serializable {

    // 主键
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
}