package com.sky.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.sky.constant.MessageConstant;
import com.sky.dto.UserLoginDTO;
import com.sky.dto.UserRegisterDTO;
import com.sky.entity.AddressBook;
import com.sky.entity.Store;
import com.sky.entity.User;
import com.sky.exception.AddressBookBusinessException;
import com.sky.exception.LoginFailedException;
import com.sky.exception.RegisterException;
import com.sky.mapper.AddressBookMapper;
import com.sky.mapper.StoreMapper;
import com.sky.mapper.UserMapper;
import com.sky.properties.WeChatProperties;
import com.sky.service.UserService;
import com.sky.util.DistanceCalculator;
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

    private static final double MAX_DISTANCE_KM = 5.0;

    //微信接口服务地址
    public static final String WX_Login = "https://api.weixin.qq.com/sns/jscode2session";

    @Autowired
    private WeChatProperties  weChatProperties;

    @Autowired
    private UserMapper  userMapper;

    @Autowired
    private StoreMapper storeMapper;

    @Autowired
    private AddressBookMapper addressBookMapper;

    /**
     * 微信登录
     * @param userLoginDTO
     * @return
     */
    @Override
    public User wxLogin(UserLoginDTO userLoginDTO) {

        String openid = getOpenid(userLoginDTO.getCode());

        //判断openid是否为空，为空则登录失败
        if(openid==null||openid.isEmpty()){
            throw new LoginFailedException(MessageConstant.LOGIN_FAILED);
        }

        //判断当前用户是否微信用户
        User user = userMapper.getByOpenid(openid);

        //如果是新用户自动完成注册]
        if(user==null){
            user = User.builder()
                    .openid(openid)
                    .createTime(LocalDateTime.now())
                    .build();
            userMapper.insert(user);
        }

        user.setLastLoginTime(LocalDateTime.now());
        userMapper.update(user);

        //返回用户对象
        return user;
    }

    /**
     * 用户注册
     * @param userRegisterDTO
     * @return
     */
    @Override
    @Transactional
    public User register(UserRegisterDTO userRegisterDTO) {
        log.info("用户注册：{}", userRegisterDTO);

        String phone = userRegisterDTO.getPhone();
        if (phone == null || phone.isEmpty()) {
            throw new RegisterException("手机号不能为空");
        }

        User existUser = userMapper.getByPhone(phone);
        if (existUser != null) {
            throw new RegisterException("该手机号已被注册");
        }

        boolean isInRange = checkUserAddressInRange(userRegisterDTO.getLongitude(), userRegisterDTO.getLatitude());
        if (!isInRange) {
            throw new AddressBookBusinessException("您的地址不在配送范围内，请更换地址后再注册");
        }

        User user = User.builder()
                .name(userRegisterDTO.getName())
                .phone(phone)
                .sex(userRegisterDTO.getSex())
                .idNumber(userRegisterDTO.getIdNumber())
                .avatar(userRegisterDTO.getAvatar())
                .longitude(userRegisterDTO.getLongitude())
                .latitude(userRegisterDTO.getLatitude())
                .createTime(LocalDateTime.now())
                .lastLoginTime(LocalDateTime.now())
                .build();

        userMapper.insert(user);

        AddressBook addressBook = AddressBook.builder()
                .userId(user.getId())
                .consignee(userRegisterDTO.getConsignee())
                .phone(userRegisterDTO.getConsigneePhone())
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

    private boolean checkUserAddressInRange(java.math.BigDecimal userLng, java.math.BigDecimal userLat) {
        if (userLng == null || userLat == null) {
            return false;
        }

        List<Store> operatingStores = storeMapper.getOperatingStores();
        if (operatingStores == null || operatingStores.isEmpty()) {
            return false;
        }

        for (Store store : operatingStores) {
            if (DistanceCalculator.isWithinRange(userLat, userLng, store.getLatitude(), store.getLongitude(), MAX_DISTANCE_KM)) {
                return true;
            }
        }

        return false;
    }

    /**
     * 调用微信接口服务获取微信用户id
     * @param code
     * @return
     */
    private String getOpenid(String code){
        //调用微信接口服务，获得当前用户的openid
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
}
