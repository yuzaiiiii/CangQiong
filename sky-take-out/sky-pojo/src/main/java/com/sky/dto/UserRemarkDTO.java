package com.sky.dto;

import lombok.Data;
import java.io.Serializable;

@Data
public class UserRemarkDTO implements Serializable {

    private Long id;
    private Long dishId;
    private Long setmealId;
    private String remarkContent;
}