package com.sky.controller.user;

import com.sky.dto.PurchaseHistoryDTO;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.PurchaseHistoryService;
import com.sky.vo.PurchaseHistoryVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 用户端-购买历史控制器
 */
@RestController("userPurchaseHistoryController")
@RequestMapping("/user/purchase-history")
@Slf4j
@Api(tags = "用户端-购买历史接口")
public class PurchaseHistoryController {

    @Autowired
    private PurchaseHistoryService purchaseHistoryService;

    /**
     * 分页查询购买历史
     * @param purchaseHistoryDTO
     * @return
     */
    @GetMapping("/page")
    @ApiOperation("分页查询购买历史")
    public Result<PageResult> page(PurchaseHistoryDTO purchaseHistoryDTO) {
        log.info("分页查询购买历史，参数：{}", purchaseHistoryDTO);
        PageResult pageResult = purchaseHistoryService.pageQuery(purchaseHistoryDTO);
        return Result.success(pageResult);
    }

    /**
     * 根据订单id查询购买历史详情
     * @param orderId
     * @return
     */
    @GetMapping("/detail/{orderId}")
    @ApiOperation("查询购买历史详情")
    public Result<PurchaseHistoryVO> detail(@PathVariable("orderId") Long orderId) {
        log.info("查询购买历史详情，订单id：{}", orderId);
        PurchaseHistoryVO vo = purchaseHistoryService.getByOrderId(orderId);
        return Result.success(vo);
    }
}
