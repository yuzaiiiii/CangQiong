package com.sky.mapper;

import com.sky.entity.Rider;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface RiderMapper {

    /**
     * 根据id查询骑手
     */
    @Select("select * from rider where id = #{id}")
    Rider getById(Long id);

    /**
     * 根据手机号查询骑手
     */
    @Select("select * from rider where phone = #{phone}")
    Rider getByPhone(String phone);

    /**
     * 插入骑手
     */
    @Insert("insert into rider (name, phone, password, avatar, status, create_time, update_time) " +
            "values (#{name}, #{phone}, #{password}, #{avatar}, #{status}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Rider rider);

    /**
     * 更新骑手信息
     */
    void update(Rider rider);

    /**
     * 更新骑手位置
     */
    @Update("update rider set current_lat = #{currentLat}, current_lng = #{currentLng}, " +
            "location_update_time = #{locationUpdateTime}, update_time = now() where id = #{id}")
    void updateLocation(Rider rider);

    /**
     * 更新骑手状态
     */
    @Update("update rider set status = #{status}, update_time = now() where id = #{id}")
    void updateStatus(@Param("id") Long id, @Param("status") Integer status);

    /**
     * 查询所有骑手
     */
    @Select("select * from rider where is_delete = 0")
    List<Rider> list();

    /**
     * 查询可接单的骑手(状态为接单中)
     */
    @Select("select * from rider where status = 1 and is_delete = 0")
    List<Rider> listAvailableRiders();

    /**
     * 查询配送中的骑手
     */
    @Select("select * from rider where status = 2 and is_delete = 0")
    List<Rider> listDeliveringRiders();

    /**
     * 删除骑手(逻辑删除)
     */
    @Update("update rider set is_delete = 1 where id = #{id}")
    void deleteById(Long id);
}
