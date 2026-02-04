package com.sky.service;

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
     * 分页查询地址信息
     * @param addressBookPageQueryDTO
     * @return
     */
    PageResult pageQuery(AddressBookPageQueryDTO addressBookPageQueryDTO);

    /**
     * 管理端新增地址
     * @param addressBook
     */
    void saveByAdmin(AddressBook addressBook);

    /**
     * 管理端设置默认地址
     * @param addressBook
     */
    void setDefaultByAdmin(AddressBook addressBook);

}
