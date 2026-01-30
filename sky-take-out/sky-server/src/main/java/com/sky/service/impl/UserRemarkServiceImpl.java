package com.sky.service.impl;

import com.sky.context.BaseContext;
import com.sky.dto.UserRemarkDTO;
import com.sky.entity.UserRemark;
import com.sky.mapper.UserRemarkMapper;
import com.sky.service.UserRemarkService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class UserRemarkServiceImpl implements UserRemarkService {

    @Autowired
    private UserRemarkMapper userRemarkMapper;

    /**
     * 获取用户历史备注列表
     * @param dishId 菜品ID
     * @param setmealId 套餐ID
     * @return
     */
    @Override
    public List<UserRemark> list(Long dishId, Long setmealId) {
        Long userId = BaseContext.getCurrentId();
        List<UserRemark> remarks = null;
        
        if (dishId != null) {
            remarks = userRemarkMapper.getByUserIdAndDishId(userId, dishId);
        } else if (setmealId != null) {
            remarks = userRemarkMapper.getByUserIdAndSetmealId(userId, setmealId);
        }
        
        return remarks;
    }

    /**
     * 添加用户备注
     * @param userRemarkDTO
     */
    @Override
    public void addRemark(UserRemarkDTO userRemarkDTO) {
        Long userId = BaseContext.getCurrentId();
        
        // 检查是否已存在相同的备注
        UserRemark existingRemark = userRemarkMapper.getByContent(
            userId, userRemarkDTO.getDishId(), userRemarkDTO.getSetmealId(), userRemarkDTO.getRemarkContent());
        
        if (existingRemark != null) {
            // 如果已存在，只增加使用次数
            userRemarkMapper.updateUseCount(existingRemark.getId());
        } else {
            // 如果不存在，插入新记录
            UserRemark userRemark = new UserRemark();
            BeanUtils.copyProperties(userRemarkDTO, userRemark);
            userRemark.setUserId(userId);
            userRemark.setCreateTime(LocalDateTime.now());
            userRemark.setUseCount(1);
            userRemarkMapper.insert(userRemark);
        }
    }

    /**
     * 使用备注（增加使用次数）
     * @param id
     */
    @Override
    public void useRemark(Long id) {
        userRemarkMapper.updateUseCount(id);
    }

    /**
     * 删除用户备注
     * @param id
     */
    @Override
    public void deleteRemark(Long id) {
        userRemarkMapper.deleteById(id);
    }
}