package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.entity.PurchaseHistory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;
import java.util.Map;

@Mapper
public interface PurchaseHistoryMapper {

    void insert(PurchaseHistory purchaseHistory);

    Page<PurchaseHistory> pageQueryByUserId(Long userId);

    @Select("select * from purchase_history where id = #{id}")
    PurchaseHistory getById(Long id);

    List<PurchaseHistory> listByUserId(Long userId);

    @Select("select * from dish_purchase_statistics order by total_purchases desc")
    List<Map<String, Object>> getDishPurchaseRanking();

    void updateStatistics(Map<String, Object> params);

    void insertStatistics(Map<String, Object> params);

    @Select("select count(*) from dish_purchase_statistics where dish_id = #{dishId}")
    Integer existsStatistics(Long dishId);
}
