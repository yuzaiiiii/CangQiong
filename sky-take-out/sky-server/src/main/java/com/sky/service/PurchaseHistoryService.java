package com.sky.service;

import com.sky.entity.OrderDetail;
import com.sky.entity.Orders;
import com.sky.result.PageResult;

import java.util.List;

public interface PurchaseHistoryService {

    void addPurchaseHistory(Orders order, List<OrderDetail> orderDetails);

    PageResult pageQuery(int page, int pageSize, Long userId);
}
