package com.sky.service;

import com.github.pagehelper.Page;
import com.sky.entity.DishStatistics;
import com.sky.result.PageResult;
import com.sky.vo.DishStatisticsVO;

public interface DishStatisticsService {

    PageResult pageQuery(int page, int pageSize);

    DishStatisticsVO getByDishId(Long dishId);

    void updateStatistics(Long dishId, Integer salesCount, java.math.BigDecimal amount);
}
