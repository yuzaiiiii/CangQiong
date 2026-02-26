package com.sky.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 骑手订单关联表
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RiderOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    //骑手id
    private Long riderId;

    //订单id
    private Long orderId;

    //商家纬度
    private BigDecimal merchantLat;

    //商家经度
    private BigDecimal merchantLng;

    //用户纬度
    private BigDecimal userLat;

    //用户经度
    private BigDecimal userLng;

    //配送距离(公里)
    private BigDecimal deliveryDistance;

    //预计配送时间(分钟)
    private Integer estimatedTime;

    //接单时间
    private LocalDateTime acceptTime;

    //取餐时间
    private LocalDateTime pickupTime;

    //送达时间
    private LocalDateTime deliveryTime;

    //创建时间
    private LocalDateTime createTime;

    //更新时间
    private LocalDateTime updateTime;
}
