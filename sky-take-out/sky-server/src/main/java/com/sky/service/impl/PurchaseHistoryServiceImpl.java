package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.context.BaseContext;
import com.sky.dto.PurchaseHistoryPageQueryDTO;
import com.sky.entity.OrderDetail;
import com.sky.entity.PurchaseHistory;
import com.sky.mapper.OrderDetailMapper;
import com.sky.mapper.PurchaseHistoryMapper;
import com.sky.result.PageResult;
import com.sky.service.PurchaseHistoryService;
import com.sky.vo.PurchaseHistoryVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class PurchaseHistoryServiceImpl implements PurchaseHistoryService {

    @Autowired
    private PurchaseHistoryMapper purchaseHistoryMapper;

    @Autowired
    private OrderDetailMapper orderDetailMapper;

    @Override
    public void addPurchaseHistory(PurchaseHistory purchaseHistory) {
        purchaseHistory.setCreateTime(LocalDateTime.now());
        purchaseHistoryMapper.insert(purchaseHistory);
    }

    @Override
    public PageResult pageQuery(PurchaseHistoryPageQueryDTO purchaseHistoryPageQueryDTO) {
        PageHelper.startPage(purchaseHistoryPageQueryDTO.getPage(), purchaseHistoryPageQueryDTO.getPageSize());

        Long userId = purchaseHistoryPageQueryDTO.getUserId();
        if (userId == null) {
            userId = BaseContext.getCurrentId();
        }
        purchaseHistoryPageQueryDTO.setUserId(userId);

        Page<PurchaseHistory> page = purchaseHistoryMapper.pageQuery(purchaseHistoryPageQueryDTO);

        List<PurchaseHistoryVO> list = new ArrayList<>();
        if (page != null && page.getTotal() > 0) {
            for (PurchaseHistory purchaseHistory : page) {
                PurchaseHistoryVO purchaseHistoryVO = new PurchaseHistoryVO();
                BeanUtils.copyProperties(purchaseHistory, purchaseHistoryVO);
                purchaseHistoryVO.setStatusName(getStatusName(purchaseHistory.getStatus()));

                List<OrderDetail> orderDetails = orderDetailMapper.getByOrderId(purchaseHistory.getOrderId());
                List<String> dishNames = orderDetails.stream()
                        .map(OrderDetail::getName)
                        .collect(Collectors.toList());
                purchaseHistoryVO.setDishNames(dishNames);

                list.add(purchaseHistoryVO);
            }
        }

        return new PageResult(page.getTotal(), list);
    }

    @Override
    public PurchaseHistoryVO getById(Long id) {
        PurchaseHistory purchaseHistory = purchaseHistoryMapper.getById(id);
        if (purchaseHistory == null) {
            return null;
        }

        PurchaseHistoryVO purchaseHistoryVO = new PurchaseHistoryVO();
        BeanUtils.copyProperties(purchaseHistory, purchaseHistoryVO);
        purchaseHistoryVO.setStatusName(getStatusName(purchaseHistory.getStatus()));

        List<OrderDetail> orderDetails = orderDetailMapper.getByOrderId(purchaseHistory.getOrderId());
        List<String> dishNames = orderDetails.stream()
                .map(OrderDetail::getName)
                .collect(Collectors.toList());
        purchaseHistoryVO.setDishNames(dishNames);

        return purchaseHistoryVO;
    }

    private String getStatusName(Integer status) {
        if (status == null) {
            return "未知";
        }
        switch (status) {
            case 1:
                return "待付款";
            case 2:
                return "待接单";
            case 3:
                return "已接单";
            case 4:
                return "派送中";
            case 5:
                return "已完成";
            case 6:
                return "已取消";
            default:
                return "未知";
        }
    }
}
