package com.sky.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FavoriteItemVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long favoriteId;

    private Integer type;

    private String name;

    private BigDecimal price;

    private String image;

    private String description;

    private LocalDateTime createTime;
}
