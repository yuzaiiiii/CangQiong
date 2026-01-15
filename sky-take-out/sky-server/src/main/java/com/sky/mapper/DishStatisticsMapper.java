package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.entity.DishStatistics;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DishStatisticsMapper {

    Page<DishStatistics> pageQuery(int page, int pageSize);

    DishStatistics getByDishId(Long dishId);

    void insert(DishStatistics dishStatistics);

    void update(DishStatistics dishStatistics);

    void updateStatistics(Long dishId, Integer salesCount, java.math.BigDecimal amount);
}
