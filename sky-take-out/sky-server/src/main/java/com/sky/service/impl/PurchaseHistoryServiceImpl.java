package com.sky.service.impl;

import com.sky.context.BaseContext;
import com.sky.dto.PurchaseHistoryPageQueryDTO;
import com.sky.entity.*;
import com.sky.mapper.*;
import com.sky.service.PurchaseHistoryService;
import com.sky.vo.PurchaseHistoryDetailVO;
import com.sky.vo.PurchaseHistoryVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
    private PurchaseHistoryDetailMapper purchaseHistoryDetailMapper;

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private OrderDetailMapper orderDetailMapper;

    /**
     * 创建购买历史记录
     * @param purchaseHistory
     * @return
     */
    @Override
    @Transactional
    public Long createPurchaseHistory(PurchaseHistory purchaseHistory) {
        // 设置创建时间和更新时间
        purchaseHistory.setCreateTime(LocalDateTime.now());
        purchaseHistory.setUpdateTime(LocalDateTime.now());

        // 插入购买历史记录
        purchaseHistoryMapper.insert(purchaseHistory);

        return purchaseHistory.getId();
    }

    /**
     * 分页查询购买历史
     * @param purchaseHistoryPageQueryDTO
     * @return
     */
    @Override
    public PageResult pageQuery(PurchaseHistoryPageQueryDTO purchaseHistoryPageQueryDTO) {
        // 如果没有指定用户ID，则使用当前登录用户ID
        if (purchaseHistoryPageQueryDTO.getUserId() == null) {
            purchaseHistoryPageQueryDTO.setUserId(BaseContext.getCurrentId());
        }

        // 分页查询购买历史
        List<PurchaseHistory> purchaseHistories = purchaseHistoryMapper.pageQuery(purchaseHistoryPageQueryDTO);

        // 转换为VO
        List<PurchaseHistoryVO> purchaseHistoryVOs = purchaseHistories.stream().map(purchaseHistory -> {
            PurchaseHistoryVO purchaseHistoryVO = new PurchaseHistoryVO();
            BeanUtils.copyProperties(purchaseHistory, purchaseHistoryVO);

            // 查询购买历史详情
            List<PurchaseHistoryDetail> details = purchaseHistoryDetailMapper.getByPurchaseHistoryId(purchaseHistory.getId());
            List<PurchaseHistoryDetailVO> detailVOs = details.stream().map(detail -> {
                PurchaseHistoryDetailVO detailVO = new PurchaseHistoryDetailVO();
                BeanUtils.copyProperties(detail, detailVO);
                return detailVO;
            }).collect(Collectors.toList());

            purchaseHistoryVO.setPurchaseHistoryDetails(detailVOs);
            return purchaseHistoryVO;
        }).collect(Collectors.toList());

        return new PageResult(purchaseHistoryVOs.size(), purchaseHistoryVOs);
    }

    /**
     * 根据ID查询购买历史详情
     * @param id
     * @return
     */
    @Override
    public PurchaseHistoryVO getPurchaseHistoryDetail(Long id) {
        // 查询购买历史
        PurchaseHistory purchaseHistory = purchaseHistoryMapper.getById(id);
        if (purchaseHistory == null) {
            return null;
        }

        // 转换为VO
        PurchaseHistoryVO purchaseHistoryVO = new PurchaseHistoryVO();
        BeanUtils.copyProperties(purchaseHistory, purchaseHistoryVO);

        // 查询购买历史详情
        List<PurchaseHistoryDetail> details = purchaseHistoryDetailMapper.getByPurchaseHistoryId(id);
        List<PurchaseHistoryDetailVO> detailVOs = details.stream().map(detail -> {
            PurchaseHistoryDetailVO detailVO = new PurchaseHistoryDetailVO();
            BeanUtils.copyProperties(detail, detailVO);
            return detailVO;
        }).collect(Collectors.toList());

        purchaseHistoryVO.setPurchaseHistoryDetails(detailVOs);

        return purchaseHistoryVO;
    }

    /**
     * 根据用户ID查询购买历史
     * @param userId
     * @return
     */
    @Override
    public List<PurchaseHistoryVO> getPurchaseHistoryByUserId(Long userId) {
        // 构建查询条件
        PurchaseHistoryPageQueryDTO queryDTO = new PurchaseHistoryPageQueryDTO();
        queryDTO.setUserId(userId);
        queryDTO.setPage(1);
        queryDTO.setPageSize(1000); // 设置足够大的页大小

        // 查询购买历史
        PageResult pageResult = pageQuery(queryDTO);
        return (List<PurchaseHistoryVO>) pageResult.getRecords();
    }

    /**
     * 根据订单ID创建购买历史记录
     * @param orderId
     * @return
     */
    @Override
    @Transactional
    public Long createPurchaseHistoryByOrderId(Long orderId) {
        // 查询订单信息
        Orders order = orderMapper.getById(orderId);
        if (order == null) {
            return null;
        }

        // 创建购买历史记录
        PurchaseHistory purchaseHistory = PurchaseHistory.builder()
                .userId(order.getUserId())
                .orderId(order.getId())
                .orderNumber(order.getNumber())
                .totalAmount(order.getAmount())
                .orderTime(order.getOrderTime())
                .paymentTime(order.getCheckoutTime())
                .status(order.getStatus())
                .paymentStatus(order.getPayStatus())
                .paymentMethod(order.getPayMethod())
                .createTime(LocalDateTime.now())
                .updateTime(LocalDateTime.now())
                .build();

        // 插入购买历史记录
        purchaseHistoryMapper.insert(purchaseHistory);

        // 查询订单详情
        List<OrderDetail> orderDetails = orderDetailMapper.getByOrderId(orderId);
        if (orderDetails != null && !orderDetails.isEmpty()) {
            // 转换为购买历史详情
            List<PurchaseHistoryDetail> purchaseHistoryDetails = orderDetails.stream().map(orderDetail -> {
                return PurchaseHistoryDetail.builder()
                        .purchaseHistoryId(purchaseHistory.getId())
                        .dishId(orderDetail.getDishId())
                        .setmealId(orderDetail.getSetmealId())
                        .name(orderDetail.getName())
                        .image(orderDetail.getImage())
                        .quantity(orderDetail.getNumber())
                        .amount(orderDetail.getAmount())
                        .flavor(orderDetail.getDishFlavor())
                        .createTime(LocalDateTime.now())
                        .build();
            }).collect(Collectors.toList());

            // 批量插入购买历史详情
            purchaseHistoryDetailMapper.insertBatch(purchaseHistoryDetails);
        }

        return purchaseHistory.getId();
    }
}