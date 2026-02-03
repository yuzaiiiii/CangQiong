package com.sky.controller.admin;

import com.sky.dto.DishPurchaseStatisticsDTO;
import com.sky.dto.PurchaseHistoryPageQueryDTO;
import com.sky.result.PageResult;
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

import java.time.LocalDate;

/**
 * 管理端购买历史Controller
 */
@RestController("adminPurchaseHistoryController")
@RequestMapping("/admin/purchase-history")
@Api(tags = "购买历史管理接口")
@Slf4j
public class PurchaseHistoryController {

    @Autowired
    private PurchaseHistoryService purchaseHistoryService;

    /**
     * 购买历史查询（管理端）
     * @param page
     * @param pageSize
     * @param userId
     * @param dishName
     * @param beginDate
     * @param endDate
     * @return
     */
    @GetMapping("/list")
    @ApiOperation("购买历史查询")
    public Result<PageResult> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            Long userId,
            String dishName,
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate beginDate,
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate) {
        log.info("管理端查询购买历史，page={}, pageSize={}, userId={}, dishName={}, beginDate={}, endDate={}",
                page, pageSize, userId, dishName, beginDate, endDate);
        PurchaseHistoryPageQueryDTO purchaseHistoryPageQueryDTO = new PurchaseHistoryPageQueryDTO();
        purchaseHistoryPageQueryDTO.setPage(page);
        purchaseHistoryPageQueryDTO.setPageSize(pageSize);
        purchaseHistoryPageQueryDTO.setUserId(userId);
        purchaseHistoryPageQueryDTO.setDishName(dishName);
        purchaseHistoryPageQueryDTO.setBeginDate(beginDate);
        purchaseHistoryPageQueryDTO.setEndDate(endDate);
        PageResult pageResult = purchaseHistoryService.pageQuery4Admin(purchaseHistoryPageQueryDTO);
        return Result.success(pageResult);
    }

    /**
     * 菜品购买统计
     * @param page
     * @param pageSize
     * @param dishName
     * @param beginDate
     * @param endDate
     * @param sortType 排序方式：1-按购买次数降序 2-按购买数量降序 3-按购买金额降序
     * @return
     */
    @GetMapping("/statistics")
    @ApiOperation("菜品购买统计")
    public Result<PageResult> statistics(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            String dishName,
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate beginDate,
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate,
            @RequestParam(defaultValue = "2") Integer sortType) {
        log.info("菜品购买统计，page={}, pageSize={}, dishName={}, beginDate={}, endDate={}, sortType={}",
                page, pageSize, dishName, beginDate, endDate, sortType);
        DishPurchaseStatisticsDTO dishPurchaseStatisticsDTO = new DishPurchaseStatisticsDTO();
        dishPurchaseStatisticsDTO.setPage(page);
        dishPurchaseStatisticsDTO.setPageSize(pageSize);
        dishPurchaseStatisticsDTO.setDishName(dishName);
        dishPurchaseStatisticsDTO.setBeginDate(beginDate);
        dishPurchaseStatisticsDTO.setEndDate(endDate);
        dishPurchaseStatisticsDTO.setSortType(sortType);
        PageResult pageResult = purchaseHistoryService.dishStatistics(dishPurchaseStatisticsDTO);
        return Result.success(pageResult);
    }
}
