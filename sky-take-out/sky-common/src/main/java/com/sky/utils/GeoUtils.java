package com.sky.utils;

import lombok.extern.slf4j.Slf4j;

/**
 * 地理位置计算工具类
 */
@Slf4j
public class GeoUtils {

    private static final double EARTH_RADIUS = 6371.0;

    private static final double MAX_DELIVERY_DISTANCE = 5.0;

    private static final double AVERAGE_DELIVERY_SPEED = 20.0;

    private static final double PICKUP_TIME_MINUTES = 5.0;

    private GeoUtils() {
    }

    /**
     * 计算两点之间的距离（单位：公里）
     * 使用Haversine公式计算球面距离
     *
     * @param lat1 第一个点的纬度
     * @param lon1 第一个点的经度
     * @param lat2 第二个点的纬度
     * @param lon2 第二个点的经度
     * @return 两点之间的距离（公里）
     */
    public static double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);
        
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
        
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        
        return EARTH_RADIUS * c;
    }

    /**
     * 判断是否在配送范围内
     *
     * @param distance 距离（公里）
     * @return 是否在配送范围内
     */
    public static boolean isWithinDeliveryRange(double distance) {
        return distance <= MAX_DELIVERY_DISTANCE;
    }

    /**
     * 计算预计配送时间（分钟）
     * 基于距离和平均配送速度计算
     *
     * @param distance 距离（公里）
     * @return 预计配送时间（分钟）
     */
    public static int calculateEstimatedDeliveryTime(double distance) {
        double travelTime = (distance / AVERAGE_DELIVERY_SPEED) * 60;
        return (int) Math.ceil(travelTime + PICKUP_TIME_MINUTES);
    }

    /**
     * 计算剩余配送时间（分钟）
     * 基于剩余距离和当前骑手位置计算
     *
     * @param remainingDistance 剩余距离（公里）
     * @return 剩余配送时间（分钟）
     */
    public static int calculateRemainingTime(double remainingDistance) {
        double travelTime = (remainingDistance / AVERAGE_DELIVERY_SPEED) * 60;
        return (int) Math.ceil(travelTime);
    }

    /**
     * 获取最大配送距离
     *
     * @return 最大配送距离（公里）
     */
    public static double getMaxDeliveryDistance() {
        return MAX_DELIVERY_DISTANCE;
    }
}
