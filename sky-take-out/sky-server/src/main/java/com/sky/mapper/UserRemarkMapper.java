package com.sky.mapper;

import com.sky.entity.UserRemark;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface UserRemarkMapper {

    /**
     * 根据用户ID和菜品ID查询历史备注
     * @param userId
     * @param dishId
     * @return
     */
    @Select("select * from user_remark where user_id = #{userId} and dish_id = #{dishId} order by use_count desc, create_time desc")
    List<UserRemark> getByUserIdAndDishId(Long userId, Long dishId);

    /**
     * 根据用户ID和套餐ID查询历史备注
     * @param userId
     * @param setmealId
     * @return
     */
    @Select("select * from user_remark where user_id = #{userId} and setmeal_id = #{setmealId} order by use_count desc, create_time desc")
    List<UserRemark> getByUserIdAndSetmealId(Long userId, Long setmealId);

    /**
     * 插入用户备注
     * @param userRemark
     */
    @Insert("insert into user_remark (user_id, dish_id, setmeal_id, remark_content, create_time, use_count) " +
            "values (#{userId}, #{dishId}, #{setmealId}, #{remarkContent}, #{createTime}, #{useCount})")
    void insert(UserRemark userRemark);

    /**
     * 更新使用次数
     * @param id
     */
    @Update("update user_remark set use_count = use_count + 1, update_time = now() where id = #{id}")
    void updateUseCount(Long id);

    /**
     * 根据备注内容查询是否已存在
     * @param userId
     * @param dishId
     * @param setmealId
     * @param remarkContent
     * @return
     */
    @Select("select * from user_remark where user_id = #{userId} and dish_id = #{dishId} and setmeal_id = #{setmealId} and remark_content = #{remarkContent}")
    UserRemark getByContent(Long userId, Long dishId, Long setmealId, String remarkContent);

    /**
     * 删除用户备注
     * @param id
     */
    @Delete("delete from user_remark where id = #{id}")
    void deleteById(Long id);
}