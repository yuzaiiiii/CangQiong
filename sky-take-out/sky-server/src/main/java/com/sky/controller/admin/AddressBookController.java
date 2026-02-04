package com.sky.controller.admin;

import com.sky.dto.AddressBookPageQueryDTO;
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

@RestController
@RequestMapping("/admin/addressBook")
@Slf4j
@Api(tags = "管理端-地址簿接口")
public class AddressBookController {

    @Autowired
    private AddressBookService addressBookService;

    /**
     * 分页查询地址信息
     *
     * @param addressBookPageQueryDTO
     * @return
     */
    @GetMapping("/page")
    @ApiOperation("分页查询地址信息")
    public Result<PageResult> page(AddressBookPageQueryDTO addressBookPageQueryDTO) {
        log.info("管理端分页查询地址信息，参数为：{}", addressBookPageQueryDTO);
        PageResult pageResult = addressBookService.pageQuery(addressBookPageQueryDTO);
        return Result.success(pageResult);
    }

    /**
     * 条件查询地址信息
     *
     * @param addressBook
     * @return
     */
    @GetMapping("/list")
    @ApiOperation("条件查询地址信息")
    public Result<List<AddressBook>> list(AddressBook addressBook) {
        log.info("管理端条件查询地址信息，参数为：{}", addressBook);
        List<AddressBook> list = addressBookService.list(addressBook);
        return Result.success(list);
    }

    /**
     * 新增地址
     *
     * @param addressBook
     * @return
     */
    @PostMapping
    @ApiOperation("新增地址")
    public Result save(@RequestBody AddressBook addressBook) {
        log.info("管理端新增地址，参数为：{}", addressBook);
        addressBookService.saveByAdmin(addressBook);
        return Result.success();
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
        log.info("管理端根据id查询地址，id为：{}", id);
        AddressBook addressBook = addressBookService.getById(id);
        return Result.success(addressBook);
    }

    /**
     * 修改地址信息
     *
     * @param addressBook
     * @return
     */
    @PutMapping
    @ApiOperation("修改地址信息")
    public Result update(@RequestBody AddressBook addressBook) {
        log.info("管理端修改地址信息，参数为：{}", addressBook);
        addressBookService.update(addressBook);
        return Result.success();
    }

    /**
     * 根据id删除地址
     *
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    @ApiOperation("根据id删除地址")
    public Result deleteById(@PathVariable Long id) {
        log.info("管理端根据id删除地址，id为：{}", id);
        addressBookService.deleteById(id);
        return Result.success();
    }

    /**
     * 根据用户id查询该用户的所有地址
     *
     * @param userId
     * @return
     */
    @GetMapping("/user/{userId}")
    @ApiOperation("根据用户id查询该用户的所有地址")
    public Result<List<AddressBook>> listByUserId(@PathVariable Long userId) {
        log.info("管理端根据用户id查询地址列表，userId为：{}", userId);
        AddressBook addressBook = new AddressBook();
        addressBook.setUserId(userId);
        List<AddressBook> list = addressBookService.list(addressBook);
        return Result.success(list);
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
        log.info("管理端设置默认地址，参数为：{}", addressBook);
        addressBookService.setDefaultByAdmin(addressBook);
        return Result.success();
    }
}
