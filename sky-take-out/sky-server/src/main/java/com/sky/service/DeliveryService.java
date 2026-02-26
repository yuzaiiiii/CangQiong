package com.sky.service;

import com.sky.dto.DeliveryRangeDTO;
import com.sky.dto.RiderAssignDTO;
import com.sky.dto.RiderLocationDTO;
import com.sky.vo.DeliveryInfoVO;
import com.sky.vo.OrderDeliveryVO;
import com.sky.vo.RiderLocationVO;
import com.sky.vo.RiderVO;

import java.util.List;

/**
 * 配送服务接口
 */
public interface DeliveryService {

    /**
     * 检查配送范围
     *
     * @param deliveryRangeDTO 配送范围检查参数
     * @return 配送信息
     */
    DeliveryInfoVO checkDeliveryRange(DeliveryRangeDTO deliveryRangeDTO);

    /**
     * 分配骑手
     *
     * @param riderAssignDTO 骑手分配参数
     */
    void assignRider(RiderAssignDTO riderAssignDTO);

    /**
     * 更新骑手位置
     *
     * @param riderLocationDTO 骑手位置
     */
    void updateRiderLocation(RiderLocationDTO riderLocationDTO);

    /**
     * 获取骑手实时位置
     *
     * @param orderId 订单id
     * @return 骑手位置信息
     */
    RiderLocationVO getRiderLocation(Long orderId);

    /**
     * 获取订单配送信息
     *
     * @param orderId 订单id
     * @return 配送信息
     */
    OrderDeliveryVO getOrderDeliveryInfo(Long orderId);

    /**
     * 骑手取餐
     *
     * @param orderId 订单id
     */
    void pickupOrder(Long orderId);

    /**
     * 骑手完成配送
     *
     * @param orderId 订单id
     */
    void completeDelivery(Long orderId);

    /**
     * 获取可用骑手列表
     *
     * @return 骑手列表
     */
    List<RiderVO> getAvailableRiders();

    /**
     * 根据订单ID获取推荐骑手
     *
     * @param orderId 订单id
     * @return 推荐骑手
     */
    RiderVO getRecommendedRider(Long orderId);
}
