package com.sky.service;

import com.sky.dto.DishPurchaseStatisticsDTO;
import com.sky.dto.PurchaseHistoryPageQueryDTO;
import com.sky.entity.PurchaseHistory;
import com.sky.result.PageResult;
import com.sky.vo.DishPurchaseStatisticsVO;

import java.util.List;

/**
 * 购买历史Service
 */
public interface PurchaseHistoryService {

    /**
     * 保存购买历史记录
     * @param purchaseHistoryList
     */
    void savePurchaseHistory(List<PurchaseHistory> purchaseHistoryList);

    /**
     * 用户分页查询购买历史
     * @param purchaseHistoryPageQueryDTO
     * @return
     */
    PageResult pageQuery(PurchaseHistoryPageQueryDTO purchaseHistoryPageQueryDTO);

    /**
     * 管理端分页查询购买历史
     * @param purchaseHistoryPageQueryDTO
     * @return
     */
    PageResult pageQuery4Admin(PurchaseHistoryPageQueryDTO purchaseHistoryPageQueryDTO);

    /**
     * 查询菜品购买统计
     * @param dishPurchaseStatisticsDTO
     * @return
     */
    PageResult dishStatistics(DishPurchaseStatisticsDTO dishPurchaseStatisticsDTO);
}
