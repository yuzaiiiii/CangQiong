package com.sky.service;

import com.github.pagehelper.Page;
import com.sky.dto.PurchaseHistoryPageQueryDTO;
import com.sky.entity.PurchaseHistory;
import com.sky.result.PageResult;
import com.sky.vo.PurchaseHistoryVO;

public interface PurchaseHistoryService {

    void addPurchaseHistory(PurchaseHistory purchaseHistory);

    PageResult pageQuery(PurchaseHistoryPageQueryDTO purchaseHistoryPageQueryDTO);

    PurchaseHistoryVO getById(Long id);
}
