package com.sky.service.impl;

import com.sky.constant.MessageConstant;
import com.sky.dto.DeliveryRangeDTO;
import com.sky.dto.RiderAssignDTO;
import com.sky.dto.RiderLocationDTO;
import com.sky.entity.*;
import com.sky.exception.OrderBusinessException;
import com.sky.mapper.*;
import com.sky.service.DeliveryService;
import com.sky.utils.DistanceUtil;
import com.sky.vo.DeliveryInfoVO;
import com.sky.vo.OrderDeliveryVO;
import com.sky.vo.RiderLocationVO;
import com.sky.vo.RiderVO;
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
public class DeliveryServiceImpl implements DeliveryService {

    @Autowired
    private RiderMapper riderMapper;

    @Autowired
    private RiderOrderMapper riderOrderMapper;

    @Autowired
    private ShopMapper shopMapper;

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private AddressBookMapper addressBookMapper;

    @Autowired
    private RiderLocationService riderLocationService;

    /**
     * 检查配送范围
     */
    @Override
    public DeliveryInfoVO checkDeliveryRange(DeliveryRangeDTO deliveryRangeDTO) {
        //计算用户地址与商家的距离
        BigDecimal distance = DistanceUtil.calculateDistance(
                deliveryRangeDTO.getMerchantLat(),
                deliveryRangeDTO.getMerchantLng(),
                deliveryRangeDTO.getUserLat(),
                deliveryRangeDTO.getUserLng()
        );

        //获取店铺配送范围
        Shop shop = shopMapper.getDefaultShop();
        BigDecimal deliveryRange = (shop != null && shop.getDeliveryRange() != null)
                ? shop.getDeliveryRange()
                : DistanceUtil.DEFAULT_DELIVERY_RANGE;

        //检查是否超出配送范围
        boolean outOfRange = distance.compareTo(deliveryRange) > 0;

        //计算预计配送时间
        Integer estimatedTime = DistanceUtil.calculateDeliveryTime(distance);

        //计算配送费(基础配送费3元，每公里加1元)
        BigDecimal baseFee = new BigDecimal("3.00");
        BigDecimal additionalFee = distance.multiply(new BigDecimal("1.00"));
        BigDecimal deliveryFee = baseFee.add(additionalFee).setScale(2, BigDecimal.ROUND_HALF_UP);

        String message = outOfRange
                ? "超出配送范围，无法配送"
                : String.format("距离%.2f公里，预计%d分钟送达", distance, estimatedTime);

        return DeliveryInfoVO.builder()
                .outOfRange(outOfRange)
                .distance(distance)
                .estimatedTime(estimatedTime)
                .deliveryFee(deliveryFee)
                .message(message)
                .build();
    }

    /**
     * 分配骑手
     */
    @Override
    @Transactional
    public void assignRider(RiderAssignDTO riderAssignDTO) {
        //检查骑手是否存在
        Rider rider = riderMapper.getById(riderAssignDTO.getRiderId());
        if (rider == null) {
            throw new OrderBusinessException("骑手不存在");
        }

        //检查订单是否存在
        Orders order = orderMapper.getById(riderAssignDTO.getOrderId());
        if (order == null) {
            throw new OrderBusinessException(MessageConstant.ORDER_NOT_FOUND);
        }

        //计算配送距离
        BigDecimal distance = DistanceUtil.calculateDistance(
                riderAssignDTO.getMerchantLat(),
                riderAssignDTO.getMerchantLng(),
                riderAssignDTO.getUserLat(),
                riderAssignDTO.getUserLng()
        );

        //计算预计配送时间
        Integer estimatedTime = DistanceUtil.calculateDeliveryTime(distance);

        //创建骑手订单关联
        RiderOrder riderOrder = RiderOrder.builder()
                .riderId(riderAssignDTO.getRiderId())
                .orderId(riderAssignDTO.getOrderId())
                .merchantLat(riderAssignDTO.getMerchantLat())
                .merchantLng(riderAssignDTO.getMerchantLng())
                .userLat(riderAssignDTO.getUserLat())
                .userLng(riderAssignDTO.getUserLng())
                .deliveryDistance(distance)
                .estimatedTime(estimatedTime)
                .acceptTime(LocalDateTime.now())
                .createTime(LocalDateTime.now())
                .updateTime(LocalDateTime.now())
                .build();

        riderOrderMapper.insert(riderOrder);

        //更新骑手状态为配送中
        riderMapper.updateStatus(riderAssignDTO.getRiderId(), 2);

        //更新订单状态为已接单
        Orders updateOrder = new Orders();
        updateOrder.setId(riderAssignDTO.getOrderId());
        updateOrder.setStatus(Orders.CONFIRMED);
        orderMapper.update(updateOrder);

        log.info("订单{}已分配给骑手{}", riderAssignDTO.getOrderId(), riderAssignDTO.getRiderId());
    }

    /**
     * 更新骑手位置
     */
    @Override
    public void updateRiderLocation(RiderLocationDTO riderLocationDTO) {
        Rider rider = riderMapper.getById(riderLocationDTO.getRiderId());
        if (rider == null) {
            throw new OrderBusinessException("骑手不存在");
        }

        rider.setCurrentLat(riderLocationDTO.getLatitude());
        rider.setCurrentLng(riderLocationDTO.getLongitude());
        rider.setLocationUpdateTime(LocalDateTime.now());

        //更新到数据库
        riderMapper.updateLocation(rider);

        //更新到Redis(用于实时获取)
        riderLocationService.updateLocation(
                riderLocationDTO.getRiderId(),
                riderLocationDTO.getLatitude(),
                riderLocationDTO.getLongitude()
        );

        log.info("骑手{}位置已更新: {}, {}",
                riderLocationDTO.getRiderId(),
                riderLocationDTO.getLatitude(),
                riderLocationDTO.getLongitude());
    }

    /**
     * 获取骑手实时位置
     */
    @Override
    public RiderLocationVO getRiderLocation(Long orderId) {
        //优先从Redis获取实时位置
        RiderLocationVO locationVO = riderLocationService.getLocationByOrderId(orderId);
        if (locationVO != null) {
            return locationVO;
        }

        //Redis中没有，从数据库获取
        RiderOrder riderOrder = riderOrderMapper.getByOrderId(orderId);
        if (riderOrder == null) {
            return null;
        }

        Rider rider = riderMapper.getById(riderOrder.getRiderId());
        if (rider == null) {
            return null;
        }

        return RiderLocationVO.builder()
                .riderId(rider.getId())
                .riderName(rider.getName())
                .riderPhone(rider.getPhone())
                .latitude(rider.getCurrentLat())
                .longitude(rider.getCurrentLng())
                .updateTime(rider.getLocationUpdateTime())
                .build();
    }

    /**
     * 获取订单配送信息
     */
    @Override
    public OrderDeliveryVO getOrderDeliveryInfo(Long orderId) {
        //获取订单信息
        Orders order = orderMapper.getById(orderId);
        if (order == null) {
            throw new OrderBusinessException(MessageConstant.ORDER_NOT_FOUND);
        }

        //获取骑手订单关联
        RiderOrder riderOrder = riderOrderMapper.getByOrderId(orderId);

        OrderDeliveryVO.OrderDeliveryVOBuilder builder = OrderDeliveryVO.builder()
                .orderId(orderId)
                .orderStatus(order.getStatus())
                .userAddress(order.getAddress());

        if (riderOrder != null) {
            //获取骑手信息
            Rider rider = riderMapper.getById(riderOrder.getRiderId());

            //获取骑手实时位置
            RiderLocationVO riderLocation = getRiderLocation(orderId);

            //计算剩余距离和时间
            BigDecimal remainingDistance = BigDecimal.ZERO;
            Integer remainingTime = 0;
            Integer deliveryProgress = 1;

            if (riderOrder.getPickupTime() == null) {
                //未取餐，计算骑手到商家的距离
                if (rider != null && rider.getCurrentLat() != null) {
                    remainingDistance = DistanceUtil.calculateDistance(
                            rider.getCurrentLat(), rider.getCurrentLng(),
                            riderOrder.getMerchantLat(), riderOrder.getMerchantLng()
                    );
                }
                deliveryProgress = 1;
            } else if (riderOrder.getDeliveryTime() == null) {
                //已取餐，计算骑手到用户的距离
                if (rider != null && rider.getCurrentLat() != null) {
                    remainingDistance = DistanceUtil.calculateDistance(
                            rider.getCurrentLat(), rider.getCurrentLng(),
                            riderOrder.getUserLat(), riderOrder.getUserLng()
                    );
                }
                deliveryProgress = 3;

                //如果距离小于0.5公里，显示即将到达
                if (remainingDistance.compareTo(new BigDecimal("0.5")) < 0) {
                    deliveryProgress = 4;
                }
            }

            remainingTime = DistanceUtil.calculateRemainingTime(remainingDistance);

            //计算预计送达时间
            LocalDateTime estimatedArrivalTime = LocalDateTime.now().plusMinutes(remainingTime);

            builder.riderInfo(riderLocation)
                    .riderLocation(riderLocation)
                    .remainingDistance(remainingDistance)
                    .remainingTime(remainingTime)
                    .deliveryProgress(deliveryProgress)
                    .estimatedArrivalTime(estimatedArrivalTime);
        }

        return builder.build();
    }

    /**
     * 骑手取餐
     */
    @Override
    @Transactional
    public void pickupOrder(Long orderId) {
        //更新取餐时间
        riderOrderMapper.updatePickupTime(orderId);

        //更新订单状态为派送中
        Orders order = new Orders();
        order.setId(orderId);
        order.setStatus(Orders.DELIVERY_IN_PROGRESS);
        orderMapper.update(order);

        log.info("订单{}骑手已取餐", orderId);
    }

    /**
     * 骑手完成配送
     */
    @Override
    @Transactional
    public void completeDelivery(Long orderId) {
        //更新送达时间
        riderOrderMapper.updateDeliveryTime(orderId);

        //更新订单状态为已完成
        Orders order = new Orders();
        order.setId(orderId);
        order.setStatus(Orders.COMPLETED);
        order.setDeliveryTime(LocalDateTime.now());
        orderMapper.update(order);

        //获取骑手订单关联
        RiderOrder riderOrder = riderOrderMapper.getByOrderId(orderId);
        if (riderOrder != null) {
            //检查骑手是否还有其他配送中的订单
            Integer currentOrderCount = riderOrderMapper.countCurrentOrdersByRiderId(riderOrder.getRiderId());
            if (currentOrderCount == 0) {
                //没有则更新骑手状态为接单中
                riderMapper.updateStatus(riderOrder.getRiderId(), 1);
            }
        }

        log.info("订单{}配送完成", orderId);
    }

    /**
     * 获取可用骑手列表
     */
    @Override
    public List<RiderVO> getAvailableRiders() {
        List<Rider> riders = riderMapper.listAvailableRiders();
        List<RiderVO> riderVOList = new ArrayList<>();

        for (Rider rider : riders) {
            RiderVO riderVO = new RiderVO();
            BeanUtils.copyProperties(rider, riderVO);

            //查询当前订单数
            Integer currentOrderCount = riderOrderMapper.countCurrentOrdersByRiderId(rider.getId());
            riderVO.setCurrentOrderCount(currentOrderCount);

            riderVOList.add(riderVO);
        }

        return riderVOList;
    }

    /**
     * 根据订单ID获取推荐骑手
     */
    @Override
    public RiderVO getRecommendedRider(Long orderId) {
        //获取订单信息
        Orders order = orderMapper.getById(orderId);
        if (order == null) {
            return null;
        }

        //获取商家信息(默认店铺)
        Shop shop = shopMapper.getDefaultShop();
        if (shop == null || shop.getLatitude() == null) {
            return null;
        }

        //获取用户地址
        AddressBook addressBook = addressBookMapper.getById(order.getAddressBookId());
        if (addressBook == null) {
            return null;
        }

        //获取可用骑手
        List<RiderVO> availableRiders = getAvailableRiders();
        if (availableRiders.isEmpty()) {
            return null;
        }

        //简单推荐：返回订单数最少的骑手
        RiderVO recommendedRider = availableRiders.get(0);
        for (RiderVO rider : availableRiders) {
            if (rider.getCurrentOrderCount() < recommendedRider.getCurrentOrderCount()) {
                recommendedRider = rider;
            }
        }

        return recommendedRider;
    }
}
