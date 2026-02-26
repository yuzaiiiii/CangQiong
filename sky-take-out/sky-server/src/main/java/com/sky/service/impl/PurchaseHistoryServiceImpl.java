package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.context.BaseContext;
import com.sky.dto.DishStatisticsDTO;
import com.sky.dto.PurchaseHistoryDTO;
import com.sky.entity.OrderDetail;
import com.sky.entity.Orders;
import com.sky.mapper.PurchaseHistoryMapper;
import com.sky.result.PageResult;
import com.sky.service.PurchaseHistoryService;
import com.sky.vo.DishStatisticsVO;
import com.sky.vo.PurchaseHistoryItemVO;
import com.sky.vo.PurchaseHistoryVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 购买历史服务实现类
 */
@Service
@Slf4j
public class PurchaseHistoryServiceImpl implements PurchaseHistoryService {

    @Autowired
    private PurchaseHistoryMapper purchaseHistoryMapper;

    /**
     * 获取订单状态描述
     * @param status
     * @return
     */
    private String getStatusDesc(Integer status) {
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
                return "未知状态";
        }
    }

    /**
     * 分页查询用户购买历史
     * @param purchaseHistoryDTO
     * @return
     */
    @Override
    public PageResult pageQuery(PurchaseHistoryDTO purchaseHistoryDTO) {
        Long userId = BaseContext.getCurrentId();
        log.info("用户{}查询购买历史", userId);

        PageHelper.startPage(purchaseHistoryDTO.getPage(), purchaseHistoryDTO.getPageSize());
        Page<Orders> page = purchaseHistoryMapper.pageQuery(purchaseHistoryDTO, userId);

        List<PurchaseHistoryVO> list = new ArrayList<>();
        if (page != null && !page.isEmpty()) {
            for (Orders order : page) {
                PurchaseHistoryVO vo = convertToVO(order);
                list.add(vo);
            }
        }

        return new PageResult(page.getTotal(), list);
    }

    /**
     * 将Orders转换为PurchaseHistoryVO
     * @param order
     * @return
     */
    private PurchaseHistoryVO convertToVO(Orders order) {
        // 查询订单明细
        List<OrderDetail> details = purchaseHistoryMapper.getDetailsByOrderId(order.getId());

        List<PurchaseHistoryItemVO> items = details.stream().map(detail ->
            PurchaseHistoryItemVO.builder()
                .id(detail.getId())
                .name(detail.getName())
                .dishId(detail.getDishId())
                .setmealId(detail.getSetmealId())
                .dishFlavor(detail.getDishFlavor())
                .number(detail.getNumber())
                .amount(detail.getAmount())
                .image(detail.getImage())
                .build()
        ).collect(Collectors.toList());

        return PurchaseHistoryVO.builder()
            .id(order.getId())
            .number(order.getNumber())
            .status(order.getStatus())
            .statusDesc(getStatusDesc(order.getStatus()))
            .orderTime(order.getOrderTime())
            .checkoutTime(order.getCheckoutTime())
            .amount(order.getAmount())
            .orderItems(items)
            .build();
    }

    /**
     * 根据订单id查询购买历史详情
     * @param orderId
     * @return
     */
    @Override
    public PurchaseHistoryVO getByOrderId(Long orderId) {
        Long userId = BaseContext.getCurrentId();
        log.info("用户{}查询订单{}详情", userId, orderId);

        // 这里可以添加权限校验，确保用户只能查看自己的订单
        PurchaseHistoryDTO dto = new PurchaseHistoryDTO();
        dto.setPage(1);
        dto.setPageSize(1);

        PageHelper.startPage(1, 1);
        Page<Orders> page = purchaseHistoryMapper.pageQuery(dto, userId);

        if (page == null || page.isEmpty()) {
            return null;
        }

        // 根据订单id查询
        Orders order = page.getResult().stream()
            .filter(o -> o.getId().equals(orderId))
            .findFirst()
            .orElse(null);

        if (order == null) {
            return null;
        }

        return convertToVO(order);
    }

    /**
     * 分页查询菜品销售统计
     * @param dishStatisticsDTO
     * @return
     */
    @Override
    public PageResult pageQueryDishStatistics(DishStatisticsDTO dishStatisticsDTO) {
        log.info("查询菜品销售统计");

        PageHelper.startPage(dishStatisticsDTO.getPage(), dishStatisticsDTO.getPageSize());
        Page<DishStatisticsVO> page = purchaseHistoryMapper.pageQueryDishStatistics(dishStatisticsDTO);

        return new PageResult(page.getTotal(), page.getResult());
    }

    /**
     * 查询所有菜品销售统计（不分页）
     * @param dishStatisticsDTO
     * @return
     */
    @Override
    public List<DishStatisticsVO> queryDishStatistics(DishStatisticsDTO dishStatisticsDTO) {
        log.info("查询所有菜品销售统计");
        return purchaseHistoryMapper.queryDishStatistics(dishStatisticsDTO);
    }
}
