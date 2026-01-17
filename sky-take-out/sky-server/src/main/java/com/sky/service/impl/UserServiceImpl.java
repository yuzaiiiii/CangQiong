package com.sky.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.sky.constant.MessageConstant;
import com.sky.dto.UserLoginDTO;
import com.sky.dto.UserRegisterDTO;
import com.sky.entity.AddressBook;
import com.sky.entity.ShopAddress;
import com.sky.entity.User;
import com.sky.exception.LoginFailedException;
import com.sky.mapper.AddressBookMapper;
import com.sky.mapper.ShopAddressMapper;
import com.sky.mapper.UserMapper;
import com.sky.properties.WeChatProperties;
import com.sky.service.UserService;
import com.sky.utils.HttpClientUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class UserServiceImpl implements UserService {

    public static final String WX_Login = "https://api.weixin.qq.com/sns/jscode2session";

    private static final double EARTH_RADIUS = 6371;

    @Autowired
    private WeChatProperties  weChatProperties;

    @Autowired
    private UserMapper  userMapper;

    @Autowired
    private ShopAddressMapper shopAddressMapper;

    @Autowired
    private AddressBookMapper addressBookMapper;

    @Override
    public User wxLogin(UserLoginDTO userLoginDTO) {

        String openid = getOpenid(userLoginDTO.getCode());

        if(openid==null||openid.isEmpty()){
            throw new LoginFailedException(MessageConstant.LOGIN_FAILED);
        }

        User user = userMapper.getByOpenid(openid);

        if(user==null){
            user = User.builder()
                    .openid(openid)
                    .createTime(LocalDateTime.now())
                    .build();
            userMapper.insert(user);
        }

        return user;
    }

    @Override
    @Transactional
    public User register(UserRegisterDTO userRegisterDTO) {
        String openid = getOpenid(userRegisterDTO.getCode());

        if(openid==null||openid.isEmpty()){
            throw new LoginFailedException(MessageConstant.LOGIN_FAILED);
        }

        User existUser = userMapper.getByOpenid(openid);
        if(existUser != null){
            throw new RuntimeException("该微信账号已注册");
        }

        User phoneUser = userMapper.getByPhone(userRegisterDTO.getPhone());
        if(phoneUser != null){
            throw new RuntimeException("该手机号已被注册");
        }

        if(userRegisterDTO.getLongitude() == null || userRegisterDTO.getLatitude() == null){
            throw new RuntimeException("地址坐标不能为空");
        }

        List<ShopAddress> shopAddresses = shopAddressMapper.listAllActive();
        if(shopAddresses == null || shopAddresses.isEmpty()){
            throw new RuntimeException("暂无可用商家地址");
        }

        boolean inRange = false;
        for(ShopAddress shopAddress : shopAddresses){
            double distance = calculateDistance(
                userRegisterDTO.getLatitude(),
                userRegisterDTO.getLongitude(),
                shopAddress.getLatitude(),
                shopAddress.getLongitude()
            );
            if(distance <= 5.0){
                inRange = true;
                break;
            }
        }

        if(!inRange){
            throw new RuntimeException("注册地址不在商家配送范围内（方圆5公里）");
        }

        User user = User.builder()
                .openid(openid)
                .name(userRegisterDTO.getName())
                .phone(userRegisterDTO.getPhone())
                .sex(userRegisterDTO.getSex())
                .longitude(userRegisterDTO.getLongitude())
                .latitude(userRegisterDTO.getLatitude())
                .createTime(LocalDateTime.now())
                .build();
        userMapper.insert(user);

        AddressBook addressBook = AddressBook.builder()
                .userId(user.getId())
                .consignee(userRegisterDTO.getName())
                .phone(userRegisterDTO.getPhone())
                .sex(userRegisterDTO.getSex())
                .provinceCode(userRegisterDTO.getProvinceCode())
                .provinceName(userRegisterDTO.getProvinceName())
                .cityCode(userRegisterDTO.getCityCode())
                .cityName(userRegisterDTO.getCityName())
                .districtCode(userRegisterDTO.getDistrictCode())
                .districtName(userRegisterDTO.getDistrictName())
                .detail(userRegisterDTO.getDetail())
                .label(userRegisterDTO.getLabel())
                .isDefault(1)
                .build();
        addressBookMapper.insert(addressBook);

        return user;
    }

    private String getOpenid(String code){
        Map<String,String> map = new HashMap<>();
        map.put("appid",weChatProperties.getAppid());
        map.put("secret",weChatProperties.getSecret());
        map.put("js_code",code);
        map.put("grant_type","authorization_code");
        String json = HttpClientUtil.doGet(WX_Login, map);

        JSONObject jsonObject = JSON.parseObject(json);
        String openid = jsonObject.getString("openid");
        return openid;
    }

    private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return EARTH_RADIUS * c;
    }
}
