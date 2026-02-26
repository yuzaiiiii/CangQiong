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
public class RiderInfoVO implements Serializable {

    private Long id;

    private String name;

    private String phone;

    private String avatar;

    private Integer status;

    private Integer currentOrderCount;
}
