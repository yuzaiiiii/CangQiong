package com.sky.mapper;

import com.sky.entity.Rider;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface RiderMapper {

    @Select("select * from rider where id = #{id}")
    Rider getById(Long id);

    void update(Rider rider);

    @Update("update rider set current_longitude = #{longitude}, current_latitude = #{latitude} where id = #{riderId}")
    void updateLocation(Long riderId, java.math.BigDecimal longitude, java.math.BigDecimal latitude);
}
