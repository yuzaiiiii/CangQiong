package com.sky.service.impl;

import com.sky.context.BaseContext;
import com.sky.entity.Favorite;
import com.sky.mapper.FavoriteMapper;
import com.sky.service.FavoriteService;
import com.sky.vo.DishVO;
import com.sky.vo.SetmealVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class FavoriteServiceImpl implements FavoriteService {

    @Autowired
    private FavoriteMapper favoriteMapper;

    /**
     * 添加或取消收藏
     * @param favorite
     */
    @Override
    public void toggleFavorite(Favorite favorite) {
        Long userId = BaseContext.getCurrentId();
        favorite.setUserId(userId);

        //判断是菜品还是套餐
        if (favorite.getDishId() != null) {
            //查询是否已收藏
            Favorite existFavorite = favoriteMapper.getByUserIdAndDishId(userId, favorite.getDishId());
            if (existFavorite != null) {
                //已收藏，取消收藏
                favoriteMapper.deleteById(existFavorite.getId());
            } else {
                //未收藏，添加收藏
                favorite.setCreateTime(LocalDateTime.now());
                favoriteMapper.insert(favorite);
            }
        } else if (favorite.getSetmealId() != null) {
            //查询是否已收藏
            Favorite existFavorite = favoriteMapper.getByUserIdAndSetmealId(userId, favorite.getSetmealId());
            if (existFavorite != null) {
                //已收藏，取消收藏
                favoriteMapper.deleteById(existFavorite.getId());
            } else {
                //未收藏，添加收藏
                favorite.setCreateTime(LocalDateTime.now());
                favoriteMapper.insert(favorite);
            }
        }
    }

    /**
     * 查询用户是否已收藏菜品
     * @param dishId
     * @return
     */
    @Override
    public Boolean isFavoriteDish(Long dishId) {
        Long userId = BaseContext.getCurrentId();
        Favorite favorite = favoriteMapper.getByUserIdAndDishId(userId, dishId);
        return favorite != null;
    }

    /**
     * 查询用户是否已收藏套餐
     * @param setmealId
     * @return
     */
    @Override
    public Boolean isFavoriteSetmeal(Long setmealId) {
        Long userId = BaseContext.getCurrentId();
        Favorite favorite = favoriteMapper.getByUserIdAndSetmealId(userId, setmealId);
        return favorite != null;
    }

    /**
     * 查询用户收藏的菜品列表
     * @return
     */
    @Override
    public List<DishVO> listFavoriteDishes() {
        Long userId = BaseContext.getCurrentId();
        return favoriteMapper.listFavoriteDishes(userId);
    }

    /**
     * 查询用户收藏的套餐列表
     * @return
     */
    @Override
    public List<SetmealVO> listFavoriteSetmeals() {
        Long userId = BaseContext.getCurrentId();
        return favoriteMapper.listFavoriteSetmeals(userId);
    }
}
