package com.sky.mapper;

import com.sky.entity.Orders;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface RiderOrderMapper {

    @Select("SELECT * FROM orders WHERE status IN (3, 4) AND rider_id = #{riderId}")
    List<Orders> getAssignedOrders(Long riderId);

    @Select("SELECT * FROM orders WHERE status = 2 ORDER BY order_time ASC")
    List<Orders> getAvailableOrders();

    @Update("UPDATE orders SET rider_id = #{riderId}, rider_name = #{riderName}, " +
            "rider_phone = #{riderPhone}, rider_license_plate = #{riderLicensePlate}, " +
            "status = 3 WHERE id = #{orderId}")
    void assignRiderToOrder(Long orderId, Long riderId, String riderName, String riderPhone, String riderLicensePlate);

    @Update("UPDATE orders SET status = 4 WHERE id = #{orderId}")
    void startDelivery(Long orderId);

    @Update("UPDATE orders SET status = 5, actual_delivery_time = NOW() WHERE id = #{orderId}")
    void completeDelivery(Long orderId);
}