package com.sky.service;

import com.sky.entity.UserRemark;

import java.util.List;

public interface UserRemarkService {

    /**
     * 获取当前用户的历史备注列表
     * @return
     */
    List<UserRemark> listByCurrentUser();

    /**
     * 根据用户ID查询历史备注
     * @param userId
     * @return
     */
    List<UserRemark> listByUserId(Long userId);

    /**
     * 删除历史备注
     * @param id
     */
    void deleteById(Long id);
}
