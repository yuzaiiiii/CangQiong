package com.sky.mapper;

import com.sky.entity.RemarkHistory;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface RemarkHistoryMapper {

    @Insert("insert into remark_history (user_id, remark, create_time) values (#{userId}, #{remark}, #{createTime})")
    void insert(RemarkHistory remarkHistory);

    @Select("select * from remark_history where user_id = #{userId} order by create_time desc limit #{limit}")
    List<RemarkHistory> listByUserId(Long userId, Integer limit);

    @Delete("delete from remark_history where id = #{id}")
    void deleteById(Long id);

    @Delete("delete from remark_history where user_id = #{userId}")
    void deleteByUserId(Long userId);
}