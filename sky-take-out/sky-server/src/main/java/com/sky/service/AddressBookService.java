package com.sky.service;

import com.sky.dto.AddressBookDTO;
import com.sky.dto.AddressBookPageQueryDTO;
import com.sky.entity.AddressBook;
import com.sky.result.PageResult;
import java.util.List;

public interface AddressBookService {

    List<AddressBook> list(AddressBook addressBook);

    void save(AddressBook addressBook);

    AddressBook getById(Long id);

    void update(AddressBook addressBook);

    void setDefault(AddressBook addressBook);

    void deleteById(Long id);

    /**
     * 分页查询
     * @param addressBookPageQueryDTO
     * @return
     */
    PageResult pageQuery(AddressBookPageQueryDTO addressBookPageQueryDTO);

    /**
     * 新增地址
     * @param addressBookDTO
     */
    void save(AddressBookDTO addressBookDTO);

    /**
     * 修改地址
     * @param addressBookDTO
     */
    void update(AddressBookDTO addressBookDTO);

    /**
     * 根据用户ID删除所有地址
     * @param userId
     */
    void deleteByUserId(Long userId);
}
