package com.sky.controller.rider;

import com.sky.dto.OrdersRiderDTO;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.OrderService;
import com.sky.vo.OrderVO;
import com.sky.vo.OrderWithRiderVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController("riderOrderController")
@RequestMapping("/rider/order")
@Slf4j
@Api(tags = "骑手端订单相关接口")
public class OrderController {

    @Autowired
    private OrderService orderService;

    /**
     * 查看待接单订单
     * 
     * @param page
     * @param pageSize
     * @return
     */
    @GetMapping("/pending")
    @ApiOperation("查看待接单订单")
    public Result<PageResult> getPendingOrders(@RequestParam(defaultValue = "1") int page,
                                               @RequestParam(defaultValue = "10") int pageSize) {
        log.info("骑手查看待接单订单，页码：{}，每页数量：{}", page, pageSize);
        PageResult pageResult = orderService.getPendingOrders(page, pageSize);
        return Result.success(pageResult);
    }

    /**
     * 骑手接单
     * 
     * @param ordersRiderDTO
     * @return
     */
    @PutMapping("/accept")
    @ApiOperation("骑手接单")
    public Result acceptOrder(@RequestBody OrdersRiderDTO ordersRiderDTO) {
        log.info("骑手接单，订单ID：{}，骑手ID：{}", ordersRiderDTO.getOrderId(), ordersRiderDTO.getRiderId());
        orderService.riderAcceptOrder(ordersRiderDTO);
        return Result.success();
    }

    /**
     * 骑手取餐
     * 
     * @param id
     * @return
     */
    @PutMapping("/pickup/{id}")
    @ApiOperation("骑手取餐")
    public Result pickupOrder(@PathVariable("id") Long id) {
        log.info("骑手取餐，订单ID：{}", id);
        orderService.riderPickupOrder(id);
        return Result.success();
    }

    /**
     * 骑手完成订单
     * 
     * @param id
     * @return
     */
    @PutMapping("/complete/{id}")
    @ApiOperation("骑手完成订单")
    public Result completeOrder(@PathVariable("id") Long id) {
        log.info("骑手完成订单，订单ID：{}", id);
        orderService.riderCompleteOrder(id);
        return Result.success();
    }

    /**
     * 查看自己的订单
     * 
     * @param page
     * @param pageSize
     * @param status   订单状态 3已接单 4派送中 5已完成
     * @return
     */
    @GetMapping("/my")
    @ApiOperation("查看骑手自己的订单")
    public Result<PageResult> getMyOrders(@RequestParam(defaultValue = "1") int page,
                                          @RequestParam(defaultValue = "10") int pageSize,
                                          @RequestParam(required = false) Integer status) {
        log.info("骑手查看自己的订单，页码：{}，每页数量：{}，状态：{}", page, pageSize, status);
        PageResult pageResult = orderService.getRiderOrders(page, pageSize, status);
        return Result.success(pageResult);
    }

    /**
     * 查看订单详情（包含骑手信息）
     * 
     * @param id
     * @return
     */
    @GetMapping("/details/{id}")
    @ApiOperation("查看订单详情")
    public Result<OrderWithRiderVO> getOrderDetails(@PathVariable("id") Long id) {
        log.info("骑手查看订单详情，订单ID：{}", id);
        OrderWithRiderVO orderWithRiderVO = orderService.getOrderWithRider(id);
        return Result.success(orderWithRiderVO);
    }
}
