package com.sky.mapper;

import com.sky.entity.Favorite;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface FavoriteMapper {

    List<Favorite> list(Favorite favorite);

    @Insert("insert into favorite (user_id, dish_id, setmeal_id, name, amount, image, create_time) " +
            "values (#{userId}, #{dishId}, #{setmealId}, #{name}, #{amount}, #{image}, #{createTime})")
    void insert(Favorite favorite);

    @Delete("delete from favorite where id = #{id}")
    void deleteById(Long id);

    @Select("select * from favorite where user_id = #{userId} and dish_id = #{dishId}")
    Favorite getByUserIdAndDishId(Long userId, Long dishId);

    @Select("select * from favorite where user_id = #{userId} and setmeal_id = #{setmealId}")
    Favorite getByUserIdAndSetmealId(Long userId, Long setmealId);

    @Delete("delete from favorite where user_id = #{userId} and dish_id = #{dishId}")
    void deleteByUserIdAndDishId(Long userId, Long dishId);

    @Delete("delete from favorite where user_id = #{userId} and setmeal_id = #{setmealId}")
    void deleteByUserIdAndSetmealId(Long userId, Long setmealId);
}
