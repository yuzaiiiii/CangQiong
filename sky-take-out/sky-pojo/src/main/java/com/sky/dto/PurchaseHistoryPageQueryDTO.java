package com.sky.dto;

import lombok.Data;

import java.time.LocalDate;

/**
 * 购买历史分页查询DTO
 */
@Data
public class PurchaseHistoryPageQueryDTO {

    //页码
    private int page;

    //每页记录数
    private int pageSize;

    //用户ID（后台查询时传入）
    private Long userId;

    //菜品名称（模糊查询）
    private String dishName;

    //开始日期
    private LocalDate beginDate;

    //结束日期
    private LocalDate endDate;
}
