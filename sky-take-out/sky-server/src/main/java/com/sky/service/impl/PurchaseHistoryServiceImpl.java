package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.context.BaseContext;
import com.sky.dto.DishPurchaseStatisticsDTO;
import com.sky.dto.PurchaseHistoryPageQueryDTO;
import com.sky.entity.PurchaseHistory;
import com.sky.mapper.PurchaseHistoryMapper;
import com.sky.result.PageResult;
import com.sky.service.PurchaseHistoryService;
import com.sky.vo.DishPurchaseStatisticsVO;
import com.sky.vo.PurchaseHistoryVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 购买历史Service实现类
 */
@Service
@Slf4j
@Transactional
public class PurchaseHistoryServiceImpl implements PurchaseHistoryService {

    @Autowired
    private PurchaseHistoryMapper purchaseHistoryMapper;

    /**
     * 保存购买历史记录
     * @param purchaseHistoryList
     */
    @Override
    public void savePurchaseHistory(List<PurchaseHistory> purchaseHistoryList) {
        if (purchaseHistoryList != null && !purchaseHistoryList.isEmpty()) {
            purchaseHistoryMapper.insertBatch(purchaseHistoryList);
        }
    }

    /**
     * 用户分页查询购买历史
     * @param purchaseHistoryPageQueryDTO
     * @return
     */
    @Override
    public PageResult pageQuery(PurchaseHistoryPageQueryDTO purchaseHistoryPageQueryDTO) {
        // 设置当前用户ID
        purchaseHistoryPageQueryDTO.setUserId(BaseContext.getCurrentId());

        // 设置分页
        PageHelper.startPage(purchaseHistoryPageQueryDTO.getPage(), purchaseHistoryPageQueryDTO.getPageSize());

        // 分页查询
        Page<PurchaseHistoryVO> page = purchaseHistoryMapper.pageQuery(purchaseHistoryPageQueryDTO);

        return new PageResult(page.getTotal(), page.getResult());
    }

    /**
     * 管理端分页查询购买历史
     * @param purchaseHistoryPageQueryDTO
     * @return
     */
    @Override
    public PageResult pageQuery4Admin(PurchaseHistoryPageQueryDTO purchaseHistoryPageQueryDTO) {
        // 设置分页
        PageHelper.startPage(purchaseHistoryPageQueryDTO.getPage(), purchaseHistoryPageQueryDTO.getPageSize());

        // 分页查询
        Page<PurchaseHistoryVO> page = purchaseHistoryMapper.pageQuery(purchaseHistoryPageQueryDTO);

        return new PageResult(page.getTotal(), page.getResult());
    }

    /**
     * 查询菜品购买统计
     * @param dishPurchaseStatisticsDTO
     * @return
     */
    @Override
    public PageResult dishStatistics(DishPurchaseStatisticsDTO dishPurchaseStatisticsDTO) {
        // 设置分页
        PageHelper.startPage(dishPurchaseStatisticsDTO.getPage(), dishPurchaseStatisticsDTO.getPageSize());

        // 查询统计
        Page<DishPurchaseStatisticsVO> page = purchaseHistoryMapper.dishStatistics(dishPurchaseStatisticsDTO);

        return new PageResult(page.getTotal(), page.getResult());
    }
}
