package com.sky.service.impl;

import com.sky.context.BaseContext;
import com.sky.entity.UserRemark;
import com.sky.mapper.UserRemarkMapper;
import com.sky.service.UserRemarkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserRemarkServiceImpl implements UserRemarkService {

    @Autowired
    private UserRemarkMapper userRemarkMapper;

    @Override
    public List<UserRemark> getHistoryRemarks() {
        Long userId = BaseContext.getCurrentId();
        return userRemarkMapper.getByUserId(userId);
    }

    @Override
    public void saveRemark(String remark) {
        if (remark == null || remark.trim().isEmpty()) {
            return;
        }
        Long userId = BaseContext.getCurrentId();
        UserRemark existing = userRemarkMapper.getByUserIdAndRemark(userId, remark);
        if (existing == null) {
            UserRemark userRemark = UserRemark.builder()
                    .userId(userId)
                    .remark(remark)
                    .createTime(LocalDateTime.now())
                    .build();
            userRemarkMapper.insert(userRemark);
        }
    }
}
