package com.sky.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RiderLocationVO implements Serializable {

    private Long riderId;

    private String riderName;

    private String riderPhone;

    private String riderAvatar;

    private Double latitude;

    private Double longitude;

    private String address;

    private Integer remainingTime;

    private Double remainingDistance;
}
