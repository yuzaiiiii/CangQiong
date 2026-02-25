package com.sky.service;

import com.sky.vo.DishSalesVO;

import java.util.List;

public interface DishSalesService {

    List<DishSalesVO> getSalesStatistics();

    List<DishSalesVO> getTopSales(Integer top);
}
