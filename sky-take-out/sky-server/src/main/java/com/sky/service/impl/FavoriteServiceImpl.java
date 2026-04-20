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
import org.springframework.beans.BeanUtils;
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
        //判断当前添加到收藏中的商品是否已经存在
        Favorite favorite = new Favorite();
        BeanUtils.copyProperties(favoriteDTO, favorite);
        Long userId = BaseContext.getCurrentId();
        favorite.setUserId(userId);

        List<Favorite> list = favoriteMapper.list(favorite);
        //如果已经存在，则不重复添加
        if (list != null && list.size() > 0) {
            return;
        }

        //不存在，则插入一条收藏数据
        Long dishId = favoriteDTO.getDishId();
        if (dishId != null) {
            //本次添加到收藏的为菜品
            Dish dish = dishMapper.getById(dishId);
            favorite.setName(dish.getName());
            favorite.setImage(dish.getImage());
            favorite.setAmount(dish.getPrice());
        } else {
            //本次添加到收藏的为套餐
            Long setmealId = favoriteDTO.getSetmealId();
            Setmeal setmeal = setmealMapper.getById(setmealId);
            favorite.setName(setmeal.getName());
            favorite.setImage(setmeal.getImage());
            favorite.setAmount(setmeal.getPrice());
        }
        favorite.setCreateTime(LocalDateTime.now());
        favoriteMapper.insert(favorite);
    }

    /**
     * 查看收藏列表
     * @return
     */
    @Override
    public List<Favorite> showFavorite() {
        //获取微信用户id
        Long userId = BaseContext.getCurrentId();
        Favorite favorite = Favorite.builder().userId(userId).build();
        List<Favorite> list = favoriteMapper.list(favorite);
        return list;
    }

    /**
     * 清空收藏
     */
    @Override
    public void cleanFavorite() {
        //获取微信用户id
        Long userId = BaseContext.getCurrentId();
        favoriteMapper.deleteByUserId(userId);
    }

    /**
     * 取消收藏
     * @param favoriteDTO
     */
    @Override
    public void cancelFavorite(FavoriteDTO favoriteDTO) {
        Favorite favorite = new Favorite();
        BeanUtils.copyProperties(favoriteDTO, favorite);
        //设置查询条件，查询当前登录用户的收藏数据
        favorite.setUserId(BaseContext.getCurrentId());
        favoriteMapper.delete(favorite);
    }

    /**
     * 检查是否已收藏
     * @param favoriteDTO
     * @return
     */
    @Override
    public boolean isFavorite(FavoriteDTO favoriteDTO) {
        Favorite favorite = new Favorite();
        BeanUtils.copyProperties(favoriteDTO, favorite);
        //设置查询条件，查询当前登录用户的收藏数据
        favorite.setUserId(BaseContext.getCurrentId());
        List<Favorite> list = favoriteMapper.list(favorite);
        return list != null && list.size() > 0;
    }
}
