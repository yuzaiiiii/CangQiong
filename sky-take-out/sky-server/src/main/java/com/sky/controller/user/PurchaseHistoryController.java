package com.sky.controller.user;

import com.sky.context.BaseContext;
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
@RequestMapping("/user/purchase-history")
@Api(tags = "用户购买历史相关接口")
@Slf4j
public class PurchaseHistoryController {

    @Autowired
    private PurchaseHistoryService purchaseHistoryService;

    @GetMapping("/page")
    @ApiOperation("分页查询购买历史")
    public Result<PageResult> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String name) {

        PurchaseHistoryPageQueryDTO purchaseHistoryPageQueryDTO = new PurchaseHistoryPageQueryDTO();
        purchaseHistoryPageQueryDTO.setPage(page);
        purchaseHistoryPageQueryDTO.setPageSize(pageSize);
        purchaseHistoryPageQueryDTO.setUserId(BaseContext.getCurrentId());
        purchaseHistoryPageQueryDTO.setName(name);

        PageResult pageResult = purchaseHistoryService.pageQuery(purchaseHistoryPageQueryDTO);
        return Result.success(pageResult);
    }

    @GetMapping("/{id}")
    @ApiOperation("根据id查询购买历史详情")
    public Result<PurchaseHistoryVO> getById(@PathVariable Long id) {
        PurchaseHistoryVO purchaseHistoryVO = new PurchaseHistoryVO();
        var purchaseHistory = purchaseHistoryService.getById(id);
        if (purchaseHistory != null) {
            purchaseHistoryVO.setId(purchaseHistory.getId());
            purchaseHistoryVO.setUserId(purchaseHistory.getUserId());
            purchaseHistoryVO.setOrderId(purchaseHistory.getOrderId());
            purchaseHistoryVO.setDishId(purchaseHistory.getDishId());
            purchaseHistoryVO.setSetmealId(purchaseHistory.getSetmealId());
            purchaseHistoryVO.setName(purchaseHistory.getName());
            purchaseHistoryVO.setImage(purchaseHistory.getImage());
            purchaseHistoryVO.setNumber(purchaseHistory.getNumber());
            purchaseHistoryVO.setAmount(purchaseHistory.getAmount());
            purchaseHistoryVO.setDishFlavor(purchaseHistory.getDishFlavor());
            purchaseHistoryVO.setPurchaseTime(purchaseHistory.getPurchaseTime());
            purchaseHistoryVO.setStatus(purchaseHistory.getStatus());
        }
        return Result.success(purchaseHistoryVO);
    }
}
