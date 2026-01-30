package com.sky.mapper;

import com.sky.entity.DishSalesStatistics;
import com.sky.dto.SalesStatisticsQueryDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DishSalesStatisticsMapper {

    /**
     * 插入或更新菜品销售统计
     * @param dishSalesStatistics
     */
    void insertOrUpdate(DishSalesStatistics dishSalesStatistics);

    /**
     * 分页查询菜品销售统计
     * @param salesStatisticsQueryDTO
     * @return
     */
    List<DishSalesStatistics> pageQuery(SalesStatisticsQueryDTO salesStatisticsQueryDTO);

    /**
     * 根据菜品ID查询销售统计
     * @param dishId
     * @return
     */
    @Select("SELECT * FROM dish_sales_statistics WHERE dish_id = #{dishId}")
    DishSalesStatistics getByDishId(Long dishId);

    /**
     * 查询销售数量前N的菜品
     * @param limit
     * @return
     */
    List<DishSalesStatistics> getTopByQuantity(Integer limit);

    /**
     * 查询销售金额前N的菜品
     * @param limit
     * @return
     */
    List<DishSalesStatistics> getTopByAmount(Integer limit);
}