package com.sky.controller.admin;

import com.sky.dto.SalesStatisticsQueryDTO;
import com.sky.entity.DishSalesStatistics;
import com.sky.entity.SetmealSalesStatistics;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.SalesStatisticsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("adminSalesStatisticsController")
@RequestMapping("/admin/salesStatistics")
@Slf4j
@Api(tags = "管理端销售统计接口")
public class SalesStatisticsController {

    @Autowired
    private SalesStatisticsService salesStatisticsService;

    /**
     * 分页查询菜品销售统计
     * @param salesStatisticsQueryDTO
     * @return
     */
    @GetMapping("/dish/page")
    @ApiOperation("分页查询菜品销售统计")
    public Result<PageResult> pageQueryDishSales(SalesStatisticsQueryDTO salesStatisticsQueryDTO) {
        log.info("分页查询菜品销售统计：{}", salesStatisticsQueryDTO);
        PageResult pageResult = salesStatisticsService.pageQueryDishSales(salesStatisticsQueryDTO);
        return Result.success(pageResult);
    }

    /**
     * 分页查询套餐销售统计
     * @param salesStatisticsQueryDTO
     * @return
     */
    @GetMapping("/setmeal/page")
    @ApiOperation("分页查询套餐销售统计")
    public Result<PageResult> pageQuerySetmealSales(SalesStatisticsQueryDTO salesStatisticsQueryDTO) {
        log.info("分页查询套餐销售统计：{}", salesStatisticsQueryDTO);
        PageResult pageResult = salesStatisticsService.pageQuerySetmealSales(salesStatisticsQueryDTO);
        return Result.success(pageResult);
    }

    /**
     * 获取销售数量前N的菜品
     * @param limit
     * @return
     */
    @GetMapping("/dish/topQuantity")
    @ApiOperation("获取销售数量前N的菜品")
    public Result<List<DishSalesStatistics>> getTopDishByQuantity(@RequestParam(defaultValue = "10") Integer limit) {
        log.info("获取销售数量前N的菜品：{}", limit);
        List<DishSalesStatistics> dishSalesStatistics = salesStatisticsService.getTopDishByQuantity(limit);
        return Result.success(dishSalesStatistics);
    }

    /**
     * 获取销售金额前N的菜品
     * @param limit
     * @return
     */
    @GetMapping("/dish/topAmount")
    @ApiOperation("获取销售金额前N的菜品")
    public Result<List<DishSalesStatistics>> getTopDishByAmount(@RequestParam(defaultValue = "10") Integer limit) {
        log.info("获取销售金额前N的菜品：{}", limit);
        List<DishSalesStatistics> dishSalesStatistics = salesStatisticsService.getTopDishByAmount(limit);
        return Result.success(dishSalesStatistics);
    }

    /**
     * 获取销售数量前N的套餐
     * @param limit
     * @return
     */
    @GetMapping("/setmeal/topQuantity")
    @ApiOperation("获取销售数量前N的套餐")
    public Result<List<SetmealSalesStatistics>> getTopSetmealByQuantity(@RequestParam(defaultValue = "10") Integer limit) {
        log.info("获取销售数量前N的套餐：{}", limit);
        List<SetmealSalesStatistics> setmealSalesStatistics = salesStatisticsService.getTopSetmealByQuantity(limit);
        return Result.success(setmealSalesStatistics);
    }

    /**
     * 获取销售金额前N的套餐
     * @param limit
     * @return
     */
    @GetMapping("/setmeal/topAmount")
    @ApiOperation("获取销售金额前N的套餐")
    public Result<List<SetmealSalesStatistics>> getTopSetmealByAmount(@RequestParam(defaultValue = "10") Integer limit) {
        log.info("获取销售金额前N的套餐：{}", limit);
        List<SetmealSalesStatistics> setmealSalesStatistics = salesStatisticsService.getTopSetmealByAmount(limit);
        return Result.success(setmealSalesStatistics);
    }
}