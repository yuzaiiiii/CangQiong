package com.sky.mapper;

import com.sky.entity.DishSales;
import com.sky.vo.DishSalesVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DishSalesMapper {

    List<DishSalesVO> getSalesStatistics();

    DishSales getByDishId(@Param("dishId") Long dishId);

    void update(DishSales dishSales);

    void insert(DishSales dishSales);

    List<DishSalesVO> getTopSales(@Param("top") Integer top);
}
