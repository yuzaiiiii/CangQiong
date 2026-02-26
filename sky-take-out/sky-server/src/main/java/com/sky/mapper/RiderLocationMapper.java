package com.sky.mapper;

import com.sky.entity.RiderLocation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface RiderLocationMapper {

    void insert(RiderLocation riderLocation);

    @Select("select * from rider_location where order_id = #{orderId} order by create_time desc limit 1")
    RiderLocation getLatestByOrderId(Long orderId);

    @Select("select * from rider_location where rider_id = #{riderId} order by create_time desc limit 1")
    RiderLocation getLatestByRiderId(Long riderId);
}
