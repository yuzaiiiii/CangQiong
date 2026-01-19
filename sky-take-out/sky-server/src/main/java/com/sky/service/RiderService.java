package com.sky.service;

import com.sky.dto.RiderDTO;
import com.sky.dto.RiderLoginDTO;
import com.sky.entity.Rider;
import com.sky.result.PageResult;
import com.sky.vo.RiderLoginVO;
import com.sky.vo.RiderVO;

import java.util.List;

public interface RiderService {

    Rider login(RiderLoginDTO riderLoginDTO);

    void register(RiderDTO riderDTO);

    PageResult pageQuery(RiderDTO riderDTO);

    Rider getById(Long id);

    void update(RiderDTO riderDTO);

    void startOrStop(Integer status, Long id);

    List<RiderVO> getAvailableRiders();
}
