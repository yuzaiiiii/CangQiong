package com.sky.mapper;

import com.sky.entity.RiderOrder;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface RiderOrderMapper {

    /**
     * 插入骑手订单关联
     */
    @Insert("insert into rider_order (rider_id, order_id, merchant_lat, merchant_lng, user_lat, user_lng, " +
            "delivery_distance, estimated_time, accept_time, create_time, update_time) " +
            "values (#{riderId}, #{orderId}, #{merchantLat}, #{merchantLng}, #{userLat}, #{userLng}, " +
            "#{deliveryDistance}, #{estimatedTime}, #{acceptTime}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(RiderOrder riderOrder);

    /**
     * 根据订单id查询
     */
    @Select("select * from rider_order where order_id = #{orderId}")
    RiderOrder getByOrderId(Long orderId);

    /**
     * 根据骑手id查询当前配送订单
     */
    @Select("select * from rider_order where rider_id = #{riderId} and delivery_time is null")
    List<RiderOrder> getCurrentOrdersByRiderId(Long riderId);

    /**
     * 更新取餐时间
     */
    @Update("update rider_order set pickup_time = now(), update_time = now() where order_id = #{orderId}")
    void updatePickupTime(Long orderId);

    /**
     * 更新送达时间
     */
    @Update("update rider_order set delivery_time = now(), update_time = now() where order_id = #{orderId}")
    void updateDeliveryTime(Long orderId);

    /**
     * 查询骑手的订单数量
     */
    @Select("select count(*) from rider_order where rider_id = #{riderId} and delivery_time is null")
    Integer countCurrentOrdersByRiderId(Long riderId);
}
