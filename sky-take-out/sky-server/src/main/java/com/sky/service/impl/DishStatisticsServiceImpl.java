package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.entity.Category;
import com.sky.entity.DishStatistics;
import com.sky.mapper.CategoryMapper;
import com.sky.mapper.DishStatisticsMapper;
import com.sky.result.PageResult;
import com.sky.service.DishStatisticsService;
import com.sky.vo.DishStatisticsVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class DishStatisticsServiceImpl implements DishStatisticsService {

    @Autowired
    private DishStatisticsMapper dishStatisticsMapper;

    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public PageResult pageQuery(int page, int pageSize) {
        PageHelper.startPage(page, pageSize);
        Page<DishStatistics> dishStatisticsPage = dishStatisticsMapper.pageQuery(page, pageSize);

        List<DishStatisticsVO> list = new ArrayList<>();
        if (dishStatisticsPage != null && dishStatisticsPage.getTotal() > 0) {
            for (DishStatistics dishStatistics : dishStatisticsPage) {
                DishStatisticsVO dishStatisticsVO = new DishStatisticsVO();
                BeanUtils.copyProperties(dishStatistics, dishStatisticsVO);

                if (dishStatistics.getCategoryId() != null) {
                    Category category = categoryMapper.getById(dishStatistics.getCategoryId());
                    if (category != null) {
                        dishStatisticsVO.setCategoryName(category.getName());
                    }
                }

                list.add(dishStatisticsVO);
            }
        }

        return new PageResult(dishStatisticsPage.getTotal(), list);
    }

    @Override
    public DishStatisticsVO getByDishId(Long dishId) {
        DishStatistics dishStatistics = dishStatisticsMapper.getByDishId(dishId);
        if (dishStatistics == null) {
            return null;
        }

        DishStatisticsVO dishStatisticsVO = new DishStatisticsVO();
        BeanUtils.copyProperties(dishStatistics, dishStatisticsVO);

        if (dishStatistics.getCategoryId() != null) {
            Category category = categoryMapper.getById(dishStatistics.getCategoryId());
            if (category != null) {
                dishStatisticsVO.setCategoryName(category.getName());
            }
        }

        return dishStatisticsVO;
    }

    @Override
    public void updateStatistics(Long dishId, Integer salesCount, BigDecimal amount) {
        DishStatistics existingStats = dishStatisticsMapper.getByDishId(dishId);
        if (existingStats == null) {
            return;
        }

        dishStatisticsMapper.updateStatistics(dishId, salesCount, amount);
    }
}
