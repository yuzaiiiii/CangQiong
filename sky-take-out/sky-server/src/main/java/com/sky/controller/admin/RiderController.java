package com.sky.controller.admin;

import com.sky.constant.JwtClaimsConstant;
import com.sky.dto.RiderDTO;
import com.sky.dto.RiderLoginDTO;
import com.sky.dto.RiderPageQueryDTO;
import com.sky.entity.Rider;
import com.sky.properties.JwtProperties;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.RiderService;
import com.sky.utils.JwtUtil;
import com.sky.vo.RiderLoginVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin/rider")
@Slf4j
@Api(tags = "骑手相关接口")
public class RiderController {

    @Autowired
    private RiderService riderService;
    @Autowired
    private JwtProperties jwtProperties;

    @PostMapping("/login")
    @ApiOperation(value = "骑手登录")
    public Result<RiderLoginVO> login(@RequestBody RiderLoginDTO riderLoginDTO) {
        log.info("骑手登录：{}", riderLoginDTO);
        Rider rider = riderService.login(riderLoginDTO);

        Map<String, Object> claims = new HashMap<>();
        claims.put(JwtClaimsConstant.RIDER_ID, rider.getId());
        String token = JwtUtil.createJWT(
                jwtProperties.getAdminSecretKey(),
                jwtProperties.getAdminTtl(),
                claims);

        RiderLoginVO riderLoginVO = RiderLoginVO.builder()
                .id(rider.getId())
                .userName(rider.getUsername())
                .name(rider.getName())
                .phone(rider.getPhone())
                .licensePlate(rider.getLicensePlate())
                .token(token)
                .build();

        return Result.success(riderLoginVO);
    }

    @PostMapping("/logout")
    @ApiOperation(value = "骑手退出")
    public Result<String> logout() {
        return Result.success();
    }

    @PostMapping
    @ApiOperation(value = "新增骑手")
    public Result save(@RequestBody RiderDTO riderDTO) {
        log.info("新增骑手{}", riderDTO);
        riderService.save(riderDTO);
        return Result.success();
    }

    @GetMapping("/page")
    @ApiOperation(value = "骑手分页查询")
    public Result<PageResult> page(RiderPageQueryDTO riderPageQueryDTO) {
        log.info("骑手分页查询，参数为{}", riderPageQueryDTO);
        PageResult pageResult = riderService.pageQuery(riderPageQueryDTO);
        return Result.success(pageResult);
    }

    @PostMapping("/status/{status}")
    @ApiOperation(value = "启用禁用状态")
    public Result startOrStop(@PathVariable Integer status, Long id) {
        log.info("启用禁用状态：{},{}", status, id);
        riderService.startOrStop(status, id);
        return Result.success();
    }

    @GetMapping("/{id}")
    @ApiOperation("根据id查询骑手信息")
    public Result<Rider> getById(@PathVariable Long id) {
        log.info("根据id:{},查询骑手信息", id);
        Rider rider = riderService.getById(id);
        return Result.success(rider);
    }

    @PutMapping
    @ApiOperation("编辑骑手信息")
    public Result update(@RequestBody RiderDTO riderDTO) {
        log.info("编辑骑手信息：{}", riderDTO);
        riderService.update(riderDTO);
        return Result.success();
    }

    @GetMapping("/best-available")
    @ApiOperation("选择最佳可用骑手")
    public Result<Rider> selectBestAvailableRider() {
        Rider rider = riderService.selectBestAvailableRider();
        return Result.success(rider);
    }
}