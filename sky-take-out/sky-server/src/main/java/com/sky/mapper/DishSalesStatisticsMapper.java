package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.dto.DishSalesStatisticsPageQueryDTO;
import com.sky.entity.DishSalesStatistics;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface DishSalesStatisticsMapper {

    void insert(DishSalesStatistics dishSalesStatistics);

    Page<DishSalesStatistics> pageQuery(DishSalesStatisticsPageQueryDTO dto);

    @Select("select * from dish_sales_statistics where dish_id = #{dishId}")
    DishSalesStatistics getByDishId(Long dishId);

    @Select("select * from dish_sales_statistics where setmeal_id = #{setmealId}")
    DishSalesStatistics getBySetmealId(Long setmealId);

    void update(DishSalesStatistics dishSalesStatistics);

    @Update("update dish_sales_statistics set total_sales = total_sales + #{quantity}, total_amount = total_amount + #{amount} where dish_id = #{dishId}")
    void updateSalesByDishId(@Param("dishId") Long dishId, @Param("quantity") Integer quantity, @Param("amount") java.math.BigDecimal amount);

    @Update("update dish_sales_statistics set total_sales = total_sales + #{quantity}, total_amount = total_amount + #{amount} where setmeal_id = #{setmealId}")
    void updateSalesBySetmealId(@Param("setmealId") Long setmealId, @Param("quantity") Integer quantity, @Param("amount") java.math.BigDecimal amount);

    List<DishSalesStatistics> getTopSales(@Param("limit") Integer limit);
}
