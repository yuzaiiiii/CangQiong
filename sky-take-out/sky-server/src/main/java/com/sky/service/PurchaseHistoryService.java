package com.sky.service;

import com.github.pagehelper.Page;
import com.sky.dto.PurchaseHistoryDTO;
import com.sky.vo.DishRankingVO;
import com.sky.vo.PurchaseHistoryVO;
import java.util.List;

public interface PurchaseHistoryService {

    void addPurchaseHistory(PurchaseHistoryDTO purchaseHistoryDTO);

    Page<PurchaseHistoryVO> pageQuery(Integer page, Integer pageSize);

    List<PurchaseHistoryVO> list();

    List<DishRankingVO> getDishRanking();
}
