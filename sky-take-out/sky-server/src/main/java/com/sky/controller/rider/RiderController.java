package com.sky.controller.rider;

import com.sky.constant.JwtClaimsConstant;
import com.sky.dto.RiderDTO;
import com.sky.dto.RiderLoginDTO;
import com.sky.entity.Rider;
import com.sky.properties.JwtProperties;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.OrderService;
import com.sky.service.RiderService;
import com.sky.utils.JwtUtil;
import com.sky.vo.OrderVO;
import com.sky.vo.RiderLoginVO;
import com.sky.vo.RiderVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController("riderController")
@RequestMapping("/rider")
@Slf4j
@Api(tags = "骑手端接口")
public class RiderController {

    @Autowired
    private RiderService riderService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private JwtProperties jwtProperties;

    @PostMapping("/login")
    @ApiOperation("骑手登录")
    public Result<RiderLoginVO> login(@RequestBody RiderLoginDTO riderLoginDTO) {
        log.info("骑手登录：{}", riderLoginDTO);

        Rider rider = riderService.login(riderLoginDTO);

        Map<String, Object> claims = new HashMap<>();
        claims.put(JwtClaimsConstant.EMP_ID, rider.getId());
        String token = JwtUtil.createJWT(
                jwtProperties.getAdminSecretKey(),
                jwtProperties.getAdminTtl(),
                claims);

        RiderLoginVO riderLoginVO = RiderLoginVO.builder()
                .id(rider.getId())
                .userName(rider.getUsername())
                .name(rider.getName())
                .phone(rider.getPhone())
                .sex(rider.getSex())
                .idNumber(rider.getIdNumber())
                .vehicleType(rider.getVehicleType())
                .vehicleNumber(rider.getVehicleNumber())
                .status(rider.getStatus())
                .orderCount(rider.getOrderCount())
                .completedOrders(rider.getCompletedOrders())
                .token(token)
                .build();

        return Result.success(riderLoginVO);
    }

    @PostMapping("/register")
    @ApiOperation("骑手注册")
    public Result register(@RequestBody RiderDTO riderDTO) {
        log.info("骑手注册：{}", riderDTO);
        riderService.register(riderDTO);
        return Result.success();
    }

    @PostMapping("/logout")
    @ApiOperation("骑手退出")
    public Result<String> logout() {
        return Result.success();
    }

    @GetMapping("/orders/page")
    @ApiOperation("骑手查看订单列表")
    public Result<PageResult> page(int page, int pageSize, Integer status) {
        PageResult pageResult = orderService.pageQuery4Rider(page, pageSize, status);
        return Result.success(pageResult);
    }

    @GetMapping("/orders/details/{id}")
    @ApiOperation("骑手查看订单详情")
    public Result<OrderVO> details(@PathVariable("id") Long id) {
        OrderVO orderVO = orderService.details(id);
        return Result.success(orderVO);
    }

    @PutMapping("/orders/accept/{id}")
    @ApiOperation("骑手接单")
    public Result acceptOrder(@PathVariable("id") Long id) {
        orderService.riderAcceptOrder(id);
        return Result.success();
    }

    @PutMapping("/orders/complete/{id}")
    @ApiOperation("骑手完成订单")
    public Result completeOrder(@PathVariable("id") Long id) {
        orderService.riderCompleteOrder(id);
        return Result.success();
    }

    @GetMapping("/profile")
    @ApiOperation("骑手查看个人信息")
    public Result<RiderVO> getProfile() {
        Long riderId = com.sky.context.BaseContext.getCurrentId();
        Rider rider = riderService.getById(riderId);
        RiderVO riderVO = new RiderVO();
        BeanUtils.copyProperties(rider, riderVO);
        return Result.success(riderVO);
    }

    @PutMapping("/profile")
    @ApiOperation("骑手修改个人信息")
    public Result updateProfile(@RequestBody RiderDTO riderDTO) {
        riderService.update(riderDTO);
        return Result.success();
    }
}
