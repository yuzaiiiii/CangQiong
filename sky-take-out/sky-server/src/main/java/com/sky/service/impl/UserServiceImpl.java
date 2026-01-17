package com.sky.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.sky.constant.MessageConstant;
import com.sky.constant.MessageConstant;
import com.sky.dto.UserLoginDTO;
import com.sky.dto.UserRegisterDTO;
import com.sky.entity.AddressBook;
import com.sky.entity.User;
import com.sky.exception.AddressOutOfRangeException;
import com.sky.exception.LoginFailedException;
import com.sky.exception.PhoneAlreadyExistsException;
import com.sky.mapper.AddressBookMapper;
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
import java.util.Map;

@Service
@Slf4j
public class UserServiceImpl implements UserService {

    //微信接口服务地址
    public static final String WX_Login = "https://api.weixin.qq.com/sns/jscode2session";

    @Autowired
    private WeChatProperties  weChatProperties;

    @Autowired
    private UserMapper  userMapper;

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

        //如果是新用户自动完成注册
        if(user==null){
            user = User.builder()
                    .openid(openid)
                    .createTime(LocalDateTime.now())
                    .build();
            userMapper.insert(user);
        } else {
            // 更新最后登录时间
            user.setLastLoginTime(LocalDateTime.now());
            userMapper.update(user);
        }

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
        // 1. 获取openid
        String openid = getOpenid(userRegisterDTO.getCode());
        if (openid == null || openid.isEmpty()) {
            throw new LoginFailedException(MessageConstant.LOGIN_FAILED);
        }

        // 2. 校验手机号唯一性
        User existingUser = userMapper.getByPhone(userRegisterDTO.getPhone());
        if (existingUser != null) {
            throw new PhoneAlreadyExistsException(MessageConstant.PHONE_NUMBER_ALREADY_EXISTS);
        }

        // 3. 校验地址范围（此处简化为模拟校验，实际需要实现根据商家地址计算距离的逻辑）
        boolean isInRange = checkAddressInRange(userRegisterDTO.getLongitude(), userRegisterDTO.getLatitude());
        if (!isInRange) {
            throw new AddressOutOfRangeException(MessageConstant.ADDRESS_OUT_OF_RANGE);
        }

        // 4. 创建用户
        User user = User.builder()
                .openid(openid)
                .phone(userRegisterDTO.getPhone())
                .name(userRegisterDTO.getName())
                .sex(userRegisterDTO.getSex())
                .idNumber(userRegisterDTO.getIdNumber())
                .avatar(userRegisterDTO.getAvatar())
                .createTime(LocalDateTime.now())
                .lastLoginTime(LocalDateTime.now())
                .build();
        userMapper.insert(user);

        // 5. 创建默认地址
        AddressBook addressBook = new AddressBook();
        addressBook.setUserId(user.getId());
        addressBook.setPhone(userRegisterDTO.getPhone());
        addressBook.setConsignee(userRegisterDTO.getConsignee());
        addressBook.setDetail(userRegisterDTO.getAddress());
        addressBook.setLongitude(userRegisterDTO.getLongitude());
        addressBook.setLatitude(userRegisterDTO.getLatitude());
        addressBook.setIsDefault(1);
        addressBookMapper.insert(addressBook);

        return user;
    }

    /**
     * 校验地址是否在配送范围内
     * @param longitude 用户经度
     * @param latitude 用户纬度
     * @return 是否在范围内
     */
    private boolean checkAddressInRange(Double longitude, Double latitude) {
        // TODO: 实现根据商家地址计算距离的逻辑
        // 模拟：假设所有地址都在范围内，实际需要查询商家地址并计算距离
        // 距离计算公式：可以使用 Haversine 公式计算两点之间的距离
        // 示例：如果用户坐标在任何商家坐标的 5km 范围内，则返回 true
        return true;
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
