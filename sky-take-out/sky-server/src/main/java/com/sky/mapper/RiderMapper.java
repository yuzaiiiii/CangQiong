package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.dto.RiderPageQueryDTO;
import com.sky.entity.Rider;
import org.apache.ibatis.annotations.*;

@Mapper
public interface RiderMapper {

    @Insert("insert into rider (username, password, name, phone, sex, id_number, avatar, status, rating, completed_orders, create_time, update_time, create_user, update_user) " +
            "values (#{username}, #{password}, #{name}, #{phone}, #{sex}, #{idNumber}, #{avatar}, #{status}, #{rating}, #{completedOrders}, #{createTime}, #{updateTime}, #{createUser}, #{updateUser})")
    void insert(Rider rider);

    @Select("select * from rider where username = #{username}")
    Rider getByUsername(String username);

    @Select("select * from rider where id = #{id}")
    Rider getById(Long id);

    @Select("select * from rider where phone = #{phone}")
    Rider getByPhone(String phone);

    void update(Rider rider);

    @Update("update rider set status = #{status} where id = #{id}")
    void updateStatus(@Param("status") Integer status, @Param("id") Long id);

    Page<Rider> pageQuery(RiderPageQueryDTO riderPageQueryDTO);

    @Update("update rider set rating = #{rating}, completed_orders = #{completedOrders}, update_time = #{updateTime}, update_user = #{updateUser} where id = #{id}")
    void updateRatingAndOrders(Rider rider);
}
