package com.sky.service.impl;

import com.sky.mapper.DishSalesMapper;
import com.sky.service.DishSalesService;
import com.sky.vo.DishSalesVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class DishSalesServiceImpl implements DishSalesService {

    @Autowired
    private DishSalesMapper dishSalesMapper;

    @Override
    public List<DishSalesVO> getSalesStatistics() {
        return dishSalesMapper.getSalesStatistics();
    }

    @Override
    public List<DishSalesVO> getTopSales(Integer top) {
        if (top == null || top <= 0) {
            top = 10;
        }
        return dishSalesMapper.getTopSales(top);
    }
}
