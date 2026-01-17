package com.sky.controller.admin;

import com.sky.entity.AddressBook;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.AddressBookService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("adminAddressBookController")
@RequestMapping("/admin/addressBook")
@Slf4j
@Api(tags = "管理端地址簿接口")
public class AddressBookController {

    @Autowired
    private AddressBookService addressBookService;

    /**
     * 分页查询地址簿
     *
     * @param page
     * @param pageSize
     * @param userId
     * @param phone
     * @return
     */
    @GetMapping("/page")
    @ApiOperation("分页查询地址簿")
    public Result<PageResult> page(int page, int pageSize, Long userId, String phone) {
        log.info("分页查询地址簿，页码：{}，每页记录数：{}，用户ID：{}，手机号：{}", page, pageSize, userId, phone);
        AddressBook addressBook = new AddressBook();
        addressBook.setUserId(userId);
        addressBook.setPhone(phone);
        List<AddressBook> list = addressBookService.list(addressBook);
        PageResult pageResult = new PageResult((long) list.size(), list);
        return Result.success(pageResult);
    }

    /**
     * 根据id查询地址
     *
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    @ApiOperation("根据id查询地址")
    public Result<AddressBook> getById(@PathVariable Long id) {
        log.info("根据id查询地址，id：{}", id);
        AddressBook addressBook = addressBookService.getById(id);
        return Result.success(addressBook);
    }

    /**
     * 根据用户id查询地址列表
     *
     * @param userId
     * @return
     */
    @GetMapping("/user/{userId}")
    @ApiOperation("根据用户id查询地址列表")
    public Result<List<AddressBook>> listByUserId(@PathVariable Long userId) {
        log.info("根据用户id查询地址列表，userId：{}", userId);
        AddressBook addressBook = new AddressBook();
        addressBook.setUserId(userId);
        List<AddressBook> list = addressBookService.list(addressBook);
        return Result.success(list);
    }

    /**
     * 根据id修改地址
     *
     * @param addressBook
     * @return
     */
    @PutMapping
    @ApiOperation("根据id修改地址")
    public Result update(@RequestBody AddressBook addressBook) {
        log.info("根据id修改地址，地址信息：{}", addressBook);
        addressBookService.update(addressBook);
        return Result.success();
    }

    /**
     * 根据id删除地址
     *
     * @param id
     * @return
     */
    @DeleteMapping
    @ApiOperation("根据id删除地址")
    public Result deleteById(Long id) {
        log.info("根据id删除地址，id：{}", id);
        addressBookService.deleteById(id);
        return Result.success();
    }

    /**
     * 设置默认地址
     *
     * @param addressBook
     * @return
     */
    @PutMapping("/default")
    @ApiOperation("设置默认地址")
    public Result setDefault(@RequestBody AddressBook addressBook) {
        log.info("设置默认地址，地址信息：{}", addressBook);
        addressBookService.setDefault(addressBook);
        return Result.success();
    }
}
