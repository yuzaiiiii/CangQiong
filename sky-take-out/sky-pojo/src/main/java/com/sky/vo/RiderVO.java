package com.sky.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 骑手VO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RiderVO implements Serializable {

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

    //当前纬度
    private BigDecimal currentLat;

    //当前经度
    private BigDecimal currentLng;

    //位置更新时间
    private LocalDateTime locationUpdateTime;

    //当前订单数
    private Integer currentOrderCount;
}
