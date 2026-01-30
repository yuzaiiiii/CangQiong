package com.sky.service;

import com.sky.dto.PurchaseHistoryPageQueryDTO;
import com.sky.entity.PurchaseHistory;
import com.sky.result.PageResult;
import com.sky.vo.DishSalesStatisticsVO;

import java.util.List;

public interface PurchaseHistoryService {

    void addPurchaseHistory(PurchaseHistory purchaseHistory);

    void addPurchaseHistoryBatch(List<PurchaseHistory> purchaseHistoryList);

    PageResult pageQuery(PurchaseHistoryPageQueryDTO purchaseHistoryPageQueryDTO);

    PurchaseHistory getById(Long id);

    List<PurchaseHistory> getByUserId(Long userId);

    List<DishSalesStatisticsVO> getDishSalesStatistics();
}
