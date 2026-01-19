package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.dto.RiderPageQueryDTO;
import com.sky.entity.Rider;
import com.sky.enumeration.OperationType;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface RiderMapper {

    @Select("select * from rider where username = #{username}")
    Rider getByUsername(String username);

    @Insert("insert into rider (name, username, password, phone, sex, id_number, license_plate, vehicle_type, status, rating, create_time, update_time, create_user, update_user) " +
            "values " +
            "(#{name},#{username},#{password},#{phone},#{sex},#{idNumber},#{licensePlate},#{vehicleType},#{status},#{rating},#{createTime},#{updateTime},#{createUser},#{updateUser})")
    @AutoFill(value = OperationType.INSERT)
    void insert(Rider rider);

    Page<Rider> pageQuery(RiderPageQueryDTO riderPageQueryDTO);

    @AutoFill(value = OperationType.UPDATE)
    void update(Rider rider);

    @Select("select * from rider where id = #{id}")
    Rider getById(Long id);

    @Select("select * from rider where status = 1 order by rating desc limit 1")
    Rider selectBestAvailableRider();
}