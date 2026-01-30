package com.sky.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class PurchaseHistoryPageQueryDTO implements Serializable {

    private int page;

    private int pageSize;

    private Long userId;

    private String name;
}
