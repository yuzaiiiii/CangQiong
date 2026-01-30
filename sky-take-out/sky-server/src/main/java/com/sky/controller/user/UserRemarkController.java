package com.sky.controller.user;

import com.sky.dto.UserRemarkDTO;
import com.sky.entity.UserRemark;
import com.sky.result.Result;
import com.sky.service.UserRemarkService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/remark")
@Slf4j
@Api(tags = "C端用户备注相关接口")
public class UserRemarkController {

    @Autowired
    private UserRemarkService userRemarkService;

    @GetMapping("/list")
    @ApiOperation("获取用户历史备注列表")
    public Result<List<UserRemark>> list(@RequestParam(required = false) Long dishId, 
                                         @RequestParam(required = false) Long setmealId) {
        log.info("获取用户历史备注列表，菜品ID：{}，套餐ID：{}", dishId, setmealId);
        List<UserRemark> list = userRemarkService.list(dishId, setmealId);
        return Result.success(list);
    }

    @PostMapping("/add")
    @ApiOperation("添加用户备注")
    public Result add(@RequestBody UserRemarkDTO userRemarkDTO) {
        log.info("添加用户备注：{}", userRemarkDTO);
        userRemarkService.addRemark(userRemarkDTO);
        return Result.success();
    }

    @PostMapping("/use/{id}")
    @ApiOperation("使用备注（增加使用次数）")
    public Result use(@PathVariable Long id) {
        log.info("使用备注，ID：{}", id);
        userRemarkService.useRemark(id);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    @ApiOperation("删除用户备注")
    public Result delete(@PathVariable Long id) {
        log.info("删除用户备注，ID：{}", id);
        userRemarkService.deleteRemark(id);
        return Result.success();
    }
}