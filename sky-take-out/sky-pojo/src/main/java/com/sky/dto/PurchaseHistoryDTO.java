package com.sky.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 购买历史查询DTO
 */
@Data
public class PurchaseHistoryDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    // 页码
    private int page = 1;

    // 每页记录数
    private int pageSize = 10;

    // 订单状态 1待付款 2待接单 3已接单 4派送中 5已完成 6已取消
    private Integer status;

    // 开始时间
    private LocalDateTime beginTime;

    // 结束时间
    private LocalDateTime endTime;
}
