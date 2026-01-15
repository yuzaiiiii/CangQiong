package com.sky.controller.admin;

import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.DishStatisticsService;
import com.sky.vo.DishStatisticsVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController("adminDishStatisticsController")
@RequestMapping("/admin/dishStatistics")
@Api(tags = "菜品统计接口")
@Slf4j
public class DishStatisticsController {

    @Autowired
    private DishStatisticsService dishStatisticsService;

    @GetMapping("/page")
    @ApiOperation("分页查询菜品统计")
    public Result<PageResult> page(int page, int pageSize) {
        log.info("分页查询菜品统计，page={}，pageSize={}", page, pageSize);
        PageResult pageResult = dishStatisticsService.pageQuery(page, pageSize);
        return Result.success(pageResult);
    }

    @GetMapping("/dish/{dishId}")
    @ApiOperation("根据菜品id查询统计信息")
    public Result<DishStatisticsVO> getByDishId(@PathVariable Long dishId) {
        log.info("根据菜品id查询统计信息，dishId={}", dishId);
        DishStatisticsVO dishStatisticsVO = dishStatisticsService.getByDishId(dishId);
        return Result.success(dishStatisticsVO);
    }
}
