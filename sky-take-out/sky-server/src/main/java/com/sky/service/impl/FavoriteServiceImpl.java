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
import com.sky.vo.FavoriteVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class FavoriteServiceImpl implements FavoriteService {

    @Autowired
    private FavoriteMapper favoriteMapper;

    @Autowired
    private DishMapper dishMapper;

    @Autowired
    private SetmealMapper setmealMapper;

    private static final int TYPE_DISH = 1;
    private static final int TYPE_SETMEAL = 2;

    /**
     * 添加收藏
     * 业务逻辑：
     * 1. 判断当前商品是否已经被当前用户收藏
     * 2. 如果已收藏，则不重复添加
     * 3. 如果未收藏，则查询菜品或套餐信息并插入收藏记录
     *
     * @param favoriteDTO 收藏数据传输对象，包含菜品id或套餐id
     */
    @Override
    public void save(FavoriteDTO favoriteDTO) {
        Favorite favorite = new Favorite();
        BeanUtils.copyProperties(favoriteDTO, favorite);
        Long userId = BaseContext.getCurrentId();
        favorite.setUserId(userId);

        List<Favorite> list = favoriteMapper.list(favorite);
        if (list != null && list.size() > 0) {
            return;
        }

        Long dishId = favoriteDTO.getDishId();
        if (dishId != null) {
            Dish dish = dishMapper.getById(dishId);
            favorite.setName(dish.getName());
            favorite.setImage(dish.getImage());
            favorite.setAmount(dish.getPrice());
        } else {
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
     * 查询当前登录用户的收藏列表
     * 业务逻辑：
     * 1. 获取当前登录用户id
     * 2. 查询该用户的所有收藏记录
     * 3. 将实体转换为VO返回
     *
     * @return 收藏列表VO
     */
    @Override
    public List<FavoriteVO> list() {
        Long userId = BaseContext.getCurrentId();
        Favorite favorite = Favorite.builder().userId(userId).build();
        List<Favorite> list = favoriteMapper.list(favorite);

        return list.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    /**
     * 取消收藏（根据菜品id或套餐id删除）
     * 业务逻辑：
     * 1. 获取当前登录用户id
     * 2. 根据用户id和菜品id/套餐id删除收藏记录
     *
     * @param favoriteDTO 收藏数据传输对象，包含菜品id或套餐id
     */
    @Override
    public void delete(FavoriteDTO favoriteDTO) {
        Favorite favorite = new Favorite();
        BeanUtils.copyProperties(favoriteDTO, favorite);
        favorite.setUserId(BaseContext.getCurrentId());
        favoriteMapper.delete(favorite);
    }

    /**
     * 清空当前登录用户的所有收藏
     * 业务逻辑：
     * 1. 获取当前登录用户id
     * 2. 删除该用户的所有收藏记录
     */
    @Override
    public void clean() {
        Long userId = BaseContext.getCurrentId();
        favoriteMapper.deleteByUserId(userId);
    }

    /**
     * 检查是否已收藏
     * 业务逻辑：
     * 1. 获取当前登录用户id
     * 2. 查询是否存在该用户对该菜品/套餐的收藏记录
     * 3. 返回检查结果
     *
     * @param favoriteDTO 收藏数据传输对象，包含菜品id或套餐id
     * @return true-已收藏，false-未收藏
     */
    @Override
    public boolean isFavorite(FavoriteDTO favoriteDTO) {
        Favorite favorite = new Favorite();
        BeanUtils.copyProperties(favoriteDTO, favorite);
        favorite.setUserId(BaseContext.getCurrentId());
        List<Favorite> list = favoriteMapper.list(favorite);
        return list != null && list.size() > 0;
    }

    /**
     * 将Favorite实体转换为FavoriteVO
     *
     * @param favorite 收藏实体
     * @return 收藏VO
     */
    private FavoriteVO convertToVO(Favorite favorite) {
        FavoriteVO vo = new FavoriteVO();
        BeanUtils.copyProperties(favorite, vo);

        if (favorite.getDishId() != null) {
            vo.setType(TYPE_DISH);
        } else if (favorite.getSetmealId() != null) {
            vo.setType(TYPE_SETMEAL);
        }

        return vo;
    }
}
