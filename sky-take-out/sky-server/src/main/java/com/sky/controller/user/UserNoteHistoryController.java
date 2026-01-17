package com.sky.controller.user;

import com.sky.result.Result;
import com.sky.service.UserNoteHistoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user/noteHistory")
@Slf4j
@Api(tags = "C端用户历史备注相关接口")
public class UserNoteHistoryController {

    @Autowired
    private UserNoteHistoryService userNoteHistoryService;

    @GetMapping("/list")
    @ApiOperation("获取用户历史备注列表")
    public Result<List<String>> list() {
        List<String> noteHistory = userNoteHistoryService.getNoteHistory();
        return Result.success(noteHistory);
    }
}
