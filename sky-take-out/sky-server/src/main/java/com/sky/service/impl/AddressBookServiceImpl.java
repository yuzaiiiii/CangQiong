package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.constant.MessageConstant;
import com.sky.context.BaseContext;
import com.sky.dto.AddressBookDTO;
import com.sky.dto.AddressBookPageQueryDTO;
import com.sky.entity.AddressBook;
import com.sky.entity.User;
import com.sky.exception.AddressBookBusinessException;
import com.sky.mapper.AddressBookMapper;
import com.sky.mapper.UserMapper;
import com.sky.result.PageResult;
import com.sky.service.AddressBookService;
import com.sky.vo.AddressBookVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
public class AddressBookServiceImpl implements AddressBookService {
    @Autowired
    private AddressBookMapper addressBookMapper;

    @Autowired
    private UserMapper userMapper;

    /**
     * 查询当前用户的所有地址
     *
     * @return
     */
    @Override
    public List<AddressBook> list() {
        AddressBook addressBook = new AddressBook();
        addressBook.setUserId(BaseContext.getCurrentId());
        return addressBookMapper.list(addressBook);
    }

    /**
     * 条件查询
     *
     * @param addressBook
     * @return
     */
    @Override
    public List<AddressBook> list(AddressBook addressBook) {
        return addressBookMapper.list(addressBook);
    }

    /**
     * 新增地址
     *
     * @param addressBookDTO
     */
    @Override
    @Transactional
    public void save(AddressBookDTO addressBookDTO) {
        AddressBook addressBook = new AddressBook();
        BeanUtils.copyProperties(addressBookDTO, addressBook);
        addressBook.setUserId(BaseContext.getCurrentId());

        // 如果是第一个地址，设置为默认
        Integer count = addressBookMapper.countByUserId(BaseContext.getCurrentId());
        if (count == 0) {
            addressBook.setIsDefault(1);
        } else {
            addressBook.setIsDefault(addressBookDTO.getIsDefault() == null ? 0 : addressBookDTO.getIsDefault());
        }

        // 如果设置为默认，需要先将其他地址改为非默认
        if (addressBook.getIsDefault() == 1) {
            AddressBook updateAddr = new AddressBook();
            updateAddr.setIsDefault(0);
            updateAddr.setUserId(BaseContext.getCurrentId());
            addressBookMapper.updateIsDefaultByUserId(updateAddr);
        }

        addressBookMapper.insert(addressBook);
    }

    /**
     * 根据id查询
     *
     * @param id
     * @return
     */
    @Override
    public AddressBook getById(Long id) {
        return addressBookMapper.getById(id);
    }

    /**
     * 修改地址
     *
     * @param addressBookDTO
     */
    @Override
    @Transactional
    public void update(AddressBookDTO addressBookDTO) {
        AddressBook addressBook = new AddressBook();
        BeanUtils.copyProperties(addressBookDTO, addressBook);

        // 验证地址是否属于当前用户
        AddressBook existAddr = addressBookMapper.getById(addressBookDTO.getId());
        if (existAddr == null || !existAddr.getUserId().equals(BaseContext.getCurrentId())) {
            throw new AddressBookBusinessException(MessageConstant.ADDRESS_BOOK_NOT_EXIST);
        }

        // 如果设置为默认，需要先将其他地址改为非默认
        if (addressBookDTO.getIsDefault() != null && addressBookDTO.getIsDefault() == 1) {
            AddressBook updateAddr = new AddressBook();
            updateAddr.setIsDefault(0);
            updateAddr.setUserId(BaseContext.getCurrentId());
            addressBookMapper.updateIsDefaultByUserId(updateAddr);
        }

        addressBookMapper.update(addressBook);
    }

    /**
     * 设置默认地址
     *
     * @param id
     */
    @Override
    @Transactional
    public void setDefault(Long id) {
        // 验证地址是否属于当前用户
        AddressBook existAddr = addressBookMapper.getById(id);
        if (existAddr == null || !existAddr.getUserId().equals(BaseContext.getCurrentId())) {
            throw new AddressBookBusinessException(MessageConstant.ADDRESS_BOOK_NOT_EXIST);
        }

        //1、将当前用户的所有地址修改为非默认地址
        AddressBook addressBook = new AddressBook();
        addressBook.setIsDefault(0);
        addressBook.setUserId(BaseContext.getCurrentId());
        addressBookMapper.updateIsDefaultByUserId(addressBook);

        //2、将当前地址改为默认地址
        addressBook.setIsDefault(1);
        addressBook.setId(id);
        addressBookMapper.update(addressBook);
    }

    /**
     * 根据id删除地址
     *
     * @param id
     */
    @Override
    @Transactional
    public void deleteById(Long id) {
        // 验证地址是否属于当前用户
        AddressBook existAddr = addressBookMapper.getById(id);
        if (existAddr == null || !existAddr.getUserId().equals(BaseContext.getCurrentId())) {
            throw new AddressBookBusinessException(MessageConstant.ADDRESS_BOOK_NOT_EXIST);
        }

        // 如果删除的是默认地址，需要找一个新的默认地址
        if (existAddr.getIsDefault() == 1) {
            addressBookMapper.deleteById(id);
            List<AddressBook> list = addressBookMapper.list(AddressBook.builder().userId(BaseContext.getCurrentId()).build());
            if (list != null && !list.isEmpty()) {
                AddressBook newDefault = list.get(0);
                newDefault.setIsDefault(1);
                addressBookMapper.update(newDefault);
            }
        } else {
            addressBookMapper.deleteByIdAndUserId(id, BaseContext.getCurrentId());
        }
    }

    /**
     * 查询默认地址
     *
     * @return
     */
    @Override
    public AddressBook getDefault() {
        AddressBook addressBook = new AddressBook();
        addressBook.setIsDefault(1);
        addressBook.setUserId(BaseContext.getCurrentId());
        List<AddressBook> list = addressBookMapper.list(addressBook);

        if (list != null && list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    /**
     * 管理端分页查询地址
     *
     * @param addressBookPageQueryDTO
     * @return
     */
    @Override
    public PageResult pageQuery(AddressBookPageQueryDTO addressBookPageQueryDTO) {
        PageHelper.startPage(addressBookPageQueryDTO.getPage(), addressBookPageQueryDTO.getPageSize());

        AddressBook addressBook = new AddressBook();
        BeanUtils.copyProperties(addressBookPageQueryDTO, addressBook);

        Page<AddressBook> page = (Page<AddressBook>) addressBookMapper.pageQuery(addressBook);
        long total = page.getTotal();
        List<AddressBook> records = page.getResult();

        // 收集所有用户ID，批量查询用户信息
        List<Long> userIds = records.stream()
                .map(AddressBook::getUserId)
                .filter(id -> id != null)
                .distinct()
                .collect(Collectors.toList());

        // 查询用户信息
        Map<Long, String> userNameMap = new HashMap<>();
        if (!userIds.isEmpty()) {
            List<User> users = userMapper.listByIds(userIds);
            userNameMap = users.stream()
                    .collect(Collectors.toMap(User::getId, User::getName, (k1, k2) -> k1));
        }

        // 转换为VO
        Map<Long, String> finalUserNameMap = userNameMap;
        List<AddressBookVO> voList = records.stream().map(addr -> {
            AddressBookVO vo = new AddressBookVO();
            BeanUtils.copyProperties(addr, vo);
            // 设置用户名
            vo.setUserName(finalUserNameMap.get(addr.getUserId()));
            // 拼接完整地址
            StringBuilder fullAddr = new StringBuilder();
            if (addr.getProvinceName() != null) fullAddr.append(addr.getProvinceName());
            if (addr.getCityName() != null) fullAddr.append(addr.getCityName());
            if (addr.getDistrictName() != null) fullAddr.append(addr.getDistrictName());
            if (addr.getDetail() != null) fullAddr.append(addr.getDetail());
            vo.setFullAddress(fullAddr.toString());
            return vo;
        }).collect(Collectors.toList());

        return new PageResult(total, voList);
    }

    /**
     * 管理端根据id查询地址详情
     *
     * @param id
     * @return
     */
    @Override
    public AddressBookVO getDetailById(Long id) {
        AddressBook addressBook = addressBookMapper.getById(id);
        if (addressBook == null) {
            throw new AddressBookBusinessException(MessageConstant.ADDRESS_BOOK_NOT_EXIST);
        }

        AddressBookVO vo = new AddressBookVO();
        BeanUtils.copyProperties(addressBook, vo);

        // 设置用户名
        if (addressBook.getUserId() != null) {
            vo.setUserName(userMapper.getById(addressBook.getUserId()).getName());
        }

        // 拼接完整地址
        StringBuilder fullAddr = new StringBuilder();
        if (addressBook.getProvinceName() != null) fullAddr.append(addressBook.getProvinceName());
        if (addressBook.getCityName() != null) fullAddr.append(addressBook.getCityName());
        if (addressBook.getDistrictName() != null) fullAddr.append(addressBook.getDistrictName());
        if (addressBook.getDetail() != null) fullAddr.append(addressBook.getDetail());
        vo.setFullAddress(fullAddr.toString());

        return vo;
    }

    /**
     * 管理端删除地址
     *
     * @param id
     */
    @Override
    @Transactional
    public void adminDeleteById(Long id) {
        AddressBook existAddr = addressBookMapper.getById(id);
        if (existAddr == null) {
            throw new AddressBookBusinessException(MessageConstant.ADDRESS_BOOK_NOT_EXIST);
        }

        // 如果删除的是默认地址，需要找一个新的默认地址
        if (existAddr.getIsDefault() == 1) {
            addressBookMapper.deleteById(id);
            List<AddressBook> list = addressBookMapper.list(AddressBook.builder().userId(existAddr.getUserId()).build());
            if (list != null && !list.isEmpty()) {
                AddressBook newDefault = list.get(0);
                newDefault.setIsDefault(1);
                addressBookMapper.update(newDefault);
            }
        } else {
            addressBookMapper.deleteById(id);
        }
    }

    /**
     * 管理端修改地址
     *
     * @param addressBookDTO
     */
    @Override
    @Transactional
    public void adminUpdate(AddressBookDTO addressBookDTO) {
        AddressBook addressBook = new AddressBook();
        BeanUtils.copyProperties(addressBookDTO, addressBook);

        AddressBook existAddr = addressBookMapper.getById(addressBookDTO.getId());
        if (existAddr == null) {
            throw new AddressBookBusinessException(MessageConstant.ADDRESS_BOOK_NOT_EXIST);
        }

        // 如果设置为默认，需要先将该用户的其他地址改为非默认
        if (addressBookDTO.getIsDefault() != null && addressBookDTO.getIsDefault() == 1) {
            AddressBook updateAddr = new AddressBook();
            updateAddr.setIsDefault(0);
            updateAddr.setUserId(existAddr.getUserId());
            addressBookMapper.updateIsDefaultByUserId(updateAddr);
        }

        addressBookMapper.update(addressBook);
    }

    /**
     * 管理端为用户新增地址
     *
     * @param addressBookDTO
     * @param userId
     */
    @Override
    @Transactional
    public void adminSave(AddressBookDTO addressBookDTO, Long userId) {
        AddressBook addressBook = new AddressBook();
        BeanUtils.copyProperties(addressBookDTO, addressBook);
        addressBook.setUserId(userId);

        // 如果是该用户的第一个地址，设置为默认
        Integer count = addressBookMapper.countByUserId(userId);
        if (count == 0) {
            addressBook.setIsDefault(1);
        } else {
            addressBook.setIsDefault(addressBookDTO.getIsDefault() == null ? 0 : addressBookDTO.getIsDefault());
        }

        // 如果设置为默认，需要先将该用户的其他地址改为非默认
        if (addressBook.getIsDefault() == 1) {
            AddressBook updateAddr = new AddressBook();
            updateAddr.setIsDefault(0);
            updateAddr.setUserId(userId);
            addressBookMapper.updateIsDefaultByUserId(updateAddr);
        }

        addressBookMapper.insert(addressBook);
    }
}
