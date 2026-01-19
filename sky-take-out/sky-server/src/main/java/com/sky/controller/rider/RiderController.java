package com.sky.controller.rider;

import com.sky.dto.RiderDTO;
import com.sky.dto.RiderLoginDTO;
import com.sky.dto.RiderPageQueryDTO;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.RiderService;
import com.sky.vo.RiderLoginVO;
import com.sky.vo.RiderVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rider")
@Slf4j
@Api(tags = "骑手管理接口")
public class RiderController {

    @Autowired
    private RiderService riderService;

    @PostMapping("/login")
    @ApiOperation("骑手登录")
    public Result<RiderLoginVO> login(@RequestBody RiderLoginDTO riderLoginDTO) {
        log.info("骑手登录：{}", riderLoginDTO);
        RiderLoginVO riderLoginVO = riderService.login(riderLoginDTO);
        return Result.success(riderLoginVO);
    }

    @PostMapping("/logout")
    @ApiOperation("骑手退出")
    public Result logout() {
        return Result.success();
    }

    @PostMapping
    @ApiOperation("新增骑手")
    public Result save(@RequestBody RiderDTO riderDTO) {
        log.info("新增骑手：{}", riderDTO);
        riderService.save(riderDTO);
        return Result.success();
    }

    @GetMapping("/page")
    @ApiOperation("分页查询")
    public Result<PageResult> page(RiderPageQueryDTO riderPageQueryDTO) {
        log.info("分页查询：{}", riderPageQueryDTO);
        PageResult pageResult = riderService.pageQuery(riderPageQueryDTO);
        return Result.success(pageResult);
    }

    @PutMapping
    @ApiOperation("编辑骑手")
    public Result update(@RequestBody RiderDTO riderDTO) {
        log.info("编辑骑手：{}", riderDTO);
        riderService.update(riderDTO);
        return Result.success();
    }

    @PostMapping("/status/{status}")
    @ApiOperation("启用禁用骑手账号")
    public Result startOrStop(@PathVariable Integer status, @RequestParam Long id) {
        log.info("启用禁用骑手账号：{},{}", status, id);
        riderService.startOrStop(status, id);
        return Result.success();
    }

    @GetMapping("/{id}")
    @ApiOperation("根据id查询骑手")
    public Result<RiderVO> getById(@PathVariable Long id) {
        log.info("根据id查询骑手：{}", id);
        RiderVO riderVO = riderService.getById(id);
        return Result.success(riderVO);
    }
}
