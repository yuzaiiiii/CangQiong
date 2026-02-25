package com.sky.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class DishSalesStatisticsPageQueryDTO implements Serializable {

    private int page;

    private int pageSize;

    private String name;

    private LocalDateTime beginTime;

    private LocalDateTime endTime;
}
