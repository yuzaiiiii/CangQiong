package com.sky.service.impl;

import com.sky.entity.PurchaseHistory;
import com.sky.entity.OrderDetail;
import com.sky.entity.Orders;
import com.sky.mapper.PurchaseHistoryMapper;
import com.sky.service.PurchaseHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PurchaseHistoryServiceImpl implements PurchaseHistoryService {

    @Autowired
    private PurchaseHistoryMapper purchaseHistoryMapper;

    /**
     * 根据订单信息生成购买历史记录
     */
    @Override
    @Transactional
    public void createByOrder(Orders orders, List<OrderDetail> orderDetails) {
        List<PurchaseHistory> purchaseHistories = new ArrayList<>();
        for (OrderDetail detail : orderDetails) {
            // 只处理菜品（dishId不为空），套餐需要拆分为菜品
            if (detail.getDishId() != null) {
                PurchaseHistory history = PurchaseHistory.builder()
                        .userId(orders.getUserId())
                        .dishId(detail.getDishId())
                        .dishName(detail.getName())
                        .dishFlavor(detail.getDishFlavor())
                        .number(detail.getNumber())
                        .amount(detail.getAmount())
                        .image(detail.getImage())
                        .orderId(orders.getId())
                        .orderNumber(orders.getNumber())
                        .purchaseTime(orders.getCheckoutTime() != null ? orders.getCheckoutTime() : LocalDateTime.now())
                        .build();
                purchaseHistories.add(history);
            }
        }
        if (!purchaseHistories.isEmpty()) {
            purchaseHistoryMapper.batchInsert(purchaseHistories);
        }
    }

    /**
     * 查询用户的购买历史
     */
    @Override
    public List<PurchaseHistory> listByUserId(Long userId) {
        return purchaseHistoryMapper.listByUserId(userId);
    }

    /**
     * 统计菜品的购买次数
     */
    @Override
    public Integer countByDishId(Long dishId) {
        return purchaseHistoryMapper.countByDishId(dishId);
    }

    /**
     * 统计时间段内各菜品的购买量
     */
    @Override
    public List<Map<String, Object>> statisticsByDish(LocalDateTime beginTime, LocalDateTime endTime) {
        Map<String, Object> map = new HashMap<>();
        map.put("beginTime", beginTime);
        map.put("endTime", endTime);
        return purchaseHistoryMapper.statisticsByDish(map);
    }

    /**
     * 查询热门菜品
     */
    @Override
    public List<Map<String, Object>> getPopularDishes(Integer limit) {
        if (limit == null || limit <= 0) {
            limit = 10;
        }
        return purchaseHistoryMapper.getPopularDishes(limit);
    }
}