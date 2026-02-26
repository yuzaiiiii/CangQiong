package com.sky.controller.admin;

import com.sky.dto.RiderAcceptOrderDTO;
import com.sky.dto.RiderLocationDTO;
import com.sky.entity.Rider;
import com.sky.result.Result;
import com.sky.service.RiderService;
import com.sky.vo.RiderLocationVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController("adminRiderController")
@RequestMapping("/admin/rider")
@Slf4j
@Api(tags = "管理端骑手管理接口")
public class RiderController {

    @Autowired
    private RiderService riderService;

    @GetMapping("/{id}")
    @ApiOperation("根据ID查询骑手信息")
    public Result<Rider> getById(@PathVariable Long id) {
        log.info("查询骑手信息：id={}", id);
        Rider rider = riderService.getById(id);
        return Result.success(rider);
    }

    @PutMapping("/location")
    @ApiOperation("更新骑手实时位置")
    public Result updateLocation(@RequestBody RiderLocationDTO riderLocationDTO) {
        log.info("更新骑手实时位置：{}", riderLocationDTO);
        riderService.updateLocation(riderLocationDTO);
        return Result.success();
    }

    @GetMapping("/location/{orderId}")
    @ApiOperation("根据订单ID查询骑手位置")
    public Result<RiderLocationVO> getRiderLocation(@PathVariable Long orderId) {
        log.info("根据订单ID查询骑手位置：orderId={}", orderId);
        RiderLocationVO riderLocationVO = riderService.getRiderLocationByOrderId(orderId);
        return Result.success(riderLocationVO);
    }

    @PostMapping("/accept")
    @ApiOperation("骑手接单")
    public Result acceptOrder(@RequestBody RiderAcceptOrderDTO riderAcceptOrderDTO) {
        log.info("骑手接单：{}", riderAcceptOrderDTO);
        riderService.acceptOrder(riderAcceptOrderDTO);
        return Result.success();
    }
}
