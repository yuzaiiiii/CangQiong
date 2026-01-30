package com.sky.controller.admin;

import com.sky.dto.AddressBookDTO;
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
@Api(tags = "管理端地址簿接口")
@Slf4j
public class AddressBookController {

    @Autowired
    private AddressBookService addressBookService;

    /**
     * 分页查询地址
     *
     * @param addressBookPageQueryDTO
     * @return
     */
    @GetMapping("/page")
    @ApiOperation("分页查询地址")
    public Result<PageResult> page(AddressBookPageQueryDTO addressBookPageQueryDTO) {
        log.info("分页查询地址：{}", addressBookPageQueryDTO);
        PageResult pageResult = addressBookService.pageQuery(addressBookPageQueryDTO);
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
        log.info("根据id查询地址：{}", id);
        AddressBook addressBook = addressBookService.getById(id);
        return Result.success(addressBook);
    }

    /**
     * 新增地址
     *
     * @param addressBookDTO
     * @return
     */
    @PostMapping
    @ApiOperation("新增地址")
    public Result save(@RequestBody AddressBookDTO addressBookDTO) {
        log.info("新增地址：{}", addressBookDTO);
        addressBookService.save(addressBookDTO);
        return Result.success();
    }

    /**
     * 修改地址
     *
     * @param addressBookDTO
     * @return
     */
    @PutMapping
    @ApiOperation("修改地址")
    public Result update(@RequestBody AddressBookDTO addressBookDTO) {
        log.info("修改地址：{}", addressBookDTO);
        addressBookService.update(addressBookDTO);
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
        log.info("根据id删除地址：{}", id);
        addressBookService.deleteById(id);
        return Result.success();
    }

    /**
     * 根据用户ID删除所有地址
     *
     * @param userId
     * @return
     */
    @DeleteMapping("/user/{userId}")
    @ApiOperation("根据用户ID删除所有地址")
    public Result deleteByUserId(@PathVariable Long userId) {
        log.info("根据用户ID删除所有地址：{}", userId);
        addressBookService.deleteByUserId(userId);
        return Result.success();
    }

    /**
     * 查询所有地址
     *
     * @return
     */
    @GetMapping("/list")
    @ApiOperation("查询所有地址")
    public Result<List<AddressBook>> list() {
        log.info("查询所有地址");
        List<AddressBook> list = addressBookService.list(new AddressBook());
        return Result.success(list);
    }
}