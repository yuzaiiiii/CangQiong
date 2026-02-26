package com.sky.controller.admin;

import com.sky.dto.RiderAssignDTO;
import com.sky.dto.RiderDTO;
import com.sky.dto.RiderLocationDTO;
import com.sky.result.Result;
import com.sky.service.DeliveryService;
import com.sky.vo.RiderLocationVO;
import com.sky.vo.RiderVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 管理端配送接口
 */
@RestController("adminDeliveryController")
@RequestMapping("/admin/delivery")
@Api(tags = "管理端配送接口")
@Slf4j
public class DeliveryController {

    @Autowired
    private DeliveryService deliveryService;

    /**
     * 分配骑手
     */
    @PostMapping("/assignRider")
    @ApiOperation("分配骑手")
    public Result assignRider(@RequestBody RiderAssignDTO riderAssignDTO) {
        log.info("分配骑手: {}", riderAssignDTO);
        deliveryService.assignRider(riderAssignDTO);
        return Result.success();
    }

    /**
     * 更新骑手位置
     */
    @PostMapping("/updateRiderLocation")
    @ApiOperation("更新骑手位置")
    public Result updateRiderLocation(@RequestBody RiderLocationDTO riderLocationDTO) {
        log.info("更新骑手位置: {}", riderLocationDTO);
        deliveryService.updateRiderLocation(riderLocationDTO);
        return Result.success();
    }

    /**
     * 获取骑手实时位置
     */
    @GetMapping("/riderLocation/{orderId}")
    @ApiOperation("获取骑手实时位置")
    public Result<RiderLocationVO> getRiderLocation(@PathVariable Long orderId) {
        log.info("获取骑手位置, 订单id: {}", orderId);
        RiderLocationVO riderLocationVO = deliveryService.getRiderLocation(orderId);
        return Result.success(riderLocationVO);
    }

    /**
     * 骑手取餐
     */
    @PutMapping("/pickup/{orderId}")
    @ApiOperation("骑手取餐")
    public Result pickupOrder(@PathVariable Long orderId) {
        log.info("骑手取餐, 订单id: {}", orderId);
        deliveryService.pickupOrder(orderId);
        return Result.success();
    }

    /**
     * 完成配送
     */
    @PutMapping("/complete/{orderId}")
    @ApiOperation("完成配送")
    public Result completeDelivery(@PathVariable Long orderId) {
        log.info("完成配送, 订单id: {}", orderId);
        deliveryService.completeDelivery(orderId);
        return Result.success();
    }

    /**
     * 获取可用骑手列表
     */
    @GetMapping("/availableRiders")
    @ApiOperation("获取可用骑手列表")
    public Result<List<RiderVO>> getAvailableRiders() {
        log.info("获取可用骑手列表");
        List<RiderVO> riders = deliveryService.getAvailableRiders();
        return Result.success(riders);
    }

    /**
     * 获取推荐骑手
     */
    @GetMapping("/recommendedRider/{orderId}")
    @ApiOperation("获取推荐骑手")
    public Result<RiderVO> getRecommendedRider(@PathVariable Long orderId) {
        log.info("获取推荐骑手, 订单id: {}", orderId);
        RiderVO riderVO = deliveryService.getRecommendedRider(orderId);
        return Result.success(riderVO);
    }
}
