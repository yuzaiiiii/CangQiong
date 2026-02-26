package com.sky.service;

import com.sky.dto.RiderAcceptOrderDTO;
import com.sky.dto.RiderLocationDTO;
import com.sky.entity.Rider;
import com.sky.vo.RiderLocationVO;

public interface RiderService {

    Rider getById(Long id);

    void updateLocation(RiderLocationDTO riderLocationDTO);

    RiderLocationVO getRiderLocationByOrderId(Long orderId);

    void acceptOrder(RiderAcceptOrderDTO riderAcceptOrderDTO);
}
