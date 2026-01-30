package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.dto.PurchaseHistoryPageQueryDTO;
import com.sky.entity.PurchaseHistory;
import com.sky.mapper.PurchaseHistoryMapper;
import com.sky.result.PageResult;
import com.sky.service.PurchaseHistoryService;
import com.sky.vo.DishSalesStatisticsVO;
import com.sky.vo.PurchaseHistoryVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@Transactional
public class PurchaseHistoryServiceImpl implements PurchaseHistoryService {

    @Autowired
    private PurchaseHistoryMapper purchaseHistoryMapper;

    @Override
    public void addPurchaseHistory(PurchaseHistory purchaseHistory) {
        purchaseHistoryMapper.insert(purchaseHistory);
    }

    @Override
    public void addPurchaseHistoryBatch(List<PurchaseHistory> purchaseHistoryList) {
        if (purchaseHistoryList != null && !purchaseHistoryList.isEmpty()) {
            purchaseHistoryMapper.insertBatch(purchaseHistoryList);
        }
    }

    @Override
    public PageResult pageQuery(PurchaseHistoryPageQueryDTO purchaseHistoryPageQueryDTO) {
        PageHelper.startPage(purchaseHistoryPageQueryDTO.getPage(), purchaseHistoryPageQueryDTO.getPageSize());
        Page<PurchaseHistoryVO> page = purchaseHistoryMapper.pageQuery(purchaseHistoryPageQueryDTO);
        return new PageResult(page.getTotal(), page.getResult());
    }

    @Override
    public PurchaseHistory getById(Long id) {
        return purchaseHistoryMapper.getById(id);
    }

    @Override
    public List<PurchaseHistory> getByUserId(Long userId) {
        return purchaseHistoryMapper.getByUserId(userId);
    }

    @Override
    public List<DishSalesStatisticsVO> getDishSalesStatistics() {
        return purchaseHistoryMapper.getDishSalesStatistics();
    }
}
