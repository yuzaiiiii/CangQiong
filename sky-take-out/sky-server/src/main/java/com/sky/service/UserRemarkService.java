package com.sky.service;

import com.sky.dto.UserRemarkDTO;
import com.sky.entity.UserRemark;

import java.util.List;

public interface UserRemarkService {

    /**
     * 获取用户历史备注列表
     * @param dishId 菜品ID
     * @param setmealId 套餐ID
     * @return
     */
    List<UserRemark> list(Long dishId, Long setmealId);

    /**
     * 添加用户备注
     * @param userRemarkDTO
     */
    void addRemark(UserRemarkDTO userRemarkDTO);

    /**
     * 使用备注（增加使用次数）
     * @param id
     */
    void useRemark(Long id);

    /**
     * 删除用户备注
     * @param id
     */
    void deleteRemark(Long id);
}