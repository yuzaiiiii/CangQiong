package com.sky.controller.admin;

import com.sky.entity.AddressBook;
import com.sky.entity.User;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.AddressBookService;
import com.sky.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 管理端 - 地址管理
 */
@RestController
@RequestMapping("/admin/addressBook")
@Slf4j
@Api(tags = "管理端 - 地址管理接口")
public class AddressBookController {

    @Autowired
    private AddressBookService addressBookService;

    /**
     * 条件查询地址列表
     * 支持根据用户ID、收货人、手机号等条件查询
     */
    @GetMapping("/list")
    @ApiOperation("条件查询地址列表")
    public Result<List<AddressBook>> list(AddressBook addressBook) {
        log.info("条件查询地址列表：{}", addressBook);
        List<AddressBook> list = addressBookService.list(addressBook);
        return Result.success(list);
    }

    /**
     * 根据ID查询地址详情
     */
    @GetMapping("/{id}")
    @ApiOperation("根据ID查询地址详情")
    public Result<AddressBook> getById(@PathVariable Long id) {
        log.info("根据ID查询地址详情：{}", id);
        AddressBook addressBook = addressBookService.getById(id);
        return Result.success(addressBook);
    }

    /**
     * 新增地址
     */
    @PostMapping
    @ApiOperation("新增地址")
    public Result save(@RequestBody AddressBook addressBook) {
        log.info("新增地址：{}", addressBook);
        addressBookService.save(addressBook);
        return Result.success();
    }

    /**
     * 修改地址
     */
    @PutMapping
    @ApiOperation("修改地址")
    public Result update(@RequestBody AddressBook addressBook) {
        log.info("修改地址：{}", addressBook);
        addressBookService.update(addressBook);
        return Result.success();
    }

    /**
     * 设置默认地址
     */
    @PutMapping("/default")
    @ApiOperation("设置默认地址")
    public Result setDefault(@RequestBody AddressBook addressBook) {
        log.info("设置默认地址：{}", addressBook);
        addressBookService.setDefault(addressBook);
        return Result.success();
    }

    /**
     * 根据ID删除地址
     */
    @DeleteMapping("/{id}")
    @ApiOperation("根据ID删除地址")
    public Result deleteById(@PathVariable Long id) {
        log.info("根据ID删除地址：{}", id);
        addressBookService.deleteById(id);
        return Result.success();
    }

    /**
     * 查询用户的所有地址
     */
    @GetMapping("/user/{userId}")
    @ApiOperation("查询用户的所有地址")
    public Result<List<AddressBook>> getByUserId(@PathVariable Long userId) {
        log.info("查询用户的所有地址，用户ID：{}", userId);
        AddressBook addressBook = new AddressBook();
        addressBook.setUserId(userId);
        List<AddressBook> list = addressBookService.list(addressBook);
        return Result.success(list);
    }

    /**
     * 查询用户的默认地址
     */
    @GetMapping("/user/{userId}/default")
    @ApiOperation("查询用户的默认地址")
    public Result<AddressBook> getDefaultByUserId(@PathVariable Long userId) {
        log.info("查询用户的默认地址，用户ID：{}", userId);
        AddressBook addressBook = new AddressBook();
        addressBook.setUserId(userId);
        addressBook.setIsDefault(1);
        List<AddressBook> list = addressBookService.list(addressBook);
        if (list != null && !list.isEmpty()) {
            return Result.success(list.get(0));
        }
        return Result.error("未找到默认地址");
    }
}
