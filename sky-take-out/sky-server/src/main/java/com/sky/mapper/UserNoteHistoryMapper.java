package com.sky.mapper;

import com.sky.entity.UserNoteHistory;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserNoteHistoryMapper {

    /**
     * 插入用户历史备注
     * @param userNoteHistory
     */
    @Insert("insert into user_note_history (user_id, note, create_time) values (#{userId}, #{note}, #{createTime})")
    void insert(UserNoteHistory userNoteHistory);

    /**
     * 根据用户id查询历史备注列表
     * @param userId
     * @return
     */
    @Select("select distinct note from user_note_history where user_id = #{userId} order by create_time desc limit 10")
    List<String> listByUserId(Long userId);
}
