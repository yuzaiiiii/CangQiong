package com.sky.service;

import com.sky.dto.FavoriteDTO;
import com.sky.vo.FavoriteItemVO;

import java.util.List;

public interface FavoriteService {

    void addFavorite(FavoriteDTO favoriteDTO);

    void removeFavorite(FavoriteDTO favoriteDTO);

    List<FavoriteItemVO> showFavoriteList();

    void cleanFavorite();

    Boolean checkFavorite(FavoriteDTO favoriteDTO);
}
