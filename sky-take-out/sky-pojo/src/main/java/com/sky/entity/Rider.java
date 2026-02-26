package com.sky.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 骑手
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Rider implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    //骑手姓名
    private String name;

    //手机号
    private String phone;

    //密码
    private String password;

    //头像
    private String avatar;

    //状态 0休息中 1接单中 2配送中
    private Integer status;

    //当前纬度
    private BigDecimal currentLat;

    //当前经度
    private BigDecimal currentLng;

    //位置更新时间
    private LocalDateTime locationUpdateTime;

    //创建时间
    private LocalDateTime createTime;

    //更新时间
    private LocalDateTime updateTime;

    //是否删除
    private Integer isDelete;
}
