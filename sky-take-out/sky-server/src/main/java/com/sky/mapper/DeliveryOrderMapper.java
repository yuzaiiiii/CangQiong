package com.sky.mapper;

import com.sky.entity.DeliveryOrder;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeliveryOrderMapper {

    @Insert("insert into delivery_order (order_id, rider_id, status, delivery_distance, estimated_time, " +
            "assign_time, pickup_time, complete_time, create_time) " +
            "values (#{orderId}, #{riderId}, #{status}, #{deliveryDistance}, #{estimatedTime}, " +
            "#{assignTime}, #{pickupTime}, #{completeTime}, #{createTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(DeliveryOrder deliveryOrder);

    @Select("select * from delivery_order where order_id = #{orderId}")
    DeliveryOrder getByOrderId(Long orderId);

    @Select("select * from delivery_order where rider_id = #{riderId} and status in (1, 2)")
    List<DeliveryOrder> getActiveOrdersByRiderId(Long riderId);

    @Select("select count(*) from delivery_order where rider_id = #{riderId} and status in (1, 2)")
    Integer countActiveOrdersByRiderId(Long riderId);

    void update(DeliveryOrder deliveryOrder);

    @Update("update delivery_order set status = #{status}, pickup_time = #{pickupTime} where id = #{id}")
    void updatePickupStatus(@Param("id") Long id, @Param("status") Integer status, 
                            @Param("pickupTime") java.time.LocalDateTime pickupTime);

    @Update("update delivery_order set status = #{status}, complete_time = #{completeTime} where id = #{id}")
    void updateCompleteStatus(@Param("id") Long id, @Param("status") Integer status,
                              @Param("completeTime") java.time.LocalDateTime completeTime);
}
