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
import com.sky.vo.FavoriteItemVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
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
        Favorite favorite = new Favorite();
        BeanUtils.copyProperties(favoriteDTO, favorite);
        favorite.setUserId(userId);
        favorite.setCreateTime(LocalDateTime.now());

        Favorite existingFavorite = null;
        if (favoriteDTO.getDishId() != null) {
            existingFavorite = favoriteMapper.getByUserIdAndDishId(userId, favoriteDTO.getDishId());
        } else if (favoriteDTO.getSetmealId() != null) {
            existingFavorite = favoriteMapper.getByUserIdAndSetmealId(userId, favoriteDTO.getSetmealId());
        }

        if (existingFavorite == null) {
            favoriteMapper.insert(favorite);
        }
    }

    @Override
    public void removeFavorite(FavoriteDTO favoriteDTO) {
        Long userId = BaseContext.getCurrentId();
        if (favoriteDTO.getDishId() != null) {
            favoriteMapper.deleteByUserIdAndDishId(userId, favoriteDTO.getDishId());
        } else if (favoriteDTO.getSetmealId() != null) {
            favoriteMapper.deleteByUserIdAndSetmealId(userId, favoriteDTO.getSetmealId());
        }
    }

    @Override
    public List<FavoriteItemVO> showFavoriteList() {
        Long userId = BaseContext.getCurrentId();
        List<Favorite> favoriteList = favoriteMapper.listByUserId(userId);
        List<FavoriteItemVO> result = new ArrayList<>();

        for (Favorite favorite : favoriteList) {
            FavoriteItemVO item = new FavoriteItemVO();
            item.setFavoriteId(favorite.getId());
            item.setCreateTime(favorite.getCreateTime());

            if (favorite.getDishId() != null) {
                Dish dish = dishMapper.getById(favorite.getDishId());
                if (dish != null) {
                    item.setId(dish.getId());
                    item.setType(1);
                    item.setName(dish.getName());
                    item.setPrice(dish.getPrice());
                    item.setImage(dish.getImage());
                    item.setDescription(dish.getDescription());
                }
            } else if (favorite.getSetmealId() != null) {
                Setmeal setmeal = setmealMapper.getById(favorite.getSetmealId());
                if (setmeal != null) {
                    item.setId(setmeal.getId());
                    item.setType(2);
                    item.setName(setmeal.getName());
                    item.setPrice(setmeal.getPrice());
                    item.setImage(setmeal.getImage());
                    item.setDescription(setmeal.getDescription());
                }
            }
            result.add(item);
        }
        return result;
    }

    @Override
    public void cleanFavorite() {
        Long userId = BaseContext.getCurrentId();
        favoriteMapper.deleteByUserId(userId);
    }

    @Override
    public Boolean checkFavorite(FavoriteDTO favoriteDTO) {
        Long userId = BaseContext.getCurrentId();
        Favorite favorite = null;
        if (favoriteDTO.getDishId() != null) {
            favorite = favoriteMapper.getByUserIdAndDishId(userId, favoriteDTO.getDishId());
        } else if (favoriteDTO.getSetmealId() != null) {
            favorite = favoriteMapper.getByUserIdAndSetmealId(userId, favoriteDTO.getSetmealId());
        }
        return favorite != null;
    }
}
