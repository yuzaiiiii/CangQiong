package com.sky.service;

import com.sky.dto.DishSalesStatisticsPageQueryDTO;
import com.sky.dto.PurchaseHistoryPageQueryDTO;
import com.sky.entity.PurchaseHistory;
import com.sky.result.PageResult;
import com.sky.vo.DishSalesStatisticsVO;
import com.sky.vo.PurchaseHistoryVO;

import java.util.List;

public interface PurchaseHistoryService {

    void addPurchaseHistory(PurchaseHistory purchaseHistory);

    void addPurchaseHistoryBatch(List<PurchaseHistory> purchaseHistoryList);

    PageResult pageQuery(PurchaseHistoryPageQueryDTO dto);

    List<PurchaseHistoryVO> getByUserId(Long userId);

    PurchaseHistoryVO getById(Long id);
}
