package com.sky.service;

import com.sky.dto.PurchaseHistoryPageQueryDTO;
import com.sky.entity.PurchaseHistory;
import com.sky.vo.PurchaseHistoryVO;
import com.sky.result.PageResult;

import java.util.List;

public interface PurchaseHistoryService {

    /**
     * 创建购买历史记录
     * @param purchaseHistory
     * @return
     */
    Long createPurchaseHistory(PurchaseHistory purchaseHistory);

    /**
     * 分页查询购买历史
     * @param purchaseHistoryPageQueryDTO
     * @return
     */
    PageResult pageQuery(PurchaseHistoryPageQueryDTO purchaseHistoryPageQueryDTO);

    /**
     * 根据ID查询购买历史详情
     * @param id
     * @return
     */
    PurchaseHistoryVO getPurchaseHistoryDetail(Long id);

    /**
     * 根据用户ID查询购买历史
     * @param userId
     * @return
     */
    List<PurchaseHistoryVO> getPurchaseHistoryByUserId(Long userId);

    /**
     * 根据订单ID创建购买历史记录
     * @param orderId
     * @return
     */
    Long createPurchaseHistoryByOrderId(Long orderId);
}