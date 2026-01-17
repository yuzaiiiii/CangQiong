package com.sky.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 用户历史备注
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserNoteHistory implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    //用户id
    private Long userId;

    //备注内容
    private String note;

    //创建时间
    private LocalDateTime createTime;
}
