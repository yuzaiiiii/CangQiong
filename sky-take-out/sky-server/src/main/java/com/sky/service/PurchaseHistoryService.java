package com.sky.service;

import com.sky.entity.PurchaseHistory;
import com.sky.entity.OrderDetail;
import com.sky.entity.Orders;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface PurchaseHistoryService {

    /**
     * 根据订单信息生成购买历史记录
     * @param orders
     * @param orderDetails
     */
    void createByOrder(Orders orders, List<OrderDetail> orderDetails);

    /**
     * 查询用户的购买历史
     * @param userId
     * @return
     */
    List<PurchaseHistory> listByUserId(Long userId);

    /**
     * 统计菜品的购买次数
     * @param dishId
     * @return
     */
    Integer countByDishId(Long dishId);

    /**
     * 统计时间段内各菜品的购买量
     * @param beginTime
     * @param endTime
     * @return
     */
    List<Map<String, Object>> statisticsByDish(LocalDateTime beginTime, LocalDateTime endTime);

    /**
     * 查询热门菜品
     * @param limit
     * @return
     */
    List<Map<String, Object>> getPopularDishes(Integer limit);
}