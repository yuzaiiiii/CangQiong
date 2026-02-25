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
@Api(tags = "用户端购买历史相关接口")
@Slf4j
public class PurchaseHistoryController {

    @Autowired
    private PurchaseHistoryService purchaseHistoryService;

    @GetMapping("/page")
    @ApiOperation("用户购买历史分页查询")
    public Result<PageResult> page(PurchaseHistoryPageQueryDTO dto) {
        log.info("用户购买历史分页查询: {}", dto);
        PageResult pageResult = purchaseHistoryService.pageQuery(dto);
        return Result.success(pageResult);
    }

    @GetMapping("/list")
    @ApiOperation("获取用户所有购买历史")
    public Result<List<PurchaseHistoryVO>> list() {
        log.info("获取用户所有购买历史");
        Long userId = com.sky.context.BaseContext.getCurrentId();
        List<PurchaseHistoryVO> list = purchaseHistoryService.getByUserId(userId);
        return Result.success(list);
    }
}
