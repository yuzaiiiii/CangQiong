package com.sky.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * 距离计算工具类
 */
public class DistanceUtil {

    //地球半径(公里)
    private static final double EARTH_RADIUS = 6371.0;

    //默认配送范围(公里)
    public static final BigDecimal DEFAULT_DELIVERY_RANGE = new BigDecimal("5.0");

    //平均配送速度(公里/小时)
    public static final BigDecimal AVERAGE_SPEED = new BigDecimal("25.0");

    //准备时间(分钟)
    public static final int PREPARATION_TIME = 15;

    /**
     * 计算两点之间的距离(使用Haversine公式)
     *
     * @param lat1 点1纬度
     * @param lng1 点1经度
     * @param lat2 点2纬度
     * @param lng2 点2经度
     * @return 距离(公里)
     */
    public static BigDecimal calculateDistance(BigDecimal lat1, BigDecimal lng1, BigDecimal lat2, BigDecimal lng2) {
        if (lat1 == null || lng1 == null || lat2 == null || lng2 == null) {
            return BigDecimal.ZERO;
        }

        double lat1Rad = Math.toRadians(lat1.doubleValue());
        double lat2Rad = Math.toRadians(lat2.doubleValue());
        double lng1Rad = Math.toRadians(lng1.doubleValue());
        double lng2Rad = Math.toRadians(lng2.doubleValue());

        double dLat = lat2Rad - lat1Rad;
        double dLng = lng2Rad - lng1Rad;

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(lat1Rad) * Math.cos(lat2Rad) *
                        Math.sin(dLng / 2) * Math.sin(dLng / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        double distance = EARTH_RADIUS * c;

        return BigDecimal.valueOf(distance).setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * 计算配送时间
     *
     * @param distance 距离(公里)
     * @return 预计配送时间(分钟)
     */
    public static Integer calculateDeliveryTime(BigDecimal distance) {
        if (distance == null || distance.compareTo(BigDecimal.ZERO) <= 0) {
            return PREPARATION_TIME;
        }

        //配送时间 = 准备时间 + 距离/速度 * 60
        BigDecimal deliveryTime = distance.divide(AVERAGE_SPEED, 2, RoundingMode.HALF_UP)
                .multiply(new BigDecimal("60"));

        int totalTime = PREPARATION_TIME + deliveryTime.intValue();

        //最少30分钟
        return Math.max(totalTime, 30);
    }

    /**
     * 计算剩余配送时间
     *
     * @param remainingDistance 剩余距离(公里)
     * @return 剩余时间(分钟)
     */
    public static Integer calculateRemainingTime(BigDecimal remainingDistance) {
        if (remainingDistance == null || remainingDistance.compareTo(BigDecimal.ZERO) <= 0) {
            return 0;
        }

        BigDecimal remainingTime = remainingDistance.divide(AVERAGE_SPEED, 2, RoundingMode.HALF_UP)
                .multiply(new BigDecimal("60"));

        return remainingTime.intValue();
    }

    /**
     * 检查是否在配送范围内
     *
     * @param distance 距离(公里)
     * @param range    配送范围(公里)
     * @return true在范围内，false超出范围
     */
    public static boolean isInDeliveryRange(BigDecimal distance, BigDecimal range) {
        if (distance == null || range == null) {
            return false;
        }
        return distance.compareTo(range) <= 0;
    }

    /**
     * 检查是否在默认配送范围内(5公里)
     *
     * @param distance 距离(公里)
     * @return true在范围内，false超出范围
     */
    public static boolean isInDefaultRange(BigDecimal distance) {
        return isInDeliveryRange(distance, DEFAULT_DELIVERY_RANGE);
    }
}
