package com.sky.controller.user;

import com.sky.entity.Favorite;
import com.sky.result.Result;
import com.sky.service.FavoriteService;
import com.sky.vo.DishVO;
import com.sky.vo.SetmealVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user/favorite")
@Slf4j
@Api(tags = "C端-收藏接口")
public class FavoriteController {

    @Autowired
    private FavoriteService favoriteService;

    /**
     * 添加或取消收藏
     * @param favorite
     * @return
     */
    @PostMapping
    @ApiOperation("添加或取消收藏")
    public Result toggleFavorite(@RequestBody Favorite favorite) {
        log.info("添加或取消收藏：{}", favorite);
        favoriteService.toggleFavorite(favorite);
        return Result.success();
    }

    /**
     * 查询菜品是否已收藏
     * @param dishId
     * @return
     */
    @GetMapping("/dish/{dishId}")
    @ApiOperation("查询菜品是否已收藏")
    public Result<Boolean> isFavoriteDish(@PathVariable Long dishId) {
        log.info("查询菜品是否已收藏：{}", dishId);
        Boolean isFavorite = favoriteService.isFavoriteDish(dishId);
        return Result.success(isFavorite);
    }

    /**
     * 查询套餐是否已收藏
     * @param setmealId
     * @return
     */
    @GetMapping("/setmeal/{setmealId}")
    @ApiOperation("查询套餐是否已收藏")
    public Result<Boolean> isFavoriteSetmeal(@PathVariable Long setmealId) {
        log.info("查询套餐是否已收藏：{}", setmealId);
        Boolean isFavorite = favoriteService.isFavoriteSetmeal(setmealId);
        return Result.success(isFavorite);
    }

    /**
     * 查询用户收藏的菜品和套餐
     * @return
     */
    @GetMapping("/list")
    @ApiOperation("查询用户收藏的菜品和套餐")
    public Result<Map<String, Object>> listFavorites() {
        log.info("查询用户收藏的菜品和套餐");
        List<DishVO> dishes = favoriteService.listFavoriteDishes();
        List<SetmealVO> setmeals = favoriteService.listFavoriteSetmeals();

        Map<String, Object> result = new HashMap<>();
        result.put("dishes", dishes);
        result.put("setmeals", setmeals);

        return Result.success(result);
    }
}
