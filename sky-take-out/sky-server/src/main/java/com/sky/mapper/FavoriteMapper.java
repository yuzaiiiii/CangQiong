package com.sky.mapper;

import com.sky.entity.Favorite;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface FavoriteMapper {

    List<Favorite> list(Favorite favorite);

    /**
     * 插入收藏数据
     * @param favorite
     */
    @Insert("insert into favorite (name, image, user_id, dish_id, setmeal_id, amount, create_time) " +
            "values (#{name}, #{image}, #{userId}, #{dishId}, #{setmealId}, #{amount}, #{createTime})")
    void insert(Favorite favorite);

    /**
     * 根据用户id删除收藏数据
     * @param userId
     */
    @Delete("delete from favorite where user_id = #{userId}")
    void deleteByUserId(Long userId);

    @Delete("delete from favorite where id = #{id}")
    void deleteById(Long id);

    /**
     * 根据用户id和菜品id/套餐id删除收藏
     * @param favorite
     */
    void delete(Favorite favorite);
}
