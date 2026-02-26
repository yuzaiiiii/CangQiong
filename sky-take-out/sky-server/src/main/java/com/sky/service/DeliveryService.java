package com.sky.service;

import com.sky.dto.DeliveryInfoDTO;
import com.sky.vo.DeliveryRangeVO;

import java.math.BigDecimal;

public interface DeliveryService {

    DeliveryRangeVO checkDeliveryRange(DeliveryInfoDTO deliveryInfoDTO);

    DeliveryRangeVO checkDeliveryRangeByAddressId(Long addressId, BigDecimal shopLongitude, BigDecimal shopLatitude);

    int calculateDeliveryTime(BigDecimal distance);
}
