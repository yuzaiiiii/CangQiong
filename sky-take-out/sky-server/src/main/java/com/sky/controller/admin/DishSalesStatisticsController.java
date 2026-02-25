package com.sky.controller.admin;

import com.sky.dto.DishSalesStatisticsPageQueryDTO;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.DishSalesStatisticsService;
import com.sky.vo.DishSalesStatisticsVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("adminDishSalesStatisticsController")
@RequestMapping("/admin/dishSalesStatistics")
@Api(tags = "管理端菜品销售统计相关接口")
@Slf4j
public class DishSalesStatisticsController {

    @Autowired
    private DishSalesStatisticsService dishSalesStatisticsService;

    @GetMapping("/page")
    @ApiOperation("菜品销售统计分页查询")
    public Result<PageResult> page(DishSalesStatisticsPageQueryDTO dto) {
        log.info("菜品销售统计分页查询: {}", dto);
        PageResult pageResult = dishSalesStatisticsService.pageQuery(dto);
        return Result.success(pageResult);
    }

    @GetMapping("/top/{limit}")
    @ApiOperation("获取销量Top N的菜品")
    public Result<List<DishSalesStatisticsVO>> getTopSales(@PathVariable Integer limit) {
        log.info("获取销量Top {}的菜品", limit);
        List<DishSalesStatisticsVO> list = dishSalesStatisticsService.getTopSales(limit);
        return Result.success(list);
    }

    @GetMapping("/top")
    @ApiOperation("获取销量Top 10的菜品")
    public Result<List<DishSalesStatisticsVO>> getTop10Sales() {
        log.info("获取销量Top 10的菜品");
        List<DishSalesStatisticsVO> list = dishSalesStatisticsService.getTopSales(10);
        return Result.success(list);
    }
}
