package com.sky.dto;

import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 购买历史分页查询DTO
 */
@Data
public class PurchaseHistoryPageQueryDTO implements Serializable {

    // 用户ID
    private Long userId;

    // 订单号
    private String orderNumber;

    // 开始时间
    private LocalDateTime beginTime;

    // 结束时间
    private LocalDateTime endTime;

    // 订单状态 1待付款 2待接单 3已接单 4派送中 5已完成 6已取消
    private Integer status;

    // 支付状态 0未支付 1已支付 2退款
    private Integer paymentStatus;

    // 页码
    private int page = 1;

    // 每页记录数
    private int pageSize = 10;
}