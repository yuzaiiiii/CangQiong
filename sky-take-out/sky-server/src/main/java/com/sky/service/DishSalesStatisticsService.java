package com.sky.service;

import com.sky.dto.DishSalesStatisticsPageQueryDTO;
import com.sky.entity.DishSalesStatistics;
import com.sky.result.PageResult;
import com.sky.vo.DishSalesStatisticsVO;

import java.math.BigDecimal;
import java.util.List;

public interface DishSalesStatisticsService {

    void initStatistics(DishSalesStatistics dishSalesStatistics);

    void updateSales(Long dishId, Long setmealId, String name, String image, Integer quantity, BigDecimal amount);

    PageResult pageQuery(DishSalesStatisticsPageQueryDTO dto);

    List<DishSalesStatisticsVO> getTopSales(Integer limit);

    DishSalesStatistics getByDishId(Long dishId);

    DishSalesStatistics getBySetmealId(Long setmealId);
}
