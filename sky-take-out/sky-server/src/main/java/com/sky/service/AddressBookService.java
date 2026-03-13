package com.sky.service;

import com.sky.dto.AddressBookDTO;
import com.sky.dto.AddressBookPageQueryDTO;
import com.sky.entity.AddressBook;
import com.sky.result.PageResult;
import com.sky.vo.AddressBookVO;
import java.util.List;

public interface AddressBookService {

    /**
     * 查询当前用户的所有地址
     * @return
     */
    List<AddressBook> list();

    /**
     * 条件查询
     * @param addressBook
     * @return
     */
    List<AddressBook> list(AddressBook addressBook);

    /**
     * 新增地址
     * @param addressBookDTO
     */
    void save(AddressBookDTO addressBookDTO);

    /**
     * 根据id查询
     * @param id
     * @return
     */
    AddressBook getById(Long id);

    /**
     * 修改地址
     * @param addressBookDTO
     */
    void update(AddressBookDTO addressBookDTO);

    /**
     * 设置默认地址
     * @param id
     */
    void setDefault(Long id);

    /**
     * 根据id删除地址
     * @param id
     */
    void deleteById(Long id);

    /**
     * 查询默认地址
     * @return
     */
    AddressBook getDefault();

    /**
     * 管理端分页查询地址
     * @param addressBookPageQueryDTO
     * @return
     */
    PageResult pageQuery(AddressBookPageQueryDTO addressBookPageQueryDTO);

    /**
     * 管理端根据id查询地址详情
     * @param id
     * @return
     */
    AddressBookVO getDetailById(Long id);

    /**
     * 管理端删除地址
     * @param id
     */
    void adminDeleteById(Long id);

    /**
     * 管理端修改地址
     * @param addressBookDTO
     */
    void adminUpdate(AddressBookDTO addressBookDTO);

    /**
     * 管理端为用户新增地址
     * @param addressBookDTO
     * @param userId
     */
    void adminSave(AddressBookDTO addressBookDTO, Long userId);
}
