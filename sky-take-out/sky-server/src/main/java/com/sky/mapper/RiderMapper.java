package com.sky.mapper;

import com.sky.entity.Rider;
import com.sky.entity.RiderLocation;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface RiderMapper {

    @Insert("insert into rider (name, phone, avatar, status, current_latitude, current_longitude, current_address, " +
            "location_update_time, create_time, update_time) " +
            "values (#{name}, #{phone}, #{avatar}, #{status}, #{currentLatitude}, #{currentLongitude}, " +
            "#{currentAddress}, #{locationUpdateTime}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Rider rider);

    @Select("select * from rider where id = #{id}")
    Rider getById(Long id);

    @Select("select * from rider where status = 1")
    List<Rider> listAvailableRiders();

    @Select("select * from rider")
    List<Rider> listAll();

    void update(Rider rider);

    @Update("update rider set current_latitude = #{currentLatitude}, current_longitude = #{currentLongitude}, " +
            "current_address = #{currentAddress}, location_update_time = #{locationUpdateTime}, " +
            "update_time = #{updateTime} where id = #{id}")
    void updateLocation(Rider rider);

    @Delete("delete from rider where id = #{id}")
    void deleteById(Long id);
}
