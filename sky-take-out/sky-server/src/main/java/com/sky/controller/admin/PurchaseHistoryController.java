package com.sky.controller.admin;

import com.sky.result.Result;
import com.sky.service.PurchaseHistoryService;
import com.sky.vo.DishSalesStatisticsVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController("adminPurchaseHistoryController")
@RequestMapping("/admin/purchase-history")
@Api(tags = "管理端购买历史统计相关接口")
@Slf4j
public class PurchaseHistoryController {

    @Autowired
    private PurchaseHistoryService purchaseHistoryService;

    @GetMapping("/dish-sales-statistics")
    @ApiOperation("获取菜品销售统计")
    public Result<List<DishSalesStatisticsVO>> getDishSalesStatistics() {
        List<DishSalesStatisticsVO> statistics = purchaseHistoryService.getDishSalesStatistics();
        return Result.success(statistics);
    }
}
