package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.dto.DishSalesStatisticsPageQueryDTO;
import com.sky.entity.DishSalesStatistics;
import com.sky.mapper.DishSalesStatisticsMapper;
import com.sky.result.PageResult;
import com.sky.service.DishSalesStatisticsService;
import com.sky.vo.DishSalesStatisticsVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class DishSalesStatisticsServiceImpl implements DishSalesStatisticsService {

    @Autowired
    private DishSalesStatisticsMapper dishSalesStatisticsMapper;

    @Override
    public void initStatistics(DishSalesStatistics dishSalesStatistics) {
        dishSalesStatistics.setTotalSales(0);
        dishSalesStatistics.setTotalAmount(BigDecimal.ZERO);
        dishSalesStatistics.setCreateTime(LocalDateTime.now());
        dishSalesStatistics.setUpdateTime(LocalDateTime.now());
        dishSalesStatisticsMapper.insert(dishSalesStatistics);
    }

    @Override
    @Transactional
    public void updateSales(Long dishId, Long setmealId, String name, String image, Integer quantity, BigDecimal amount) {
        DishSalesStatistics statistics = null;
        if (dishId != null) {
            statistics = dishSalesStatisticsMapper.getByDishId(dishId);
            if (statistics == null) {
                statistics = DishSalesStatistics.builder()
                        .dishId(dishId)
                        .name(name)
                        .image(image)
                        .totalSales(quantity)
                        .totalAmount(amount)
                        .createTime(LocalDateTime.now())
                        .updateTime(LocalDateTime.now())
                        .build();
                dishSalesStatisticsMapper.insert(statistics);
            } else {
                dishSalesStatisticsMapper.updateSalesByDishId(dishId, quantity, amount);
            }
        } else if (setmealId != null) {
            statistics = dishSalesStatisticsMapper.getBySetmealId(setmealId);
            if (statistics == null) {
                statistics = DishSalesStatistics.builder()
                        .setmealId(setmealId)
                        .name(name)
                        .image(image)
                        .totalSales(quantity)
                        .totalAmount(amount)
                        .createTime(LocalDateTime.now())
                        .updateTime(LocalDateTime.now())
                        .build();
                dishSalesStatisticsMapper.insert(statistics);
            } else {
                dishSalesStatisticsMapper.updateSalesBySetmealId(setmealId, quantity, amount);
            }
        }
    }

    @Override
    public PageResult pageQuery(DishSalesStatisticsPageQueryDTO dto) {
        PageHelper.startPage(dto.getPage(), dto.getPageSize());
        Page<DishSalesStatistics> page = dishSalesStatisticsMapper.pageQuery(dto);
        List<DishSalesStatisticsVO> voList = new ArrayList<>();
        for (DishSalesStatistics dss : page) {
            DishSalesStatisticsVO vo = new DishSalesStatisticsVO();
            BeanUtils.copyProperties(dss, vo);
            voList.add(vo);
        }
        return new PageResult(page.getTotal(), voList);
    }

    @Override
    public List<DishSalesStatisticsVO> getTopSales(Integer limit) {
        if (limit == null || limit <= 0) {
            limit = 10;
        }
        List<DishSalesStatistics> list = dishSalesStatisticsMapper.getTopSales(limit);
        List<DishSalesStatisticsVO> voList = new ArrayList<>();
        for (DishSalesStatistics dss : list) {
            DishSalesStatisticsVO vo = new DishSalesStatisticsVO();
            BeanUtils.copyProperties(dss, vo);
            voList.add(vo);
        }
        return voList;
    }

    @Override
    public DishSalesStatistics getByDishId(Long dishId) {
        return dishSalesStatisticsMapper.getByDishId(dishId);
    }

    @Override
    public DishSalesStatistics getBySetmealId(Long setmealId) {
        return dishSalesStatisticsMapper.getBySetmealId(setmealId);
    }
}
