package com.sky.service.impl;

import com.sky.entity.Rider;
import com.sky.mapper.RiderMapper;
import com.sky.mapper.RiderOrderMapper;
import com.sky.service.RiderLocationService;
import com.sky.vo.RiderLocationVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class RiderLocationServiceImpl implements RiderLocationService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    private RiderMapper riderMapper;

    @Autowired
    private RiderOrderMapper riderOrderMapper;

    private static final String RIDER_LOCATION_KEY = "rider:location:";
    private static final long LOCATION_EXPIRE_MINUTES = 30;

    /**
     * 更新骑手位置到Redis
     */
    @Override
    public void updateLocation(Long riderId, BigDecimal latitude, BigDecimal longitude) {
        String key = RIDER_LOCATION_KEY + riderId;

        RiderLocationVO locationVO = RiderLocationVO.builder()
                .riderId(riderId)
                .latitude(latitude)
                .longitude(longitude)
                .updateTime(LocalDateTime.now())
                .build();

        //获取骑手信息补充
        Rider rider = riderMapper.getById(riderId);
        if (rider != null) {
            locationVO.setRiderName(rider.getName());
            locationVO.setRiderPhone(rider.getPhone());
        }

        redisTemplate.opsForValue().set(key, locationVO, LOCATION_EXPIRE_MINUTES, TimeUnit.MINUTES);
        log.info("骑手{}位置已更新到Redis: {}, {}", riderId, latitude, longitude);
    }

    /**
     * 从Redis获取骑手位置
     */
    @Override
    public RiderLocationVO getLocation(Long riderId) {
        String key = RIDER_LOCATION_KEY + riderId;
        Object locationObj = redisTemplate.opsForValue().get(key);

        if (locationObj == null) {
            //Redis中没有，从数据库获取
            Rider rider = riderMapper.getById(riderId);
            if (rider != null && rider.getCurrentLat() != null) {
                return RiderLocationVO.builder()
                        .riderId(riderId)
                        .riderName(rider.getName())
                        .riderPhone(rider.getPhone())
                        .latitude(rider.getCurrentLat())
                        .longitude(rider.getCurrentLng())
                        .updateTime(rider.getLocationUpdateTime())
                        .build();
            }
            return null;
        }

        return (RiderLocationVO) locationObj;
    }

    /**
     * 删除骑手位置
     */
    @Override
    public void removeLocation(Long riderId) {
        String key = RIDER_LOCATION_KEY + riderId;
        redisTemplate.delete(key);
        log.info("骑手{}位置已从Redis删除", riderId);
    }

    /**
     * 获取订单对应的骑手位置
     */
    @Override
    public RiderLocationVO getLocationByOrderId(Long orderId) {
        //获取骑手订单关联
        var riderOrder = riderOrderMapper.getByOrderId(orderId);
        if (riderOrder == null) {
            return null;
        }

        return getLocation(riderOrder.getRiderId());
    }
}
