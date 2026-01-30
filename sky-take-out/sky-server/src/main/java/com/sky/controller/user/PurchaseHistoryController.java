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

import java.util.List;

@RestController("userPurchaseHistoryController")
@RequestMapping("/user/purchaseHistory")
@Slf4j
@Api(tags = "用户端购买历史接口")
public class PurchaseHistoryController {

    @Autowired
    private PurchaseHistoryService purchaseHistoryService;

    /**
     * 分页查询购买历史
     * @param purchaseHistoryPageQueryDTO
     * @return
     */
    @GetMapping("/page")
    @ApiOperation("分页查询购买历史")
    public Result<PageResult> page(PurchaseHistoryPageQueryDTO purchaseHistoryPageQueryDTO) {
        log.info("分页查询购买历史：{}", purchaseHistoryPageQueryDTO);
        PageResult pageResult = purchaseHistoryService.pageQuery(purchaseHistoryPageQueryDTO);
        return Result.success(pageResult);
    }

    /**
     * 根据ID查询购买历史详情
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    @ApiOperation("根据ID查询购买历史详情")
    public Result<PurchaseHistoryVO> getById(@PathVariable Long id) {
        log.info("根据ID查询购买历史详情：{}", id);
        PurchaseHistoryVO purchaseHistoryVO = purchaseHistoryService.getPurchaseHistoryDetail(id);
        return Result.success(purchaseHistoryVO);
    }

    /**
     * 查询当前用户的购买历史
     * @return
     */
    @GetMapping("/list")
    @ApiOperation("查询当前用户的购买历史")
    public Result<List<PurchaseHistoryVO>> list() {
        log.info("查询当前用户的购买历史");
        List<PurchaseHistoryVO> purchaseHistoryList = purchaseHistoryService.getPurchaseHistoryByUserId(null);
        return Result.success(purchaseHistoryList);
    }
}