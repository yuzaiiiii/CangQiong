package com.sky.controller.user;

import com.sky.entity.RemarkHistory;
import com.sky.result.Result;
import com.sky.service.RemarkHistoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/remarkHistory")
@Slf4j
@Api(tags = "C端历史备注相关接口")
public class RemarkHistoryController {

    @Autowired
    private RemarkHistoryService remarkHistoryService;

    @PostMapping("/add")
    @ApiOperation("添加备注到历史记录")
    public Result add(@RequestBody String remark) {
        log.info("添加备注到历史记录：{}", remark);
        remarkHistoryService.addRemark(remark);
        return Result.success();
    }

    @GetMapping("/list")
    @ApiOperation("获取历史备注列表")
    public Result<List<RemarkHistory>> list(@RequestParam(defaultValue = "10") Integer limit) {
        log.info("获取历史备注列表，限制数量：{}", limit);
        List<RemarkHistory> list = remarkHistoryService.getRemarkHistory(limit);
        return Result.success(list);
    }

    @DeleteMapping("/delete/{id}")
    @ApiOperation("删除历史备注")
    public Result delete(@PathVariable Long id) {
        log.info("删除历史备注，id：{}", id);
        remarkHistoryService.deleteRemark(id);
        return Result.success();
    }
}