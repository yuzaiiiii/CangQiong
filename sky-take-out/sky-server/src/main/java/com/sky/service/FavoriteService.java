package com.sky.service;

import com.sky.dto.FavoriteDTO;
import com.sky.vo.FavoriteVO;

import java.util.List;

public interface FavoriteService {

    /**
     * 添加收藏
     * @param favoriteDTO 收藏数据传输对象，包含菜品id或套餐id
     */
    void save(FavoriteDTO favoriteDTO);

    /**
     * 查询当前登录用户的收藏列表
     * @return 收藏列表VO
     */
    List<FavoriteVO> list();

    /**
     * 取消收藏（根据菜品id或套餐id删除）
     * @param favoriteDTO 收藏数据传输对象，包含菜品id或套餐id
     */
    void delete(FavoriteDTO favoriteDTO);

    /**
     * 清空当前登录用户的所有收藏
     */
    void clean();

    /**
     * 检查是否已收藏
     * @param favoriteDTO 收藏数据传输对象，包含菜品id或套餐id
     * @return true-已收藏，false-未收藏
     */
    boolean isFavorite(FavoriteDTO favoriteDTO);
}
