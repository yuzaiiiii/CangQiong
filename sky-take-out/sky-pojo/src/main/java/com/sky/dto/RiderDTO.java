package com.sky.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * 骑手DTO
 */
@Data
public class RiderDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    //骑手姓名
    private String name;

    //手机号
    private String phone;

    //头像
    private String avatar;

    //状态 0休息中 1接单中 2配送中
    private Integer status;
}
