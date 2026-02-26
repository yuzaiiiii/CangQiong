package com.sky.mapper;

import com.sky.entity.RiderLocation;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface RiderLocationMapper {

    @Insert("insert into rider_location (rider_id, latitude, longitude, address, create_time) " +
            "values (#{riderId}, #{latitude}, #{longitude}, #{address}, #{createTime})")
    void insert(RiderLocation riderLocation);

    @Select("select * from rider_location where rider_id = #{riderId} order by create_time desc limit #{limit}")
    List<RiderLocation> getRecentLocations(@Param("riderId") Long riderId, @Param("limit") int limit);

    @Select("select * from rider_location where rider_id = #{riderId} order by create_time desc limit 1")
    RiderLocation getLatestLocation(Long riderId);
}
