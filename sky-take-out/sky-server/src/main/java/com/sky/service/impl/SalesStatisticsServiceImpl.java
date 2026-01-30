package com.sky.service.impl;

import com.sky.dto.SalesStatisticsQueryDTO;
import com.sky.entity.*;
import com.sky.mapper.*;
import com.sky.result.PageResult;
import com.sky.service.SalesStatisticsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
public class SalesStatisticsServiceImpl implements SalesStatisticsService {

    @Autowired
    private DishSalesStatisticsMapper dishSalesStatisticsMapper;

    @Autowired
    private SetmealSalesStatisticsMapper setmealSalesStatisticsMapper;

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private OrderDetailMapper orderDetailMapper;

    @Autowired
    private DishMapper dishMapper;

    @Autowired
    private SetmealMapper setmealMapper;

    /**
     * 分页查询菜品销售统计
     * @param salesStatisticsQueryDTO
     * @return
     */
    @Override
    public PageResult pageQueryDishSales(SalesStatisticsQueryDTO salesStatisticsQueryDTO) {
        List<DishSalesStatistics> dishSalesStatistics = dishSalesStatisticsMapper.pageQuery(salesStatisticsQueryDTO);
        return new PageResult(dishSalesStatistics.size(), dishSalesStatistics);
    }

    /**
     * 分页查询套餐销售统计
     * @param salesStatisticsQueryDTO
     * @return
     */
    @Override
    public PageResult pageQuerySetmealSales(SalesStatisticsQueryDTO salesStatisticsQueryDTO) {
        List<SetmealSalesStatistics> setmealSalesStatistics = setmealSalesStatisticsMapper.pageQuery(salesStatisticsQueryDTO);
        return new PageResult(setmealSalesStatistics.size(), setmealSalesStatistics);
    }

    /**
     * 获取销售数量前N的菜品
     * @param limit
     * @return
     */
    @Override
    public List<DishSalesStatistics> getTopDishByQuantity(Integer limit) {
        return dishSalesStatisticsMapper.getTopByQuantity(limit);
    }

    /**
     * 获取销售金额前N的菜品
     * @param limit
     * @return
     */
    @Override
    public List<DishSalesStatistics> getTopDishByAmount(Integer limit) {
        return dishSalesStatisticsMapper.getTopByAmount(limit);
    }

    /**
     * 获取销售数量前N的套餐
     * @param limit
     * @return
     */
    @Override
    public List<SetmealSalesStatistics> getTopSetmealByQuantity(Integer limit) {
        return setmealSalesStatisticsMapper.getTopByQuantity(limit);
    }

    /**
     * 获取销售金额前N的套餐
     * @param limit
     * @return
     */
    @Override
    public List<SetmealSalesStatistics> getTopSetmealByAmount(Integer limit) {
        return setmealSalesStatisticsMapper.getTopByAmount(limit);
    }

    /**
     * 更新菜品销售统计
     * @param orderId
     */
    @Override
    @Transactional
    public void updateDishSalesStatistics(Long orderId) {
        // 查询订单信息
        Orders order = orderMapper.getById(orderId);
        if (order == null || order.getStatus() != Orders.COMPLETED) {
            return;
        }

        // 查询订单详情
        List<OrderDetail> orderDetails = orderDetailMapper.getByOrderId(orderId);
        if (orderDetails == null || orderDetails.isEmpty()) {
            return;
        }

        // 按菜品ID分组统计
        Map<Long, List<OrderDetail>> dishGroups = orderDetails.stream()
                .filter(detail -> detail.getDishId() != null)
                .collect(Collectors.groupingBy(OrderDetail::getDishId));

        // 更新每个菜品的销售统计
        for (Map.Entry<Long, List<OrderDetail>> entry : dishGroups.entrySet()) {
            Long dishId = entry.getKey();
            List<OrderDetail> details = entry.getValue();

            // 查询菜品信息
            Dish dish = dishMapper.getById(dishId);
            if (dish == null) {
                continue;
            }

            // 计算总数量和总金额
            int totalQuantity = details.stream().mapToInt(OrderDetail::getNumber).sum();
            BigDecimal totalAmount = details.stream()
                    .map(detail -> detail.getAmount().multiply(new BigDecimal(detail.getNumber())))
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            // 查询现有统计
            DishSalesStatistics existingStats = dishSalesStatisticsMapper.getByDishId(dishId);

            if (existingStats != null) {
                // 更新现有统计
                existingStats.setTotalQuantity(existingStats.getTotalQuantity() + totalQuantity);
                existingStats.setTotalAmount(existingStats.getTotalAmount().add(totalAmount));
                existingStats.setOrderCount(existingStats.getOrderCount() + 1);
                existingStats.setLastOrderTime(order.getOrderTime());
                existingStats.setUpdateTime(LocalDateTime.now());

                dishSalesStatisticsMapper.insertOrUpdate(existingStats);
            } else {
                // 创建新统计
                DishSalesStatistics newStats = DishSalesStatistics.builder()
                        .dishId(dishId)
                        .dishName(dish.getName())
                        .dishImage(dish.getImage())
                        .totalQuantity(totalQuantity)
                        .totalAmount(totalAmount)
                        .orderCount(1)
                        .lastOrderTime(order.getOrderTime())
                        .createTime(LocalDateTime.now())
                        .updateTime(LocalDateTime.now())
                        .build();

                dishSalesStatisticsMapper.insertOrUpdate(newStats);
            }
        }
    }

    /**
     * 更新套餐销售统计
     * @param orderId
     */
    @Override
    @Transactional
    public void updateSetmealSalesStatistics(Long orderId) {
        // 查询订单信息
        Orders order = orderMapper.getById(orderId);
        if (order == null || order.getStatus() != Orders.COMPLETED) {
            return;
        }

        // 查询订单详情
        List<OrderDetail> orderDetails = orderDetailMapper.getByOrderId(orderId);
        if (orderDetails == null || orderDetails.isEmpty()) {
            return;
        }

        // 按套餐ID分组统计
        Map<Long, List<OrderDetail>> setmealGroups = orderDetails.stream()
                .filter(detail -> detail.getSetmealId() != null)
                .collect(Collectors.groupingBy(OrderDetail::getSetmealId));

        // 更新每个套餐的销售统计
        for (Map.Entry<Long, List<OrderDetail>> entry : setmealGroups.entrySet()) {
            Long setmealId = entry.getKey();
            List<OrderDetail> details = entry.getValue();

            // 查询套餐信息
            Setmeal setmeal = setmealMapper.getById(setmealId);
            if (setmeal == null) {
                continue;
            }

            // 计算总数量和总金额
            int totalQuantity = details.stream().mapToInt(OrderDetail::getNumber).sum();
            BigDecimal totalAmount = details.stream()
                    .map(detail -> detail.getAmount().multiply(new BigDecimal(detail.getNumber())))
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            // 查询现有统计
            SetmealSalesStatistics existingStats = setmealSalesStatisticsMapper.getBySetmealId(setmealId);

            if (existingStats != null) {
                // 更新现有统计
                existingStats.setTotalQuantity(existingStats.getTotalQuantity() + totalQuantity);
                existingStats.setTotalAmount(existingStats.getTotalAmount().add(totalAmount));
                existingStats.setOrderCount(existingStats.getOrderCount() + 1);
                existingStats.setLastOrderTime(order.getOrderTime());
                existingStats.setUpdateTime(LocalDateTime.now());

                setmealSalesStatisticsMapper.insertOrUpdate(existingStats);
            } else {
                // 创建新统计
                SetmealSalesStatistics newStats = SetmealSalesStatistics.builder()
                        .setmealId(setmealId)
                        .setmealName(setmeal.getName())
                        .setmealImage(setmeal.getImage())
                        .totalQuantity(totalQuantity)
                        .totalAmount(totalAmount)
                        .orderCount(1)
                        .lastOrderTime(order.getOrderTime())
                        .createTime(LocalDateTime.now())
                        .updateTime(LocalDateTime.now())
                        .build();

                setmealSalesStatisticsMapper.insertOrUpdate(newStats);
            }
        }
    }
}