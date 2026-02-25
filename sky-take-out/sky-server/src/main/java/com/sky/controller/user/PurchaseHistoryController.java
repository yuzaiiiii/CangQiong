package com.sky.controller.user;

import com.sky.context.BaseContext;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.PurchaseHistoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController("userPurchaseHistoryController")
@RequestMapping("/user/purchase-history")
@Slf4j
@Api(tags = "C端购买历史相关接口")
public class PurchaseHistoryController {

    @Autowired
    private PurchaseHistoryService purchaseHistoryService;

    @GetMapping("/page")
    @ApiOperation("查询购买历史")
    public Result<PageResult> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize) {
        Long userId = BaseContext.getCurrentId();
        log.info("查询用户购买历史, userId: {}, page: {}, pageSize: {}", userId, page, pageSize);
        PageResult pageResult = purchaseHistoryService.pageQuery(page, pageSize, userId);
        return Result.success(pageResult);
    }
}
