package com.sky.service.impl;

import com.sky.context.BaseContext;
import com.sky.entity.UserRemark;
import com.sky.mapper.UserRemarkMapper;
import com.sky.service.UserRemarkService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class UserRemarkServiceImpl implements UserRemarkService {

    @Autowired
    private UserRemarkMapper userRemarkMapper;

    /**
     * 获取当前用户的历史备注列表
     * @return
     */
    @Override
    public List<UserRemark> listByCurrentUser() {
        Long userId = BaseContext.getCurrentId();
        return userRemarkMapper.listByUserId(userId);
    }

    /**
     * 根据用户ID查询历史备注
     * @param userId
     * @return
     */
    @Override
    public List<UserRemark> listByUserId(Long userId) {
        return userRemarkMapper.listByUserId(userId);
    }

    /**
     * 删除历史备注
     * @param id
     */
    @Override
    public void deleteById(Long id) {
        userRemarkMapper.deleteById(id);
    }
}
