package com.sky.service.impl;

import com.sky.constant.JwtClaimsConstant;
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
import com.sky.properties.JwtProperties;
import com.sky.result.PageResult;
import com.sky.service.RiderService;
import com.sky.utils.JwtUtil;
import com.sky.vo.RiderLoginVO;
import com.sky.vo.RiderVO;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
public class RiderServiceImpl implements RiderService {

    @Autowired
    private RiderMapper riderMapper;

    @Autowired
    private JwtProperties jwtProperties;

    @Override
    public RiderLoginVO login(RiderLoginDTO riderLoginDTO) {
        String username = riderLoginDTO.getUsername();
        String password = riderLoginDTO.getPassword();

        Rider rider = riderMapper.getByUsername(username);

        if (rider == null) {
            throw new AccountNotFoundException("账号不存在");
        }

        if (!rider.getPassword().equals(password)) {
            throw new PasswordErrorException("密码错误");
        }

        if (rider.getStatus() == StatusConstant.DISABLE) {
            throw new AccountLockedException("账号已被锁定");
        }

        Map<String, Object> claims = new HashMap<>();
        claims.put(JwtClaimsConstant.USER_ID, rider.getId());
        claims.put(JwtClaimsConstant.USERNAME, rider.getUsername());
        String token = JwtUtil.createJWT(
                jwtProperties.getAdminSecretKey(),
                jwtProperties.getAdminTtl(),
                claims);

        RiderLoginVO riderLoginVO = RiderLoginVO.builder()
                .id(rider.getId())
                .username(rider.getUsername())
                .name(rider.getName())
                .token(token)
                .build();

        return riderLoginVO;
    }

    @Override
    public void save(RiderDTO riderDTO) {
        Rider rider = new Rider();
        BeanUtils.copyProperties(riderDTO, rider);

        rider.setPassword(PasswordConstant.DEFAULT_PASSWORD);

        rider.setStatus(StatusConstant.ENABLE);

        rider.setRating(5.0);

        rider.setCompletedOrders(0);

        rider.setCreateTime(LocalDateTime.now());
        rider.setUpdateTime(LocalDateTime.now());
        rider.setCreateUser(BaseContext.getCurrentId());
        rider.setUpdateUser(BaseContext.getCurrentId());

        riderMapper.insert(rider);
    }

    @Override
    public PageResult pageQuery(RiderPageQueryDTO riderPageQueryDTO) {
        PageHelper.startPage(riderPageQueryDTO.getPage(), riderPageQueryDTO.getPageSize());

        Page<Rider> page = riderMapper.pageQuery(riderPageQueryDTO);

        return new PageResult(page.getTotal(), page.getResult());
    }

    @Override
    public void update(RiderDTO riderDTO) {
        Rider rider = new Rider();
        BeanUtils.copyProperties(riderDTO, rider);

        rider.setUpdateTime(LocalDateTime.now());
        rider.setUpdateUser(BaseContext.getCurrentId());

        riderMapper.update(rider);
    }

    @Override
    public void startOrStop(Integer status, Long id) {
        riderMapper.updateStatus(status, id);
    }

    @Override
    public RiderVO getById(Long id) {
        Rider rider = riderMapper.getById(id);
        RiderVO riderVO = new RiderVO();
        BeanUtils.copyProperties(rider, riderVO);
        return riderVO;
    }

    @Override
    public void updateRatingAndOrders(Long riderId, Double rating, Integer completedOrders) {
        Rider rider = Rider.builder()
                .id(riderId)
                .rating(rating)
                .completedOrders(completedOrders)
                .updateTime(LocalDateTime.now())
                .updateUser(BaseContext.getCurrentId())
                .build();
        riderMapper.updateRatingAndOrders(rider);
    }
}
