package com.sky.service.impl;

import com.sky.context.BaseContext;
import com.sky.dto.FavoriteDTO;
import com.sky.entity.Dish;
import com.sky.entity.Favorite;
import com.sky.entity.Setmeal;
import com.sky.mapper.DishMapper;
import com.sky.mapper.FavoriteMapper;
import com.sky.mapper.SetmealMapper;
import com.sky.service.FavoriteService;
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

    @Autowired
    private DishMapper dishMapper;

    @Autowired
    private SetmealMapper setmealMapper;

    @Override
    public void addFavorite(FavoriteDTO favoriteDTO) {
        Long userId = BaseContext.getCurrentId();
        Long dishId = favoriteDTO.getDishId();
        Long setmealId = favoriteDTO.getSetmealId();

        Favorite existingFavorite = null;
        if (dishId != null) {
            existingFavorite = favoriteMapper.getByUserIdAndDishId(userId, dishId);
        } else if (setmealId != null) {
            existingFavorite = favoriteMapper.getByUserIdAndSetmealId(userId, setmealId);
        }

        if (existingFavorite != null) {
            log.info("该商品已在收藏列表中");
            return;
        }

        Favorite favorite = new Favorite();
        favorite.setUserId(userId);

        if (dishId != null) {
            Dish dish = dishMapper.getById(dishId);
            favorite.setDishId(dishId);
            favorite.setName(dish.getName());
            favorite.setAmount(dish.getPrice());
            favorite.setImage(dish.getImage());
        } else if (setmealId != null) {
            Setmeal setmeal = setmealMapper.getById(setmealId);
            favorite.setSetmealId(setmealId);
            favorite.setName(setmeal.getName());
            favorite.setAmount(setmeal.getPrice());
            favorite.setImage(setmeal.getImage());
        }

        favorite.setCreateTime(LocalDateTime.now());
        favoriteMapper.insert(favorite);
    }

    @Override
    public void removeFavorite(FavoriteDTO favoriteDTO) {
        Long userId = BaseContext.getCurrentId();
        Long dishId = favoriteDTO.getDishId();
        Long setmealId = favoriteDTO.getSetmealId();

        if (dishId != null) {
            favoriteMapper.deleteByUserIdAndDishId(userId, dishId);
        } else if (setmealId != null) {
            favoriteMapper.deleteByUserIdAndSetmealId(userId, setmealId);
        }
    }

    @Override
    public List<Favorite> list() {
        Long userId = BaseContext.getCurrentId();
        Favorite favorite = Favorite.builder().userId(userId).build();
        return favoriteMapper.list(favorite);
    }

    @Override
    public boolean isFavorite(Long dishId, Long setmealId) {
        Long userId = BaseContext.getCurrentId();
        if (dishId != null) {
            return favoriteMapper.getByUserIdAndDishId(userId, dishId) != null;
        } else if (setmealId != null) {
            return favoriteMapper.getByUserIdAndSetmealId(userId, setmealId) != null;
        }
        return false;
    }
}
