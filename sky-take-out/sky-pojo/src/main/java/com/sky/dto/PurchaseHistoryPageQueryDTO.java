package com.sky.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class PurchaseHistoryPageQueryDTO implements Serializable {

    private int page;

    private int pageSize;

    private Long userId;

    private Long dishId;

    private Long setmealId;

    private LocalDateTime beginTime;

    private LocalDateTime endTime;
}
