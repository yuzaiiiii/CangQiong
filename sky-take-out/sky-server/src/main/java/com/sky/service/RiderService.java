package com.sky.service;

import com.sky.dto.RiderDTO;
import com.sky.dto.RiderLoginDTO;
import com.sky.dto.RiderPageQueryDTO;
import com.sky.result.PageResult;
import com.sky.vo.RiderLoginVO;
import com.sky.vo.RiderVO;

public interface RiderService {

    RiderLoginVO login(RiderLoginDTO riderLoginDTO);

    void save(RiderDTO riderDTO);

    PageResult pageQuery(RiderPageQueryDTO riderPageQueryDTO);

    void update(RiderDTO riderDTO);

    void startOrStop(Integer status, Long id);

    RiderVO getById(Long id);

    void updateRatingAndOrders(Long riderId, Double rating, Integer completedOrders);
}
