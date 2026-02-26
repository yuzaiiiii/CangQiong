package com.sky.service.impl;

import com.sky.dto.DeliveryInfoDTO;
import com.sky.entity.AddressBook;
import com.sky.mapper.AddressBookMapper;
import com.sky.service.DeliveryService;
import com.sky.utils.DistanceUtil;
import com.sky.vo.DeliveryRangeVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@Slf4j
public class DeliveryServiceImpl implements DeliveryService {

    private static final BigDecimal MAX_DELIVERY_RANGE = BigDecimal.valueOf(5.0);

    @Autowired
    private AddressBookMapper addressBookMapper;

    @Override
    public DeliveryRangeVO checkDeliveryRange(DeliveryInfoDTO deliveryInfoDTO) {
        BigDecimal distance = DistanceUtil.calculateDistance(
                deliveryInfoDTO.getShopLongitude(),
                deliveryInfoDTO.getShopLatitude(),
                deliveryInfoDTO.getUserLongitude(),
                deliveryInfoDTO.getUserLatitude()
        );

        boolean withinRange = distance.compareTo(MAX_DELIVERY_RANGE) <= 0;
        String message = withinRange ? "在配送范围内" : "超出配送范围";

        return DeliveryRangeVO.builder()
                .withinRange(withinRange)
                .distance(distance)
                .message(message)
                .build();
    }

    @Override
    public DeliveryRangeVO checkDeliveryRangeByAddressId(Long addressId, BigDecimal shopLongitude, BigDecimal shopLatitude) {
        AddressBook query = AddressBook.builder()
                .id(addressId)
                .build();
        List<AddressBook> addressList = addressBookMapper.list(query);

        if (addressList == null || addressList.isEmpty()) {
            return DeliveryRangeVO.builder()
                    .withinRange(false)
                    .distance(BigDecimal.ZERO)
                    .message("地址信息不存在")
                    .build();
        }

        AddressBook address = addressList.get(0);
        if (address.getLongitude() == null || address.getLatitude() == null) {
            return DeliveryRangeVO.builder()
                    .withinRange(true)
                    .distance(BigDecimal.ZERO)
                    .message("地址坐标信息缺失，默认在配送范围内")
                    .build();
        }

        BigDecimal distance = DistanceUtil.calculateDistance(
                shopLongitude,
                shopLatitude,
                address.getLongitude(),
                address.getLatitude()
        );

        boolean withinRange = distance.compareTo(MAX_DELIVERY_RANGE) <= 0;
        String message = withinRange ? "在配送范围内" : "超出配送范围（距离：" + distance + "km）";

        return DeliveryRangeVO.builder()
                .withinRange(withinRange)
                .distance(distance)
                .message(message)
                .build();
    }

    @Override
    public int calculateDeliveryTime(BigDecimal distance) {
        return DistanceUtil.calculateEstimatedTime(distance);
    }
}
