package com.sky.dto;

import lombok.Data;

import java.time.LocalDate;

/**
 * 菜品购买统计查询DTO
 */
@Data
public class DishPurchaseStatisticsDTO {

    //页码
    private int page;

    //每页记录数
    private int pageSize;

    //菜品名称（模糊查询）
    private String dishName;

    //开始日期
    private LocalDate beginDate;

    //结束日期
    private LocalDate endDate;

    //排序方式：1-按购买次数降序 2-按购买数量降序 3-按购买金额降序
    private Integer sortType;
}
