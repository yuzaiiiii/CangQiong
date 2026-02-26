package com.sky.controller.user;

import com.sky.dto.DeliveryDistanceDTO;
import com.sky.result.Result;
import com.sky.service.DeliveryService;
import com.sky.vo.DeliveryDistanceVO;
import com.sky.vo.RiderLocationVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController("userDeliveryController")
@RequestMapping("/user/delivery")
@Api(tags = "用户端配送相关接口")
@Slf4j
public class DeliveryController {

    @Autowired
    private DeliveryService deliveryService;

    @PostMapping("/checkDistance")
    @ApiOperation("检查配送距离")
    public Result<DeliveryDistanceVO> checkDeliveryDistance(@RequestBody DeliveryDistanceDTO deliveryDistanceDTO) {
        log.info("检查配送距离，地址簿ID：{}", deliveryDistanceDTO.getAddressBookId());
        DeliveryDistanceVO vo = deliveryService.checkDeliveryDistance(deliveryDistanceDTO);
        return Result.success(vo);
    }

    @GetMapping("/riderLocation/{orderId}")
    @ApiOperation("获取骑手实时位置")
    public Result<RiderLocationVO> getRiderLocation(@PathVariable Long orderId) {
        log.info("获取骑手实时位置，订单ID：{}", orderId);
        RiderLocationVO vo = deliveryService.getRiderLocationByOrderId(orderId);
        return Result.success(vo);
    }
}
