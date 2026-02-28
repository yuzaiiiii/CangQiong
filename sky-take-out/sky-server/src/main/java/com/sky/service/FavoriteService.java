package com.sky.service;

import com.sky.entity.Favorite;
import com.sky.vo.DishVO;
import com.sky.vo.SetmealVO;

import java.util.List;

public interface FavoriteService {

    /**
     * 添加或取消收藏
     * @param favorite
     */
    void toggleFavorite(Favorite favorite);

    /**
     * 查询用户是否已收藏菜品
     * @param dishId
     * @return
     */
    Boolean isFavoriteDish(Long dishId);

    /**
     * 查询用户是否已收藏套餐
     * @param setmealId
     * @return
     */
    Boolean isFavoriteSetmeal(Long setmealId);

    /**
     * 查询用户收藏的菜品列表
     * @return
     */
    List<DishVO> listFavoriteDishes();

    /**
     * 查询用户收藏的套餐列表
     * @return
     */
    List<SetmealVO> listFavoriteSetmeals();
}
