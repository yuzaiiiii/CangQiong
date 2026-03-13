package com.sky.service;

import com.sky.dto.AddressBookPageQueryDTO;
import com.sky.entity.AddressBook;
import com.sky.result.PageResult;
import java.util.List;

public interface AddressBookService {

    List<AddressBook> list(AddressBook addressBook);

    /**
     * 分页查询地址簿
     * @param addressBookPageQueryDTO
     * @return
     */
    PageResult pageQuery(AddressBookPageQueryDTO addressBookPageQueryDTO);

    void save(AddressBook addressBook);

    AddressBook getById(Long id);

    void update(AddressBook addressBook);

    void setDefault(AddressBook addressBook);

    void deleteById(Long id);

}
