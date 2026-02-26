package com.sky.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 骑手信息
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Rider implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private String name;

    private String phone;

    private String avatar;

    private Integer status;

    private Double currentLatitude;

    private Double currentLongitude;

    private String currentAddress;

    private LocalDateTime locationUpdateTime;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
