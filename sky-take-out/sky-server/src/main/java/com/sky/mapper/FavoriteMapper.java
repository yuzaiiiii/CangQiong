package com.sky.mapper;

import com.sky.entity.Favorite;
import com.sky.vo.DishVO;
import com.sky.vo.SetmealVO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface FavoriteMapper {

    /**
     * 添加收藏
     * @param favorite
     */
    @Insert("insert into favorite (user_id, dish_id, setmeal_id, create_time) " +
            "values (#{userId}, #{dishId}, #{setmealId}, #{createTime})")
    void insert(Favorite favorite);

    /**
     * 根据用户id和菜品id查询收藏
     * @param userId
     * @param dishId
     * @return
     */
    @Select("select * from favorite where user_id = #{userId} and dish_id = #{dishId}")
    Favorite getByUserIdAndDishId(Long userId, Long dishId);

    /**
     * 根据用户id和套餐id查询收藏
     * @param userId
     * @param setmealId
     * @return
     */
    @Select("select * from favorite where user_id = #{userId} and setmeal_id = #{setmealId}")
    Favorite getByUserIdAndSetmealId(Long userId, Long setmealId);

    /**
     * 取消收藏
     * @param id
     */
    @Delete("delete from favorite where id = #{id}")
    void deleteById(Long id);

    /**
     * 查询用户收藏的菜品
     * @param userId
     * @return
     */
    @Select("select d.* from dish d left join favorite f on d.id = f.dish_id " +
            "where f.user_id = #{userId} and f.dish_id is not null")
    List<DishVO> listFavoriteDishes(Long userId);

    /**
     * 查询用户收藏的套餐
     * @param userId
     * @return
     */
    @Select("select s.* from setmeal s left join favorite f on s.id = f.setmeal_id " +
            "where f.user_id = #{userId} and f.setmeal_id is not null")
    List<SetmealVO> listFavoriteSetmeals(Long userId);
}
