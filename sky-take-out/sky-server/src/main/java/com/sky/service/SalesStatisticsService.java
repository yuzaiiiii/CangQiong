package com.sky.service;

import com.sky.dto.SalesStatisticsQueryDTO;
import com.sky.entity.DishSalesStatistics;
import com.sky.entity.SetmealSalesStatistics;
import com.sky.result.PageResult;

import java.util.List;

public interface SalesStatisticsService {

    /**
     * 分页查询菜品销售统计
     * @param salesStatisticsQueryDTO
     * @return
     */
    PageResult pageQueryDishSales(SalesStatisticsQueryDTO salesStatisticsQueryDTO);

    /**
     * 分页查询套餐销售统计
     * @param salesStatisticsQueryDTO
     * @return
     */
    PageResult pageQuerySetmealSales(SalesStatisticsQueryDTO salesStatisticsQueryDTO);

    /**
     * 获取销售数量前N的菜品
     * @param limit
     * @return
     */
    List<DishSalesStatistics> getTopDishByQuantity(Integer limit);

    /**
     * 获取销售金额前N的菜品
     * @param limit
     * @return
     */
    List<DishSalesStatistics> getTopDishByAmount(Integer limit);

    /**
     * 获取销售数量前N的套餐
     * @param limit
     * @return
     */
    List<SetmealSalesStatistics> getTopSetmealByQuantity(Integer limit);

    /**
     * 获取销售金额前N的套餐
     * @param limit
     * @return
     */
    List<SetmealSalesStatistics> getTopSetmealByAmount(Integer limit);

    /**
     * 更新菜品销售统计
     * @param orderId
     */
    void updateDishSalesStatistics(Long orderId);

    /**
     * 更新套餐销售统计
     * @param orderId
     */
    void updateSetmealSalesStatistics(Long orderId);
}