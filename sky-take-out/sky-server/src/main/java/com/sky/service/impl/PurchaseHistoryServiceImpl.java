package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.dto.PurchaseHistoryPageQueryDTO;
import com.sky.entity.DishSales;
import com.sky.entity.OrderDetail;
import com.sky.entity.Orders;
import com.sky.entity.PurchaseHistory;
import com.sky.mapper.DishSalesMapper;
import com.sky.mapper.PurchaseHistoryMapper;
import com.sky.result.PageResult;
import com.sky.service.PurchaseHistoryService;
import com.sky.vo.PurchaseHistoryVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class PurchaseHistoryServiceImpl implements PurchaseHistoryService {

    @Autowired
    private PurchaseHistoryMapper purchaseHistoryMapper;

    @Autowired
    private DishSalesMapper dishSalesMapper;

    @Override
    @Transactional
    public void addPurchaseHistory(Orders order, List<OrderDetail> orderDetails) {
        if (orderDetails == null || orderDetails.isEmpty()) {
            return;
        }

        List<PurchaseHistory> purchaseHistoryList = new ArrayList<>();
        LocalDateTime purchaseTime = order.getCheckoutTime() != null ? order.getCheckoutTime() : LocalDateTime.now();

        for (OrderDetail orderDetail : orderDetails) {
            PurchaseHistory purchaseHistory = PurchaseHistory.builder()
                    .userId(order.getUserId())
                    .orderId(order.getId())
                    .dishId(orderDetail.getDishId())
                    .setmealId(orderDetail.getSetmealId())
                    .name(orderDetail.getName())
                    .image(orderDetail.getImage())
                    .number(orderDetail.getNumber())
                    .amount(orderDetail.getAmount())
                    .dishFlavor(orderDetail.getDishFlavor())
                    .purchaseTime(purchaseTime)
                    .build();
            purchaseHistoryList.add(purchaseHistory);

            if (orderDetail.getDishId() != null) {
                updateDishSales(orderDetail);
            }
        }

        if (!purchaseHistoryList.isEmpty()) {
            purchaseHistoryMapper.insertBatch(purchaseHistoryList);
        }
    }

    private void updateDishSales(OrderDetail orderDetail) {
        DishSales existingSales = dishSalesMapper.getByDishId(orderDetail.getDishId());
        BigDecimal amount = orderDetail.getAmount() != null ? orderDetail.getAmount() : BigDecimal.ZERO;
        Integer number = orderDetail.getNumber() != null ? orderDetail.getNumber() : 0;

        if (existingSales != null) {
            BigDecimal newTotalAmount = existingSales.getTotalAmount() != null ?
                    existingSales.getTotalAmount().add(amount) : amount;
            Integer newTotalSales = existingSales.getTotalSales() != null ?
                    existingSales.getTotalSales() + number : number;

            existingSales.setTotalAmount(newTotalAmount);
            existingSales.setTotalSales(newTotalSales);
            existingSales.setUpdateTime(LocalDateTime.now());
            dishSalesMapper.update(existingSales);
        } else {
            DishSales dishSales = DishSales.builder()
                    .dishId(orderDetail.getDishId())
                    .dishName(orderDetail.getName())
                    .totalSales(number)
                    .totalAmount(amount)
                    .updateTime(LocalDateTime.now())
                    .build();
            dishSalesMapper.insert(dishSales);
        }
    }

    @Override
    public PageResult pageQuery(int page, int pageSize, Long userId) {
        PageHelper.startPage(page, pageSize);

        PurchaseHistoryPageQueryDTO pageQueryDTO = new PurchaseHistoryPageQueryDTO();
        pageQueryDTO.setUserId(userId);

        Page<PurchaseHistory> pageResult = purchaseHistoryMapper.pageQuery(pageQueryDTO);

        List<PurchaseHistoryVO> voList = new ArrayList<>();
        for (PurchaseHistory history : pageResult) {
            PurchaseHistoryVO vo = new PurchaseHistoryVO();
            BeanUtils.copyProperties(history, vo);
            voList.add(vo);
        }

        return new PageResult(pageResult.getTotal(), voList);
    }
}
