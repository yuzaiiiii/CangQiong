package com.sky.service;

import com.sky.vo.RiderLocationVO;

import java.math.BigDecimal;

/**
 * 骑手位置服务接口(基于Redis实现实时位置存储)
 */
public interface RiderLocationService {

    /**
     * 更新骑手位置到Redis
     *
     * @param riderId   骑手id
     * @param latitude  纬度
     * @param longitude 经度
     */
    void updateLocation(Long riderId, BigDecimal latitude, BigDecimal longitude);

    /**
     * 从Redis获取骑手位置
     *
     * @param riderId 骑手id
     * @return 骑手位置
     */
    RiderLocationVO getLocation(Long riderId);

    /**
     * 删除骑手位置
     *
     * @param riderId 骑手id
     */
    void removeLocation(Long riderId);

    /**
     * 获取订单对应的骑手位置
     *
     * @param orderId 订单id
     * @return 骑手位置
     */
    RiderLocationVO getLocationByOrderId(Long orderId);
}
