package com.sky.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单配送信息VO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderDeliveryVO implements Serializable {

    private static final long serialVersionUID = 1L;

    //订单id
    private Long orderId;

    //订单状态
    private Integer orderStatus;

    //骑手信息
    private RiderLocationVO riderInfo;

    //骑手实时位置
    private RiderLocationVO riderLocation;

    //剩余配送距离(公里)
    private BigDecimal remainingDistance;

    //剩余配送时间(分钟)
    private Integer remainingTime;

    //配送进度 1已接单 2已取餐 3配送中 4即将到达
    private Integer deliveryProgress;

    //预计送达时间
    private LocalDateTime estimatedArrivalTime;

    //商家地址
    private String merchantAddress;

    //用户地址
    private String userAddress;
}
