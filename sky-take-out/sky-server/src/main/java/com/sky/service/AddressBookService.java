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
     * 分页查询地址（管理端）
     * @param addressBookPageQueryDTO
     * @return
     */
    PageResult pageQuery(AddressBookPageQueryDTO addressBookPageQueryDTO);

    /**
     * 批量删除地址
     * @param ids
     */
    void deleteBatch(List<Long> ids);
}
