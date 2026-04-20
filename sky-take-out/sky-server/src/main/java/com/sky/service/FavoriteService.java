package com.sky.service;

import com.sky.dto.FavoriteDTO;
import com.sky.entity.Favorite;

import java.util.List;

public interface FavoriteService {

    void addFavorite(FavoriteDTO favoriteDTO);

    /**
     * 查看收藏列表
     * @return
     */
    List<Favorite> showFavorite();

    /**
     * 清空收藏
     */
    void cleanFavorite();

    /**
     * 取消收藏
     * @param favoriteDTO
     */
    void cancelFavorite(FavoriteDTO favoriteDTO);

    /**
     * 检查是否已收藏
     * @param favoriteDTO
     * @return
     */
    boolean isFavorite(FavoriteDTO favoriteDTO);
}
