package com.sky.controller.user;

import com.sky.dto.DeliveryRangeDTO;
import com.sky.result.Result;
import com.sky.service.DeliveryService;
import com.sky.vo.DeliveryInfoVO;
import com.sky.vo.OrderDeliveryVO;
import com.sky.vo.RiderLocationVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 用户端配送接口
 */
@RestController("userDeliveryController")
@RequestMapping("/user/delivery")
@Api(tags = "用户端配送接口")
@Slf4j
public class DeliveryController {

    @Autowired
    private DeliveryService deliveryService;

    /**
     * 检查配送范围
     */
    @PostMapping("/checkRange")
    @ApiOperation("检查配送范围")
    public Result<DeliveryInfoVO> checkDeliveryRange(@RequestBody DeliveryRangeDTO deliveryRangeDTO) {
        log.info("检查配送范围: {}", deliveryRangeDTO);
        DeliveryInfoVO deliveryInfoVO = deliveryService.checkDeliveryRange(deliveryRangeDTO);
        return Result.success(deliveryInfoVO);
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
     * 获取订单配送信息(包含剩余时间、距离等)
     */
    @GetMapping("/info/{orderId}")
    @ApiOperation("获取订单配送信息")
    public Result<OrderDeliveryVO> getOrderDeliveryInfo(@PathVariable Long orderId) {
        log.info("获取订单配送信息, 订单id: {}", orderId);
        OrderDeliveryVO orderDeliveryVO = deliveryService.getOrderDeliveryInfo(orderId);
        return Result.success(orderDeliveryVO);
    }
}
