package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.dto.PurchaseHistoryPageQueryDTO;
import com.sky.entity.PurchaseHistory;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PurchaseHistoryMapper {

    void insertBatch(List<PurchaseHistory> purchaseHistoryList);

    Page<PurchaseHistory> pageQuery(PurchaseHistoryPageQueryDTO pageQueryDTO);

    List<PurchaseHistory> getByUserId(@Param("userId") Long userId);
}
