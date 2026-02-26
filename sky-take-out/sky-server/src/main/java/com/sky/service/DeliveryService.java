package com.sky.service;

import com.sky.dto.DeliveryDistanceDTO;
import com.sky.dto.RiderAssignDTO;
import com.sky.dto.RiderLocationDTO;
import com.sky.result.PageResult;
import com.sky.vo.DeliveryDistanceVO;
import com.sky.vo.RiderInfoVO;
import com.sky.vo.RiderLocationVO;

import java.util.List;

/**
 * 配送服务接口
 */
public interface DeliveryService {

    /**
     * 检查配送距离是否在范围内
     * @param deliveryDistanceDTO
     * @return
     */
    DeliveryDistanceVO checkDeliveryDistance(DeliveryDistanceDTO deliveryDistanceDTO);

    /**
     * 获取订单骑手实时位置
     * @param orderId
     * @return
     */
    RiderLocationVO getRiderLocationByOrderId(Long orderId);

    /**
     * 更新骑手位置
     * @param riderLocationDTO
     */
    void updateRiderLocation(RiderLocationDTO riderLocationDTO);

    /**
     * 分配骑手
     * @param riderAssignDTO
     */
    void assignRider(RiderAssignDTO riderAssignDTO);

    /**
     * 骑手取餐
     * @param orderId
     */
    void riderPickup(Long orderId);

    /**
     * 骑手送达
     * @param orderId
     */
    void riderDeliver(Long orderId);

    /**
     * 获取所有可用骑手
     * @return
     */
    List<RiderInfoVO> listAvailableRiders();

    /**
     * 获取所有骑手
     * @return
     */
    List<RiderInfoVO> listAllRiders();
}
