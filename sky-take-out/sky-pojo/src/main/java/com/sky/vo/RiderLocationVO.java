package com.sky.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 骑手位置VO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RiderLocationVO implements Serializable {

    private static final long serialVersionUID = 1L;

    //骑手id
    private Long riderId;

    //骑手姓名
    private String riderName;

    //骑手手机号
    private String riderPhone;

    //纬度
    private BigDecimal latitude;

    //经度
    private BigDecimal longitude;

    //位置更新时间
    private LocalDateTime updateTime;
}
