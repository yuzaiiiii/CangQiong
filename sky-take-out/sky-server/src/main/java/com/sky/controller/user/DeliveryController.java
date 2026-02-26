package com.sky.controller.user;

import com.sky.dto.DeliveryInfoDTO;
import com.sky.result.Result;
import com.sky.service.DeliveryService;
import com.sky.service.RiderService;
import com.sky.vo.DeliveryRangeVO;
import com.sky.vo.RiderLocationVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController("userDeliveryController")
@RequestMapping("/user/delivery")
@Api(tags = "用户端配送相关接口")
@Slf4j
public class DeliveryController {

    @Autowired
    private DeliveryService deliveryService;

    @Autowired
    private RiderService riderService;

    @PostMapping("/checkRange")
    @ApiOperation("检查配送范围")
    public Result<DeliveryRangeVO> checkDeliveryRange(@RequestBody DeliveryInfoDTO deliveryInfoDTO) {
        log.info("检查配送范围：{}", deliveryInfoDTO);
        DeliveryRangeVO deliveryRangeVO = deliveryService.checkDeliveryRange(deliveryInfoDTO);
        return Result.success(deliveryRangeVO);
    }

    @GetMapping("/checkRange/{addressId}")
    @ApiOperation("根据地址ID检查配送范围")
    public Result<DeliveryRangeVO> checkDeliveryRangeByAddressId(
            @PathVariable Long addressId,
            @RequestParam BigDecimal shopLongitude,
            @RequestParam BigDecimal shopLatitude) {
        log.info("根据地址ID检查配送范围：addressId={}, shopLongitude={}, shopLatitude={}",
                addressId, shopLongitude, shopLatitude);
        DeliveryRangeVO deliveryRangeVO = deliveryService.checkDeliveryRangeByAddressId(addressId, shopLongitude, shopLatitude);
        return Result.success(deliveryRangeVO);
    }

    @GetMapping("/rider/location/{orderId}")
    @ApiOperation("查询骑手实时位置及剩余配送时间")
    public Result<RiderLocationVO> getRiderLocation(@PathVariable Long orderId) {
        log.info("查询骑手实时位置及剩余配送时间：orderId={}", orderId);
        RiderLocationVO riderLocationVO = riderService.getRiderLocationByOrderId(orderId);
        return Result.success(riderLocationVO);
    }
}
