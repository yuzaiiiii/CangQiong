package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.constant.MessageConstant;
import com.sky.constant.PasswordConstant;
import com.sky.constant.StatusConstant;
import com.sky.context.BaseContext;
import com.sky.dto.RiderDTO;
import com.sky.dto.RiderLoginDTO;
import com.sky.dto.RiderPageQueryDTO;
import com.sky.entity.Rider;
import com.sky.exception.AccountLockedException;
import com.sky.exception.AccountNotFoundException;
import com.sky.exception.PasswordErrorException;
import com.sky.mapper.RiderMapper;
import com.sky.result.PageResult;
import com.sky.service.RiderService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

@Service
public class RiderServiceImpl implements RiderService {

    @Autowired
    private RiderMapper riderMapper;

    public Rider login(RiderLoginDTO riderLoginDTO) {
        String username = riderLoginDTO.getUsername();
        String password = riderLoginDTO.getPassword();

        Rider rider = riderMapper.getByUsername(username);

        if (rider == null) {
            throw new AccountNotFoundException(MessageConstant.ACCOUNT_NOT_FOUND);
        }

        password = DigestUtils.md5DigestAsHex(password.getBytes());
        if (!password.equals(rider.getPassword())) {
            throw new PasswordErrorException(MessageConstant.PASSWORD_ERROR);
        }

        if (rider.getStatus() == StatusConstant.DISABLE) {
            throw new AccountLockedException(MessageConstant.ACCOUNT_LOCKED);
        }

        return rider;
    }

    @Override
    public void save(RiderDTO riderDTO) {
        Rider rider = new Rider();
        BeanUtils.copyProperties(riderDTO, rider);
        rider.setStatus(StatusConstant.ENABLE);
        rider.setPassword(DigestUtils.md5DigestAsHex(PasswordConstant.DEFAULT_PASSWORD.getBytes()));
        riderMapper.insert(rider);
    }

    @Override
    public PageResult pageQuery(RiderPageQueryDTO riderPageQueryDTO) {
        PageHelper.startPage(riderPageQueryDTO.getPage(), riderPageQueryDTO.getPageSize());
        Page<Rider> page = riderMapper.pageQuery(riderPageQueryDTO);
        return new PageResult(page.getTotal(), page.getResult());
    }

    @Override
    public void startOrStop(Integer status, Long id) {
        Rider rider = new Rider();
        rider.setStatus(status);
        rider.setId(id);
        riderMapper.update(rider);
    }

    @Override
    public Rider getById(Long id) {
        Rider rider = riderMapper.getById(id);
        rider.setPassword("****");
        return rider;
    }

    @Override
    public void update(RiderDTO riderDTO) {
        Rider rider = new Rider();
        BeanUtils.copyProperties(riderDTO, rider);
        riderMapper.update(rider);
    }

    @Override
    public Rider selectBestAvailableRider() {
        return riderMapper.selectBestAvailableRider();
    }
}