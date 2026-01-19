package com.sky.service;

import com.sky.dto.*;
import com.sky.entity.Rider;
import com.sky.result.PageResult;

public interface RiderService {
    Rider login(RiderLoginDTO riderLoginDTO);
    void save(RiderDTO riderDTO);
    PageResult pageQuery(RiderPageQueryDTO riderPageQueryDTO);
    void startOrStop(Integer status, Long id);
    Rider getById(Long id);
    void update(RiderDTO riderDTO);
    Rider selectBestAvailableRider();
}