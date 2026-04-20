package com.sky.controller.user;

import com.sky.dto.FavoriteDTO;
import com.sky.result.Result;
import com.sky.service.FavoriteService;
import com.sky.vo.FavoriteVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/favorite")
@Slf4j
@Api(tags = "C端收藏相关接口")
public class FavoriteController {

    @Autowired
    private FavoriteService favoriteService;

    /**
     * 添加收藏
     * <p>
     * 功能描述：
     * 用户可以收藏菜品或套餐。系统会自动判断当前商品是否已经被收藏，
     * 如果已收藏则不重复添加，如果未收藏则创建新的收藏记录。
     * <p>
     * 请求参数：
     * - dishId: 菜品ID（收藏菜品时使用）
     * - setmealId: 套餐ID（收藏套餐时使用）
     * <p>
     * 注意：dishId 和 setmealId 二选一传入
     *
     * @param favoriteDTO 收藏数据传输对象
     * @return 操作结果
     */
    @PostMapping
    @ApiOperation("添加收藏")
    public Result save(@RequestBody FavoriteDTO favoriteDTO) {
        log.info("添加收藏，商品信息为：{}", favoriteDTO);
        favoriteService.save(favoriteDTO);
        return Result.success();
    }

    /**
     * 查询收藏列表
     * <p>
     * 功能描述：
     * 查询当前登录用户的所有收藏记录，按收藏时间倒序排列。
     * 返回的收藏列表中包含收藏类型标识（type字段）：
     * - type = 1: 表示收藏的是菜品
     * - type = 2: 表示收藏的是套餐
     *
     * @return 收藏列表VO
     */
    @GetMapping("/list")
    @ApiOperation("查询收藏列表")
    public Result<List<FavoriteVO>> list() {
        log.info("查询收藏列表");
        List<FavoriteVO> list = favoriteService.list();
        return Result.success(list);
    }

    /**
     * 清空收藏
     * <p>
     * 功能描述：
     * 清空当前登录用户的所有收藏记录。
     * 此操作不可逆，请谨慎使用。
     *
     * @return 操作结果
     */
    @DeleteMapping("/clean")
    @ApiOperation("清空收藏")
    public Result clean() {
        log.info("清空收藏");
        favoriteService.clean();
        return Result.success();
    }

    /**
     * 取消收藏
     * <p>
     * 功能描述：
     * 取消对某个菜品或套餐的收藏。
     * 根据传入的 dishId 或 setmealId 删除对应的收藏记录。
     * <p>
     * 请求参数：
     * - dishId: 菜品ID（取消菜品收藏时使用）
     * - setmealId: 套餐ID（取消套餐收藏时使用）
     * <p>
     * 注意：dishId 和 setmealId 二选一传入
     *
     * @param favoriteDTO 收藏数据传输对象
     * @return 操作结果
     */
    @PostMapping("/delete")
    @ApiOperation("取消收藏")
    public Result delete(@RequestBody FavoriteDTO favoriteDTO) {
        log.info("取消收藏，商品信息为：{}", favoriteDTO);
        favoriteService.delete(favoriteDTO);
        return Result.success();
    }

    /**
     * 检查是否已收藏
     * <p>
     * 功能描述：
     * 检查当前登录用户是否已收藏某个菜品或套餐。
     * 常用于前端页面显示收藏状态图标（实心/空心星标）。
     * <p>
     * 请求参数：
     * - dishId: 菜品ID（检查菜品收藏状态时使用）
     * - setmealId: 套餐ID（检查套餐收藏状态时使用）
     * <p>
     * 注意：dishId 和 setmealId 二选一传入
     * <p>
     * 返回值：
     * - true: 已收藏
     * - false: 未收藏
     *
     * @param favoriteDTO 收藏数据传输对象
     * @return 收藏状态
     */
    @GetMapping("/status")
    @ApiOperation("检查是否已收藏")
    public Result<Boolean> status(FavoriteDTO favoriteDTO) {
        log.info("检查是否已收藏，商品信息为：{}", favoriteDTO);
        boolean isFavorite = favoriteService.isFavorite(favoriteDTO);
        return Result.success(isFavorite);
    }
}
