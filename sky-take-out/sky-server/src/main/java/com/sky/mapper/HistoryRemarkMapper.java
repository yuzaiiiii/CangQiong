package com.sky.mapper;

import com.sky.entity.HistoryRemark;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface HistoryRemarkMapper {

    @Select("SELECT * FROM history_remark WHERE user_id = #{userId} ORDER BY create_time DESC")
    List<HistoryRemark> listByUserId(Long userId);

    @Select("SELECT * FROM history_remark WHERE user_id = #{userId} AND remark_content = #{remarkContent}")
    HistoryRemark findByUserIdAndContent(Long userId, String remarkContent);

    @Insert("INSERT INTO history_remark (user_id, remark_content, create_time, update_time) " +
            "VALUES (#{userId}, #{remarkContent}, #{createTime}, #{updateTime})")
    void insert(HistoryRemark historyRemark);

    @Select("SELECT DISTINCT remark_content FROM history_remark WHERE user_id = #{userId} " +
            "ORDER BY create_time DESC LIMIT #{limit}")
    List<String> getRecentContents(Long userId, int limit);
}
