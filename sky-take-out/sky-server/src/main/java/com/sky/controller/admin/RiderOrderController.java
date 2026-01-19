package com.sky.controller.admin;

import com.sky.constant.JwtClaimsConstant;
import com.sky.context.BaseContext;
import com.sky.entity.Orders;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.RiderOrderService;
import com.sky.vo.OrderVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin/rider/order")
@Slf4j
@Api(tags = "骑手订单操作接口")
public class RiderOrderController {

    @Autowired
    private RiderOrderService riderOrderService;

    @GetMapping("/assigned")
    @ApiOperation("获取骑手已分配的订单")
    public Result<List<Orders>> getAssignedOrders() {
        Long riderId = BaseContext.getCurrentId();
        List<Orders> orders = riderOrderService.getAssignedOrders(riderId);
        return Result.success(orders);
    }

    @GetMapping("/available")
    @ApiOperation("获取可用订单列表")
    public Result<List<Orders>> getAvailableOrders() {
        List<Orders> orders = riderOrderService.getAvailableOrders();
        return Result.success(orders);
    }

    @PostMapping("/assign/{orderId}")
    @ApiOperation("骑手接单")
    public Result assignOrder(@PathVariable Long orderId) {
        Long riderId = BaseContext.getCurrentId();
        riderOrderService.assignOrderToRider(orderId, riderId);
        return Result.success();
    }

    @PostMapping("/start/{orderId}")
    @ApiOperation("开始配送")
    public Result startDelivery(@PathVariable Long orderId) {
        riderOrderService.startDelivery(orderId);
        return Result.success();
    }

    @PostMapping("/complete/{orderId}")
    @ApiOperation("完成配送")
    public Result completeDelivery(@PathVariable Long orderId) {
        riderOrderService.completeDelivery(orderId);
        return Result.success();
    }

    @GetMapping("/detail/{orderId}")
    @ApiOperation("获取订单详情")
    public Result<OrderVO> getOrderDetail(@PathVariable Long orderId) {
        OrderVO orderVO = riderOrderService.getOrderDetail(orderId);
        return Result.success(orderVO);
    }
}