package com.sky.mapper;

import com.sky.entity.UserRemark;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserRemarkMapper {

    /**
     * 根据用户ID查询历史备注（按使用次数降序）
     * @param userId
     * @return
     */
    @Select("SELECT * FROM user_remark WHERE user_id = #{userId} ORDER BY use_count DESC, update_time DESC")
    List<UserRemark> listByUserId(Long userId);

    /**
     * 根据用户ID和备注内容查询
     * @param userId
     * @param remark
     * @return
     */
    @Select("SELECT * FROM user_remark WHERE user_id = #{userId} AND remark = #{remark}")
    UserRemark getByUserIdAndRemark(@Param("userId") Long userId, @Param("remark") String remark);

    /**
     * 插入新的历史备注
     * @param userRemark
     */
    @Insert("INSERT INTO user_remark (user_id, remark, use_count, create_time, update_time) " +
            "VALUES (#{userId}, #{remark}, #{useCount}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(UserRemark userRemark);

    /**
     * 更新使用次数
     * @param userRemark
     */
    @Update("UPDATE user_remark SET use_count = use_count + 1, update_time = NOW() WHERE id = #{id}")
    void updateUseCount(UserRemark userRemark);

    /**
     * 删除历史备注
     * @param id
     */
    @Delete("DELETE FROM user_remark WHERE id = #{id}")
    void deleteById(Long id);
}
