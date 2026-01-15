package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.context.BaseContext;
import com.sky.dto.PurchaseHistoryDTO;
import com.sky.entity.Dish;
import com.sky.entity.PurchaseHistory;
import com.sky.mapper.DishMapper;
import com.sky.mapper.PurchaseHistoryMapper;
import com.sky.service.PurchaseHistoryService;
import com.sky.vo.DishRankingVO;
import com.sky.vo.PurchaseHistoryVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
public class PurchaseHistoryServiceImpl implements PurchaseHistoryService {

    @Autowired
    private PurchaseHistoryMapper purchaseHistoryMapper;

    @Autowired
    private DishMapper dishMapper;

    @Override
    @Transactional
    public void addPurchaseHistory(PurchaseHistoryDTO purchaseHistoryDTO) {
        Long userId = BaseContext.getCurrentId();
        Long dishId = purchaseHistoryDTO.getDishId();

        Dish dish = dishMapper.getById(dishId);
        if (dish == null) {
            throw new RuntimeException("菜品不存在");
        }

        PurchaseHistory purchaseHistory = new PurchaseHistory();
        purchaseHistory.setUserId(userId);
        purchaseHistory.setDishId(dishId);
        purchaseHistory.setDishName(dish.getName());
        purchaseHistory.setDishFlavor(purchaseHistoryDTO.getDishFlavor());
        purchaseHistory.setDishImage(dish.getImage());
        purchaseHistory.setNumber(purchaseHistoryDTO.getNumber());
        purchaseHistory.setAmount(purchaseHistoryDTO.getAmount());
        purchaseHistory.setOrderId(purchaseHistoryDTO.getOrderId());
        purchaseHistory.setCreateTime(LocalDateTime.now());

        purchaseHistoryMapper.insert(purchaseHistory);

        updateDishStatistics(dishId, dish.getName(), purchaseHistoryDTO.getNumber(), purchaseHistoryDTO.getAmount());
    }

    private void updateDishStatistics(Long dishId, String dishName, Integer number, BigDecimal amount) {
        Integer exists = purchaseHistoryMapper.existsStatistics(dishId);

        Map<String, Object> params = new HashMap<>();
        params.put("dishId", dishId);
        params.put("dishName", dishName);
        params.put("number", number);
        params.put("amount", amount);

        if (exists != null && exists > 0) {
            purchaseHistoryMapper.updateStatistics(params);
        } else {
            purchaseHistoryMapper.insertStatistics(params);
        }
    }

    @Override
    public Page<PurchaseHistoryVO> pageQuery(Integer page, Integer pageSize) {
        Long userId = BaseContext.getCurrentId();
        PageHelper.startPage(page, pageSize);
        Page<PurchaseHistory> purchaseHistoryPage = purchaseHistoryMapper.pageQueryByUserId(userId);

        return purchaseHistoryPage.map(purchaseHistory -> {
            PurchaseHistoryVO vo = new PurchaseHistoryVO();
            BeanUtils.copyProperties(purchaseHistory, vo);
            return vo;
        });
    }

    @Override
    public List<PurchaseHistoryVO> list() {
        Long userId = BaseContext.getCurrentId();
        List<PurchaseHistory> purchaseHistoryList = purchaseHistoryMapper.listByUserId(userId);

        return purchaseHistoryList.stream().map(purchaseHistory -> {
            PurchaseHistoryVO vo = new PurchaseHistoryVO();
            BeanUtils.copyProperties(purchaseHistory, vo);
            return vo;
        }).collect(Collectors.toList());
    }

    @Override
    public List<DishRankingVO> getDishRanking() {
        List<Map<String, Object>> dishRankingList = purchaseHistoryMapper.getDishPurchaseRanking();

        return dishRankingList.stream().map(map -> {
            return DishRankingVO.builder()
                    .dishId(((BigDecimal) map.get("dish_id")).longValue())
                    .dishName((String) map.get("dish_name"))
                    .dishImage((String) map.get("dish_image"))
                    .price((BigDecimal) map.get("price"))
                    .totalPurchases(((BigDecimal) map.get("total_purchases")).intValue())
                    .totalSales((BigDecimal) map.get("total_sales"))
                    .build();
        }).collect(Collectors.toList());
    }
}
