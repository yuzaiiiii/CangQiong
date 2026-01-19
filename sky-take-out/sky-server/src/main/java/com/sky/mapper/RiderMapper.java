package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.dto.RiderDTO;
import com.sky.entity.Rider;
import com.sky.enumeration.OperationType;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface RiderMapper {

    @Select("select * from rider where username = #{username}")
    Rider getByUsername(String username);

    @Insert("insert into rider (name, username, password, phone, sex, id_number, vehicle_type, vehicle_number, status, order_count, completed_orders, create_time, update_time, create_user, update_user) " +
            "values " +
            "(#{name},#{username},#{password},#{phone},#{sex},#{idNumber},#{vehicleType},#{vehicleNumber},#{status},0,0,#{createTime},#{updateTime},#{createUser},#{updateUser})")
    @AutoFill(value = OperationType.INSERT)
    void insert(Rider rider);

    Page<Rider> pageQuery(RiderDTO riderDTO);

    @AutoFill(value = OperationType.UPDATE)
    void update(Rider rider);

    @Select("select * from rider where id = #{id}")
    Rider getById(Long id);

    @Select("select * from rider where status = 1")
    Page<Rider> getAvailableRiders();
}
