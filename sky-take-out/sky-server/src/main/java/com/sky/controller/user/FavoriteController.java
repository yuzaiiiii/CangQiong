package com.sky.controller.user;

import com.sky.dto.FavoriteDTO;
import com.sky.entity.Favorite;
import com.sky.result.Result;
import com.sky.service.FavoriteService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/favorite")
@Slf4j
@Api(tags = "C端-收藏相关接口")
public class FavoriteController {

    @Autowired
    private FavoriteService favoriteService;

    @PostMapping("/add")
    @ApiOperation("添加收藏")
    public Result add(@RequestBody FavoriteDTO favoriteDTO) {
        log.info("添加收藏，商品信息为：{}", favoriteDTO);
        favoriteService.addFavorite(favoriteDTO);
        return Result.success();
    }

    @PostMapping("/remove")
    @ApiOperation("取消收藏")
    public Result remove(@RequestBody FavoriteDTO favoriteDTO) {
        log.info("取消收藏，商品信息为：{}", favoriteDTO);
        favoriteService.removeFavorite(favoriteDTO);
        return Result.success();
    }

    @GetMapping("/list")
    @ApiOperation("查看收藏列表")
    public Result<List<Favorite>> list() {
        List<Favorite> list = favoriteService.list();
        return Result.success(list);
    }

    @GetMapping("/check")
    @ApiOperation("检查是否已收藏")
    public Result<Boolean> check(@RequestParam(required = false) Long dishId,
                                  @RequestParam(required = false) Long setmealId) {
        boolean isFavorite = favoriteService.isFavorite(dishId, setmealId);
        return Result.success(isFavorite);
    }
}
