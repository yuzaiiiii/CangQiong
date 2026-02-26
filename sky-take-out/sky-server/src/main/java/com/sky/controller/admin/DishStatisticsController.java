package com.sky.controller.admin;

import com.sky.dto.DishStatisticsDTO;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.PurchaseHistoryService;
import com.sky.vo.DishStatisticsVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 管理端-菜品销售统计控制器
 */
@RestController("adminDishStatisticsController")
@RequestMapping("/admin/dish-statistics")
@Slf4j
@Api(tags = "管理端-菜品销售统计接口")
public class DishStatisticsController {

    @Autowired
    private PurchaseHistoryService purchaseHistoryService;

    /**
     * 分页查询菜品销售统计
     * @param dishStatisticsDTO
     * @return
     */
    @GetMapping("/page")
    @ApiOperation("分页查询菜品销售统计")
    public Result<PageResult> page(DishStatisticsDTO dishStatisticsDTO) {
        log.info("分页查询菜品销售统计，参数：{}", dishStatisticsDTO);
        PageResult pageResult = purchaseHistoryService.pageQueryDishStatistics(dishStatisticsDTO);
        return Result.success(pageResult);
    }

    /**
     * 查询所有菜品销售统计（不分页，用于导出）
     * @param dishStatisticsDTO
     * @return
     */
    @GetMapping("/list")
    @ApiOperation("查询所有菜品销售统计")
    public Result<List<DishStatisticsVO>> list(DishStatisticsDTO dishStatisticsDTO) {
        log.info("查询所有菜品销售统计，参数：{}", dishStatisticsDTO);
        List<DishStatisticsVO> list = purchaseHistoryService.queryDishStatistics(dishStatisticsDTO);
        return Result.success(list);
    }
}
