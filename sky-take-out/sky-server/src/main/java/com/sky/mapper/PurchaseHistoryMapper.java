package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.dto.PurchaseHistoryPageQueryDTO;
import com.sky.entity.PurchaseHistory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface PurchaseHistoryMapper {

    void insert(PurchaseHistory purchaseHistory);

    void insertBatch(List<PurchaseHistory> purchaseHistoryList);

    Page<PurchaseHistory> pageQuery(PurchaseHistoryPageQueryDTO purchaseHistoryPageQueryDTO);

    @Select("select * from purchase_history where user_id = #{userId} order by purchase_time desc")
    List<PurchaseHistory> getByUserId(Long userId);

    @Select("select * from purchase_history where order_id = #{orderId}")
    List<PurchaseHistory> getByOrderId(Long orderId);

    @Select("select count(*) from purchase_history where user_id = #{userId}")
    Integer countByUserId(Long userId);
}
