package com.sky.controller.user;

import com.github.pagehelper.Page;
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

import java.util.List;

@RestController
@RequestMapping("/user/purchase")
@Slf4j
@Api(tags = "用户购买历史相关接口")
public class PurchaseHistoryController {

    @Autowired
    private PurchaseHistoryService purchaseHistoryService;

    @PostMapping("/add")
    @ApiOperation("添加购买历史")
    public Result<Void> add(@RequestBody PurchaseHistoryDTO purchaseHistoryDTO) {
        log.info("添加购买历史：{}", purchaseHistoryDTO);
        purchaseHistoryService.addPurchaseHistory(purchaseHistoryDTO);
        return Result.success();
    }

    @GetMapping("/page")
    @ApiOperation("分页查询购买历史")
    public Result<PageResult> pageQuery(@RequestParam(defaultValue = "1") Integer page,
                                         @RequestParam(defaultValue = "10") Integer pageSize) {
        log.info("分页查询购买历史：page={}, pageSize={}", page, pageSize);
        Page<PurchaseHistoryVO> purchaseHistoryPage = purchaseHistoryService.pageQuery(page, pageSize);
        return Result.success(new PageResult(purchaseHistoryPage.getTotal(), purchaseHistoryPage.getResult()));
    }

    @GetMapping("/list")
    @ApiOperation("查询所有购买历史")
    public Result<List<PurchaseHistoryVO>> list() {
        log.info("查询所有购买历史");
        List<PurchaseHistoryVO> purchaseHistoryList = purchaseHistoryService.list();
        return Result.success(purchaseHistoryList);
    }
}
