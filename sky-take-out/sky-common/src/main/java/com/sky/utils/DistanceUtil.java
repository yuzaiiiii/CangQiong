package com.sky.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class DistanceUtil {

    private static final double EARTH_RADIUS = 6378.137;

    private static double rad(double d) {
        return d * Math.PI / 180.0;
    }

    public static BigDecimal calculateDistance(BigDecimal lon1, BigDecimal lat1, BigDecimal lon2, BigDecimal lat2) {
        if (lon1 == null || lat1 == null || lon2 == null || lat2 == null) {
            return BigDecimal.ZERO;
        }

        double longitude1 = lon1.doubleValue();
        double latitude1 = lat1.doubleValue();
        double longitude2 = lon2.doubleValue();
        double latitude2 = lat2.doubleValue();

        double radLat1 = rad(latitude1);
        double radLat2 = rad(latitude2);
        double a = radLat1 - radLat2;
        double b = rad(longitude1) - rad(longitude2);
        double s = 2 * Math.asin(Math.sqrt(Math.pow(Math.sin(a / 2), 2)
                + Math.cos(radLat1) * Math.cos(radLat2)
                * Math.pow(Math.sin(b / 2), 2)));
        s = s * EARTH_RADIUS;
        return BigDecimal.valueOf(s).setScale(2, RoundingMode.HALF_UP);
    }

    public static int calculateEstimatedTime(BigDecimal distance, BigDecimal averageSpeed) {
        if (distance == null || averageSpeed == null || averageSpeed.compareTo(BigDecimal.ZERO) <= 0) {
            return 0;
        }
        BigDecimal hours = distance.divide(averageSpeed, 2, RoundingMode.HALF_UP);
        return hours.multiply(BigDecimal.valueOf(60)).intValue();
    }

    public static int calculateEstimatedTime(BigDecimal distance) {
        return calculateEstimatedTime(distance, BigDecimal.valueOf(20));
    }
}
