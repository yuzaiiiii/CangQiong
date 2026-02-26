package com.sky.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 菜品统计查询DTO
 */
@Data
public class DishStatisticsDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    // 页码
    private int page = 1;

    // 每页记录数
    private int pageSize = 10;

    // 菜品名称
    private String name;

    // 菜品分类id
    private Long categoryId;

    // 开始时间
    private LocalDateTime beginTime;

    // 结束时间
    private LocalDateTime endTime;
}
