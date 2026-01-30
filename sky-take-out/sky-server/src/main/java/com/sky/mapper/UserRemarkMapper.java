package com.sky.mapper;

import com.sky.entity.UserRemark;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserRemarkMapper {

    @Select("select * from user_remark where user_id = #{userId} order by create_time desc limit 10")
    List<UserRemark> getByUserId(Long userId);

    @Insert("insert into user_remark (user_id, remark, create_time) values (#{userId}, #{remark}, #{createTime})")
    void insert(UserRemark userRemark);

    @Select("select * from user_remark where user_id = #{userId} and remark = #{remark}")
    UserRemark getByUserIdAndRemark(Long userId, String remark);
}
