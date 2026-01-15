package com.sky.controller.user;

import com.sky.dto.PurchaseHistoryPageQueryDTO;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.PurchaseHistoryService;
import com.sky.vo.PurchaseHistoryVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController("userPurchaseHistoryController")
@RequestMapping("/user/purchaseHistory")
@Api(tags = "用户购买历史接口")
@Slf4j
public class PurchaseHistoryController {

    @Autowired
    private PurchaseHistoryService purchaseHistoryService;

    @GetMapping("/page")
    @ApiOperation("分页查询购买历史")
    public Result<PageResult> page(PurchaseHistoryPageQueryDTO purchaseHistoryPageQueryDTO) {
        log.info("分页查询购买历史，参数为：{}", purchaseHistoryPageQueryDTO);
        PageResult pageResult = purchaseHistoryService.pageQuery(purchaseHistoryPageQueryDTO);
        return Result.success(pageResult);
    }

    @GetMapping("/{id}")
    @ApiOperation("根据id查询购买历史详情")
    public Result<PurchaseHistoryVO> getById(@PathVariable Long id) {
        log.info("根据id查询购买历史详情，id为：{}", id);
        PurchaseHistoryVO purchaseHistoryVO = purchaseHistoryService.getById(id);
        return Result.success(purchaseHistoryVO);
    }
}
