package com.sky.controller.user;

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

    @GetMapping("/history")
    @ApiOperation("获取历史备注")
    public Result<List<UserRemark>> getHistoryRemarks() {
        log.info("获取历史备注");
        List<UserRemark> list = userRemarkService.getHistoryRemarks();
        return Result.success(list);
    }

    @PostMapping("/save")
    @ApiOperation("保存备注")
    public Result saveRemark(@RequestBody String remark) {
        log.info("保存备注：{}", remark);
        userRemarkService.saveRemark(remark);
        return Result.success();
    }
}
