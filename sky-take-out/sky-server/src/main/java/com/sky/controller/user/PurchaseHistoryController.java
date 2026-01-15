package com.sky.controller.user;

import com.sky.context.BaseContext;
import com.sky.entity.PurchaseHistory;
import com.sky.result.Result;
import com.sky.service.PurchaseHistoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 用户端 - 购买历史控制器
 */
@RestController("userPurchaseHistoryController")
@RequestMapping("/user/purchase-history")
@Api(tags = "C端 - 购买历史接口")
@Slf4j
public class PurchaseHistoryController {

    @Autowired
    private PurchaseHistoryService purchaseHistoryService;

    /**
     * 查询用户的购买历史
     * @return
     */
    @GetMapping("/list")
    @ApiOperation("查询购买历史")
    public Result<List<PurchaseHistory>> list() {
        Long userId = BaseContext.getCurrentId();
        log.info("用户{}查询购买历史", userId);
        List<PurchaseHistory> purchaseHistories = purchaseHistoryService.listByUserId(userId);
        return Result.success(purchaseHistories);
    }
}