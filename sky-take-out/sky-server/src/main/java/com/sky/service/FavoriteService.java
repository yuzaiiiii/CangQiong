package com.sky.service;

import com.sky.dto.FavoriteDTO;
import com.sky.entity.Favorite;

import java.util.List;

public interface FavoriteService {

    void addFavorite(FavoriteDTO favoriteDTO);

    void removeFavorite(FavoriteDTO favoriteDTO);

    List<Favorite> list();

    boolean isFavorite(Long dishId, Long setmealId);
}
