package com.sky.dto;

import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 销售统计查询DTO
 */
@Data
public class SalesStatisticsQueryDTO implements Serializable {

    // 开始时间
    private LocalDateTime beginTime;

    // 结束时间
    private LocalDateTime endTime;

    // 统计类型 1菜品 2套餐
    private Integer type;

    // 排序字段 quantity数量 amount金额 orderCount订单数
    private String sortBy = "quantity";

    // 排序方式 asc升序 desc降序
    private String sortOrder = "desc";

    // 页码
    private int page = 1;

    // 每页记录数
    private int pageSize = 10;
}