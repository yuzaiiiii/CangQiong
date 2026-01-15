package com.sky.controller.admin;

import com.sky.result.Result;
import com.sky.service.PurchaseHistoryService;
import com.sky.vo.DishRankingVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/admin/purchase/statistics")
@Slf4j
@Api(tags = "管理端购买统计相关接口")
public class PurchaseStatisticsController {

    @Autowired
    private PurchaseHistoryService purchaseHistoryService;

    @GetMapping("/dish-ranking")
    @ApiOperation("获取菜品购买排行榜")
    public Result<List<DishRankingVO>> getDishRanking() {
        log.info("获取菜品购买排行榜");
        List<DishRankingVO> dishRankingList = purchaseHistoryService.getDishRanking();
        return Result.success(dishRankingList);
    }
}
