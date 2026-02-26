package com.sky.service.impl;

import com.sky.constant.MessageConstant;
import com.sky.constant.StatusConstant;
import com.sky.dto.RiderAcceptOrderDTO;
import com.sky.dto.RiderLocationDTO;
import com.sky.entity.AddressBook;
import com.sky.entity.Orders;
import com.sky.entity.Rider;
import com.sky.entity.RiderLocation;
import com.sky.exception.BaseException;
import com.sky.mapper.AddressBookMapper;
import com.sky.mapper.OrderMapper;
import com.sky.mapper.RiderLocationMapper;
import com.sky.mapper.RiderMapper;
import com.sky.service.RiderService;
import com.sky.utils.DistanceUtil;
import com.sky.vo.RiderLocationVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class RiderServiceImpl implements RiderService {

    @Autowired
    private RiderMapper riderMapper;

    @Autowired
    private RiderLocationMapper riderLocationMapper;

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private AddressBookMapper addressBookMapper;

    @Override
    public Rider getById(Long id) {
        return riderMapper.getById(id);
    }

    @Override
    @Transactional
    public void updateLocation(RiderLocationDTO riderLocationDTO) {
        Rider rider = riderMapper.getById(riderLocationDTO.getRiderId());
        if (rider == null) {
            throw new BaseException(MessageConstant.ACCOUNT_NOT_FOUND);
        }

        riderMapper.updateLocation(riderLocationDTO.getRiderId(),
                riderLocationDTO.getLongitude(),
                riderLocationDTO.getLatitude());

        RiderLocation riderLocation = new RiderLocation();
        BeanUtils.copyProperties(riderLocationDTO, riderLocation);
        riderLocation.setCreateTime(LocalDateTime.now());
        riderLocationMapper.insert(riderLocation);
    }

    @Override
    public RiderLocationVO getRiderLocationByOrderId(Long orderId) {
        Orders order = orderMapper.getById(orderId);
        if (order == null) {
            throw new BaseException(MessageConstant.ORDER_NOT_FOUND);
        }

        if (order.getRiderId() == null) {
            throw new BaseException("订单暂未分配骑手");
        }

        Rider rider = riderMapper.getById(order.getRiderId());
        if (rider == null) {
            throw new BaseException("骑手不存在");
        }

        RiderLocation latestLocation = riderLocationMapper.getLatestByOrderId(orderId);
        if (latestLocation == null) {
            latestLocation = riderLocationMapper.getLatestByRiderId(rider.getId());
        }

        AddressBook addressBook = AddressBook.builder()
                .id(order.getAddressBookId())
                .build();
        List<AddressBook> addressList = addressBookMapper.list(addressBook);
        BigDecimal userLongitude = BigDecimal.ZERO;
        BigDecimal userLatitude = BigDecimal.ZERO;
        if (addressList != null && !addressList.isEmpty()) {
            AddressBook addr = addressList.get(0);
            userLongitude = addr.getLongitude();
            userLatitude = addr.getLatitude();
        }

        BigDecimal riderLongitude = rider.getCurrentLongitude();
        BigDecimal riderLatitude = rider.getCurrentLatitude();
        if (latestLocation != null) {
            riderLongitude = latestLocation.getLongitude();
            riderLatitude = latestLocation.getLatitude();
        }

        BigDecimal distanceToUser = DistanceUtil.calculateDistance(
                riderLongitude, riderLatitude, userLongitude, userLatitude);

        int estimatedTime = DistanceUtil.calculateEstimatedTime(distanceToUser);

        return RiderLocationVO.builder()
                .riderId(rider.getId())
                .riderName(rider.getName())
                .riderPhone(rider.getPhone())
                .longitude(riderLongitude)
                .latitude(riderLatitude)
                .orderId(orderId)
                .remainingTime(estimatedTime)
                .distanceToUser(distanceToUser)
                .updateTime(latestLocation != null ? latestLocation.getCreateTime() : LocalDateTime.now())
                .build();
    }

    @Override
    @Transactional
    public void acceptOrder(RiderAcceptOrderDTO riderAcceptOrderDTO) {
        Orders order = orderMapper.getById(riderAcceptOrderDTO.getOrderId());
        if (order == null) {
            throw new BaseException(MessageConstant.ORDER_NOT_FOUND);
        }

        if (!order.getStatus().equals(Orders.CONFIRMED)) {
            throw new BaseException("订单状态不正确，无法接单");
        }

        Rider rider = riderMapper.getById(riderAcceptOrderDTO.getRiderId());
        if (rider == null) {
            throw new BaseException("骑手不存在");
        }

        if (!rider.getStatus().equals(StatusConstant.ENABLE)) {
            throw new BaseException("骑手当前不可接单");
        }

        order.setRiderId(riderAcceptOrderDTO.getRiderId());
        order.setStatus(Orders.DELIVERY_IN_PROGRESS);
        orderMapper.update(order);
    }
}
