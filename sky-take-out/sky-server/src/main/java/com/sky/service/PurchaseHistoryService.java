package com.sky.service;

import com.sky.dto.DishStatisticsDTO;
import com.sky.dto.PurchaseHistoryDTO;
import com.sky.result.PageResult;
import com.sky.vo.DishStatisticsVO;
import com.sky.vo.PurchaseHistoryVO;

import java.util.List;

/**
 * 购买历史服务接口
 */
public interface PurchaseHistoryService {

    /**
     * 分页查询用户购买历史
     * @param purchaseHistoryDTO
     * @return
     */
    PageResult pageQuery(PurchaseHistoryDTO purchaseHistoryDTO);

    /**
     * 根据订单id查询购买历史详情
     * @param orderId
     * @return
     */
    PurchaseHistoryVO getByOrderId(Long orderId);

    /**
     * 分页查询菜品销售统计
     * @param dishStatisticsDTO
     * @return
     */
    PageResult pageQueryDishStatistics(DishStatisticsDTO dishStatisticsDTO);

    /**
     * 查询所有菜品销售统计（不分页）
     * @param dishStatisticsDTO
     * @return
     */
    List<DishStatisticsVO> queryDishStatistics(DishStatisticsDTO dishStatisticsDTO);
}
