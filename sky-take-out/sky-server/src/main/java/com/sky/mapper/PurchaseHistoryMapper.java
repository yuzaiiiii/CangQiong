package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.dto.PurchaseHistoryPageQueryDTO;
import com.sky.entity.PurchaseHistory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface PurchaseHistoryMapper {

    void insert(PurchaseHistory purchaseHistory);

    Page<PurchaseHistory> pageQuery(PurchaseHistoryPageQueryDTO purchaseHistoryPageQueryDTO);

    @Select("select * from purchase_history where id = #{id}")
    PurchaseHistory getById(Long id);
}
