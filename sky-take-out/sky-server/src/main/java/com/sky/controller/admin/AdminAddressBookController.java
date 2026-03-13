package com.sky.controller.admin;

import com.sky.dto.AddressBookDTO;
import com.sky.dto.AddressBookPageQueryDTO;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.AddressBookService;
import com.sky.vo.AddressBookVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 管理端地址簿管理
 */
@RestController
@RequestMapping("/admin/addressBook")
@Slf4j
@Api(tags = "管理端地址簿接口")
public class AdminAddressBookController {

    @Autowired
    private AddressBookService addressBookService;

    /**
     * 地址分页查询
     *
     * @param addressBookPageQueryDTO
     * @return
     */
    @GetMapping("/page")
    @ApiOperation("地址分页查询")
    public Result<PageResult> page(AddressBookPageQueryDTO addressBookPageQueryDTO) {
        log.info("地址分页查询，参数为：{}", addressBookPageQueryDTO);
        PageResult pageResult = addressBookService.pageQuery(addressBookPageQueryDTO);
        return Result.success(pageResult);
    }

    /**
     * 根据id查询地址详情
     *
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    @ApiOperation("根据id查询地址详情")
    public Result<AddressBookVO> getById(@PathVariable Long id) {
        log.info("根据id查询地址详情：{}", id);
        AddressBookVO addressBookVO = addressBookService.getDetailById(id);
        return Result.success(addressBookVO);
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
        addressBookService.adminUpdate(addressBookDTO);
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
        addressBookService.adminDeleteById(id);
        return Result.success();
    }

    /**
     * 管理端新增地址（为用户添加地址）
     *
     * @param addressBookDTO
     * @param userId
     * @return
     */
    @PostMapping
    @ApiOperation("新增地址")
    public Result save(@RequestBody AddressBookDTO addressBookDTO, @RequestParam Long userId) {
        log.info("管理端为用户{}新增地址：{}", userId, addressBookDTO);
        addressBookService.adminSave(addressBookDTO, userId);
        return Result.success();
    }
}
