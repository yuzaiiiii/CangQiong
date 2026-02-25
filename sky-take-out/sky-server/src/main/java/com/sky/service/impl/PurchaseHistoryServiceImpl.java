package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.context.BaseContext;
import com.sky.dto.PurchaseHistoryPageQueryDTO;
import com.sky.entity.Orders;
import com.sky.entity.PurchaseHistory;
import com.sky.mapper.OrderMapper;
import com.sky.mapper.PurchaseHistoryMapper;
import com.sky.result.PageResult;
import com.sky.service.PurchaseHistoryService;
import com.sky.vo.PurchaseHistoryVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PurchaseHistoryServiceImpl implements PurchaseHistoryService {

    @Autowired
    private PurchaseHistoryMapper purchaseHistoryMapper;

    @Autowired
    private OrderMapper orderMapper;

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
    public PageResult pageQuery(PurchaseHistoryPageQueryDTO dto) {
        PageHelper.startPage(dto.getPage(), dto.getPageSize());
        dto.setUserId(BaseContext.getCurrentId());
        Page<PurchaseHistory> page = purchaseHistoryMapper.pageQuery(dto);
        List<PurchaseHistoryVO> voList = new ArrayList<>();
        for (PurchaseHistory ph : page) {
            PurchaseHistoryVO vo = new PurchaseHistoryVO();
            BeanUtils.copyProperties(ph, vo);
            Orders order = orderMapper.getById(ph.getOrderId());
            if (order != null) {
                vo.setOrderNumber(order.getNumber());
                vo.setOrderStatus(order.getStatus());
            }
            voList.add(vo);
        }
        return new PageResult(page.getTotal(), voList);
    }

    @Override
    public List<PurchaseHistoryVO> getByUserId(Long userId) {
        List<PurchaseHistory> list = purchaseHistoryMapper.getByUserId(userId);
        List<PurchaseHistoryVO> voList = new ArrayList<>();
        for (PurchaseHistory ph : list) {
            PurchaseHistoryVO vo = new PurchaseHistoryVO();
            BeanUtils.copyProperties(ph, vo);
            Orders order = orderMapper.getById(ph.getOrderId());
            if (order != null) {
                vo.setOrderNumber(order.getNumber());
                vo.setOrderStatus(order.getStatus());
            }
            voList.add(vo);
        }
        return voList;
    }

    @Override
    public PurchaseHistoryVO getById(Long id) {
        return null;
    }
}
