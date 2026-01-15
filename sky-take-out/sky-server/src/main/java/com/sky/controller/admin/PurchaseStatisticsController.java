package com.sky.controller.admin;

import com.sky.result.Result;
import com.sky.service.PurchaseHistoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 管理端 - 购买统计控制器
 */
@RestController("adminPurchaseStatisticsController")
@RequestMapping("/admin/purchase-statistics")
@Api(tags = "A端 - 购买统计接口")
@Slf4j
public class PurchaseStatisticsController {

    @Autowired
    private PurchaseHistoryService purchaseHistoryService;

    /**
     * 统计菜品购买量
     * @param beginTime
     * @param endTime
     * @return
     */
    @GetMapping("/dish")
    @ApiOperation("统计菜品购买量")
    public Result<List<Map<String, Object>>> statisticsByDish(
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime beginTime,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime endTime) {
        log.info("统计菜品购买量，开始时间：{}，结束时间：{}", beginTime, endTime);
        List<Map<String, Object>> statistics = purchaseHistoryService.statisticsByDish(beginTime, endTime);
        return Result.success(statistics);
    }

    /**
     * 查询热门菜品
     * @param limit
     * @return
     */
    @GetMapping("/popular-dishes")
    @ApiOperation("查询热门菜品")
    public Result<List<Map<String, Object>>> getPopularDishes(@RequestParam(defaultValue = "10") Integer limit) {
        log.info("查询热门菜品，返回前{}名", limit);
        List<Map<String, Object>> popularDishes = purchaseHistoryService.getPopularDishes(limit);
        return Result.success(popularDishes);
    }

    /**
     * 统计单个菜品的购买次数
     * @param dishId
     * @return
     */
    @GetMapping("/dish-count")
    @ApiOperation("统计单个菜品的购买次数")
    public Result<Map<String, Object>> countByDishId(@RequestParam Long dishId) {
        log.info("统计菜品{}的购买次数", dishId);
        Integer count = purchaseHistoryService.countByDishId(dishId);
        Map<String, Object> result = new java.util.HashMap<>();
        result.put("dishId", dishId);
        result.put("totalCount", count != null ? count : 0);
        return Result.success(result);
    }
}