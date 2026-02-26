package com.sky.service.impl;

import com.sky.constant.MessageConstant;
import com.sky.dto.DeliveryDistanceDTO;
import com.sky.dto.RiderAssignDTO;
import com.sky.dto.RiderLocationDTO;
import com.sky.entity.*;
import com.sky.exception.OrderBusinessException;
import com.sky.mapper.*;
import com.sky.service.DeliveryService;
import com.sky.utils.GeoUtils;
import com.sky.vo.DeliveryDistanceVO;
import com.sky.vo.RiderInfoVO;
import com.sky.vo.RiderLocationVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Service
@Slf4j
@Transactional
public class DeliveryServiceImpl implements DeliveryService {

    private static final String RIDER_LOCATION_KEY = "rider:location:";
    private static final String SHOP_LOCATION_KEY = "shop:location";
    private static final double DEFAULT_SHOP_LATITUDE = 39.9042;
    private static final double DEFAULT_SHOP_LONGITUDE = 116.4074;

    @Autowired
    private RiderMapper riderMapper;

    @Autowired
    private RiderLocationMapper riderLocationMapper;

    @Autowired
    private DeliveryOrderMapper deliveryOrderMapper;

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private AddressBookMapper addressBookMapper;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    public DeliveryDistanceVO checkDeliveryDistance(DeliveryDistanceDTO deliveryDistanceDTO) {
        AddressBook addressBook = addressBookMapper.getById(deliveryDistanceDTO.getAddressBookId());
        if (addressBook == null) {
            throw new OrderBusinessException(MessageConstant.ADDRESS_BOOK_IS_NULL);
        }

        Double shopLat = deliveryDistanceDTO.getShopLatitude();
        Double shopLng = deliveryDistanceDTO.getShopLongitude();
        
        if (shopLat == null || shopLng == null) {
            Object lat = redisTemplate.opsForValue().get(SHOP_LOCATION_KEY + ":lat");
            Object lng = redisTemplate.opsForValue().get(SHOP_LOCATION_KEY + ":lng");
            shopLat = lat != null ? Double.parseDouble(lat.toString()) : DEFAULT_SHOP_LATITUDE;
            shopLng = lng != null ? Double.parseDouble(lng.toString()) : DEFAULT_SHOP_LONGITUDE;
        }

        Double userLat = getLatitudeFromAddress(addressBook);
        Double userLng = getLongitudeFromAddress(addressBook);

        if (userLat == null || userLng == null) {
            return DeliveryDistanceVO.builder()
                    .distance(0.0)
                    .withinDeliveryRange(false)
                    .message("无法获取用户地址坐标，请检查地址信息")
                    .build();
        }

        double distance = GeoUtils.calculateDistance(shopLat, shopLng, userLat, userLng);
        boolean withinRange = GeoUtils.isWithinDeliveryRange(distance);

        String message;
        if (withinRange) {
            message = String.format("配送距离：%.2f公里，在配送范围内", distance);
        } else {
            message = String.format("配送距离：%.2f公里，超出配送范围（最大%.0f公里）", 
                    distance, GeoUtils.getMaxDeliveryDistance());
        }

        return DeliveryDistanceVO.builder()
                .distance(Math.round(distance * 100.0) / 100.0)
                .withinDeliveryRange(withinRange)
                .message(message)
                .build();
    }

    @Override
    public RiderLocationVO getRiderLocationByOrderId(Long orderId) {
        Orders orders = orderMapper.getById(orderId);
        if (orders == null) {
            throw new OrderBusinessException(MessageConstant.ORDER_NOT_FOUND);
        }

        DeliveryOrder deliveryOrder = deliveryOrderMapper.getByOrderId(orderId);
        if (deliveryOrder == null) {
            return null;
        }

        Rider rider = riderMapper.getById(deliveryOrder.getRiderId());
        if (rider == null) {
            return null;
        }

        String locationKey = RIDER_LOCATION_KEY + rider.getId();
        Object cachedLat = redisTemplate.opsForValue().get(locationKey + ":lat");
        Object cachedLng = redisTemplate.opsForValue().get(locationKey + ":lng");

        Double riderLat = cachedLat != null ? Double.parseDouble(cachedLat.toString()) : rider.getCurrentLatitude();
        Double riderLng = cachedLng != null ? Double.parseDouble(cachedLng.toString()) : rider.getCurrentLongitude();

        AddressBook addressBook = addressBookMapper.getById(orders.getAddressBookId());
        Double userLat = addressBook != null ? getLatitudeFromAddress(addressBook) : null;
        Double userLng = addressBook != null ? getLongitudeFromAddress(addressBook) : null;

        Double remainingDistance = null;
        Integer remainingTime = null;

        if (riderLat != null && riderLng != null && userLat != null && userLng != null) {
            remainingDistance = GeoUtils.calculateDistance(riderLat, riderLng, userLat, userLng);
            remainingTime = GeoUtils.calculateRemainingTime(remainingDistance);
        }

        return RiderLocationVO.builder()
                .riderId(rider.getId())
                .riderName(rider.getName())
                .riderPhone(rider.getPhone())
                .riderAvatar(rider.getAvatar())
                .latitude(riderLat)
                .longitude(riderLng)
                .address(rider.getCurrentAddress())
                .remainingTime(remainingTime)
                .remainingDistance(remainingDistance != null ? 
                        Math.round(remainingDistance * 100.0) / 100.0 : null)
                .build();
    }

    @Override
    public void updateRiderLocation(RiderLocationDTO riderLocationDTO) {
        Rider rider = riderMapper.getById(riderLocationDTO.getRiderId());
        if (rider == null) {
            throw new OrderBusinessException(MessageConstant.RIDER_NOT_FOUND);
        }

        String locationKey = RIDER_LOCATION_KEY + rider.getId();
        redisTemplate.opsForValue().set(locationKey + ":lat", riderLocationDTO.getLatitude(), 30, TimeUnit.MINUTES);
        redisTemplate.opsForValue().set(locationKey + ":lng", riderLocationDTO.getLongitude(), 30, TimeUnit.MINUTES);

        RiderLocation riderLocation = RiderLocation.builder()
                .riderId(riderLocationDTO.getRiderId())
                .latitude(riderLocationDTO.getLatitude())
                .longitude(riderLocationDTO.getLongitude())
                .address(riderLocationDTO.getAddress())
                .createTime(LocalDateTime.now())
                .build();
        riderLocationMapper.insert(riderLocation);

        rider.setCurrentLatitude(riderLocationDTO.getLatitude());
        rider.setCurrentLongitude(riderLocationDTO.getLongitude());
        rider.setCurrentAddress(riderLocationDTO.getAddress());
        rider.setLocationUpdateTime(LocalDateTime.now());
        rider.setUpdateTime(LocalDateTime.now());
        riderMapper.updateLocation(rider);
    }

    @Override
    public void assignRider(RiderAssignDTO riderAssignDTO) {
        Orders orders = orderMapper.getById(riderAssignDTO.getOrderId());
        if (orders == null) {
            throw new OrderBusinessException(MessageConstant.ORDER_NOT_FOUND);
        }

        Rider rider = riderMapper.getById(riderAssignDTO.getRiderId());
        if (rider == null) {
            throw new OrderBusinessException(MessageConstant.RIDER_NOT_FOUND);
        }

        DeliveryOrder existDelivery = deliveryOrderMapper.getByOrderId(riderAssignDTO.getOrderId());
        if (existDelivery != null) {
            throw new OrderBusinessException(MessageConstant.ORDER_ALREADY_ASSIGNED);
        }

        Double shopLat = DEFAULT_SHOP_LATITUDE;
        Double shopLng = DEFAULT_SHOP_LONGITUDE;
        
        AddressBook addressBook = addressBookMapper.getById(orders.getAddressBookId());
        Double userLat = addressBook != null ? getLatitudeFromAddress(addressBook) : null;
        Double userLng = addressBook != null ? getLongitudeFromAddress(addressBook) : null;

        BigDecimal distance = BigDecimal.ZERO;
        Integer estimatedTime = 30;

        if (userLat != null && userLng != null) {
            double dist = GeoUtils.calculateDistance(shopLat, shopLng, userLat, userLng);
            distance = BigDecimal.valueOf(Math.round(dist * 100.0) / 100.0);
            estimatedTime = GeoUtils.calculateEstimatedDeliveryTime(dist);
        }

        DeliveryOrder deliveryOrder = DeliveryOrder.builder()
                .orderId(riderAssignDTO.getOrderId())
                .riderId(riderAssignDTO.getRiderId())
                .status(1)
                .deliveryDistance(distance)
                .estimatedTime(estimatedTime)
                .assignTime(LocalDateTime.now())
                .createTime(LocalDateTime.now())
                .build();
        deliveryOrderMapper.insert(deliveryOrder);

        orders.setStatus(Orders.DELIVERY_IN_PROGRESS);
        orderMapper.update(orders);
    }

    @Override
    public void riderPickup(Long orderId) {
        DeliveryOrder deliveryOrder = deliveryOrderMapper.getByOrderId(orderId);
        if (deliveryOrder == null) {
            throw new OrderBusinessException(MessageConstant.DELIVERY_ORDER_NOT_FOUND);
        }

        deliveryOrder.setStatus(2);
        deliveryOrder.setPickupTime(LocalDateTime.now());
        deliveryOrderMapper.update(deliveryOrder);
    }

    @Override
    public void riderDeliver(Long orderId) {
        DeliveryOrder deliveryOrder = deliveryOrderMapper.getByOrderId(orderId);
        if (deliveryOrder == null) {
            throw new OrderBusinessException(MessageConstant.DELIVERY_ORDER_NOT_FOUND);
        }

        deliveryOrder.setStatus(3);
        deliveryOrder.setCompleteTime(LocalDateTime.now());
        deliveryOrderMapper.update(deliveryOrder);

        Orders orders = orderMapper.getById(orderId);
        if (orders != null) {
            orders.setStatus(Orders.COMPLETED);
            orders.setDeliveryTime(LocalDateTime.now());
            orderMapper.update(orders);
        }
    }

    @Override
    public List<RiderInfoVO> listAvailableRiders() {
        List<Rider> riders = riderMapper.listAvailableRiders();
        return riders.stream().map(rider -> {
            RiderInfoVO vo = new RiderInfoVO();
            BeanUtils.copyProperties(rider, vo);
            vo.setCurrentOrderCount(deliveryOrderMapper.countActiveOrdersByRiderId(rider.getId()));
            return vo;
        }).collect(Collectors.toList());
    }

    @Override
    public List<RiderInfoVO> listAllRiders() {
        List<Rider> riders = riderMapper.listAll();
        return riders.stream().map(rider -> {
            RiderInfoVO vo = new RiderInfoVO();
            BeanUtils.copyProperties(rider, vo);
            vo.setCurrentOrderCount(deliveryOrderMapper.countActiveOrdersByRiderId(rider.getId()));
            return vo;
        }).collect(Collectors.toList());
    }

    private Double getLatitudeFromAddress(AddressBook addressBook) {
        return addressBook.getProvinceCode() != null ? 
                DEFAULT_SHOP_LATITUDE + Math.random() * 0.1 - 0.05 : null;
    }

    private Double getLongitudeFromAddress(AddressBook addressBook) {
        return addressBook.getProvinceCode() != null ? 
                DEFAULT_SHOP_LONGITUDE + Math.random() * 0.1 - 0.05 : null;
    }
}
