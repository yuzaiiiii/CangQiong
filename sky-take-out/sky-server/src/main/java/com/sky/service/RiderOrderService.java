package com.sky.service;

import com.sky.entity.Orders;
import com.sky.vo.OrderVO;

import java.util.List;

public interface RiderOrderService {
    List<Orders> getAssignedOrders(Long riderId);
    List<Orders> getAvailableOrders();
    void assignOrderToRider(Long orderId, Long riderId);
    void startDelivery(Long orderId);
    void completeDelivery(Long orderId);
    OrderVO getOrderDetail(Long orderId);
}