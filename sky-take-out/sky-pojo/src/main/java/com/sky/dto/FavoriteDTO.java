package com.sky.dto;

import lombok.Data;
import java.io.Serializable;

@Data
public class FavoriteDTO implements Serializable {

    private Long dishId;

    private Long setmealId;

}
