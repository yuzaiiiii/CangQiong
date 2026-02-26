package com.sky.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 配送信息VO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryInfoVO implements Serializable {

    private static final long serialVersionUID = 1L;

    //是否超出配送范围
    private Boolean outOfRange;

    //配送距离(公里)
    private BigDecimal distance;

    //预计配送时间(分钟)
    private Integer estimatedTime;

    //配送费
    private BigDecimal deliveryFee;

    //提示信息
    private String message;
}
