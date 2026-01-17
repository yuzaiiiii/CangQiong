package com.sky.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class DistanceCalculator {

    private static final double EARTH_RADIUS = 6378.137;

    private static double rad(double d) {
        return d * Math.PI / 180.0;
    }

    public static double calculateDistance(BigDecimal lat1, BigDecimal lng1, BigDecimal lat2, BigDecimal lng2) {
        if (lat1 == null || lng1 == null || lat2 == null || lng2 == null) {
            return Double.MAX_VALUE;
        }

        double latitude1 = lat1.doubleValue();
        double longitude1 = lng1.doubleValue();
        double latitude2 = lat2.doubleValue();
        double longitude2 = lng2.doubleValue();

        double radLat1 = rad(latitude1);
        double radLat2 = rad(latitude2);
        double a = radLat1 - radLat2;
        double b = rad(longitude1) - rad(longitude2);

        double s = 2 * Math.asin(Math.sqrt(Math.pow(Math.sin(a / 2), 2) +
                Math.cos(radLat1) * Math.cos(radLat2) * Math.pow(Math.sin(b / 2), 2)));
        s = s * EARTH_RADIUS;
        s = new BigDecimal(s).setScale(4, RoundingMode.HALF_UP).doubleValue();

        return s;
    }

    public static boolean isWithinRange(BigDecimal userLat, BigDecimal userLng,
                                        BigDecimal storeLat, BigDecimal storeLng, double maxDistanceKm) {
        double distance = calculateDistance(userLat, userLng, storeLat, storeLng);
        return distance <= maxDistanceKm;
    }
}
