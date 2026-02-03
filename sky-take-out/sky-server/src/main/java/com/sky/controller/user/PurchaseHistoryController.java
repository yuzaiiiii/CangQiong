package com.sky.controller.user;

import com.sky.dto.PurchaseHistoryPageQueryDTO;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.PurchaseHistoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户端购买历史Controller
 */
@RestController("userPurchaseHistoryController")
@RequestMapping("/user/purchase-history")
@Api(tags = "用户端购买历史相关接口")
@Slf4j
public class PurchaseHistoryController {

    @Autowired
    private PurchaseHistoryService purchaseHistoryService;

    /**
     * 用户查看购买历史
     * @param page
     * @param pageSize
     * @param dishName
     * @return
     */
    @GetMapping("/list")
    @ApiOperation("用户查看购买历史")
    public Result<PageResult> list(int page, int pageSize, String dishName) {
        log.info("用户查看购买历史，page={}, pageSize={}, dishName={}", page, pageSize, dishName);
        PurchaseHistoryPageQueryDTO purchaseHistoryPageQueryDTO = new PurchaseHistoryPageQueryDTO();
        purchaseHistoryPageQueryDTO.setPage(page);
        purchaseHistoryPageQueryDTO.setPageSize(pageSize);
        purchaseHistoryPageQueryDTO.setDishName(dishName);
        PageResult pageResult = purchaseHistoryService.pageQuery(purchaseHistoryPageQueryDTO);
        return Result.success(pageResult);
    }
}
