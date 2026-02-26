package com.sky.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 骑手位置记录
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RiderLocation implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long riderId;

    private Double latitude;

    private Double longitude;

    private String address;

    private LocalDateTime createTime;
}
