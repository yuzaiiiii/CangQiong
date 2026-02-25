package com.sky.controller.admin;

import com.sky.result.Result;
import com.sky.service.DishSalesService;
import com.sky.vo.DishSalesVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController("adminDishSalesController")
@RequestMapping("/admin/dish-sales")
@Slf4j
@Api(tags = "管理端菜品销售统计接口")
public class DishSalesController {

    @Autowired
    private DishSalesService dishSalesService;

    @GetMapping("/statistics")
    @ApiOperation("查询菜品销售统计")
    public Result<List<DishSalesVO>> statistics() {
        log.info("查询菜品销售统计");
        List<DishSalesVO> salesList = dishSalesService.getSalesStatistics();
        return Result.success(salesList);
    }

    @GetMapping("/top")
    @ApiOperation("查询销量Top菜品")
    public Result<List<DishSalesVO>> topSales(
            @RequestParam(defaultValue = "10") Integer top) {
        log.info("查询销量Top{}菜品", top);
        List<DishSalesVO> topSales = dishSalesService.getTopSales(top);
        return Result.success(topSales);
    }
}
