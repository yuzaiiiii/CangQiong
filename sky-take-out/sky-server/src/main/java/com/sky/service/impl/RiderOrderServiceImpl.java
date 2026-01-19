package com.sky.service.impl;

import com.sky.entity.Orders;
import com.sky.entity.Rider;
import com.sky.mapper.OrderDetailMapper;
import com.sky.mapper.RiderMapper;
import com.sky.mapper.RiderOrderMapper;
import com.sky.service.RiderOrderService;
import com.sky.vo.OrderVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class RiderOrderServiceImpl implements RiderOrderService {

    @Autowired
    private RiderOrderMapper riderOrderMapper;
    @Autowired
    private RiderMapper riderMapper;
    @Autowired
    private OrderDetailMapper orderDetailMapper;

    @Override
    public List<Orders> getAssignedOrders(Long riderId) {
        return riderOrderMapper.getAssignedOrders(riderId);
    }

    @Override
    public List<Orders> getAvailableOrders() {
        return riderOrderMapper.getAvailableOrders();
    }

    @Override
    public void assignOrderToRider(Long orderId, Long riderId) {
        Rider rider = riderMapper.getById(riderId);
        riderOrderMapper.assignRiderToOrder(orderId, riderId, rider.getName(), rider.getPhone(), rider.getLicensePlate());
    }

    @Override
    public void startDelivery(Long orderId) {
        riderOrderMapper.startDelivery(orderId);
    }

    @Override
    public void completeDelivery(Long orderId) {
        riderOrderMapper.completeDelivery(orderId);
    }

    @Override
    public OrderVO getOrderDetail(Long orderId) {
        Orders orders = riderOrderMapper.getAssignedOrders(orderId).stream().findFirst().orElse(null);
        if (orders == null) {
            return null;
        }
        OrderVO orderVO = new OrderVO();
        BeanUtils.copyProperties(orders, orderVO);
        orderVO.setOrderDetailList(orderDetailMapper.getByOrderId(orderId));
        return orderVO;
    }
}