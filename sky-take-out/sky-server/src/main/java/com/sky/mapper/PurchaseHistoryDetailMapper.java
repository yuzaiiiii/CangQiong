package com.sky.mapper;

import com.sky.entity.PurchaseHistoryDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface PurchaseHistoryDetailMapper {

    /**
     * 批量插入购买历史详情
     * @param purchaseHistoryDetails
     */
    void insertBatch(List<PurchaseHistoryDetail> purchaseHistoryDetails);

    /**
     * 根据购买历史ID查询详情列表
     * @param purchaseHistoryId
     * @return
     */
    @Select("SELECT * FROM purchase_history_detail WHERE purchase_history_id = #{purchaseHistoryId}")
    List<PurchaseHistoryDetail> getByPurchaseHistoryId(Long purchaseHistoryId);

    /**
     * 根据订单ID查询详情列表
     * @param orderId
     * @return
     */
    List<PurchaseHistoryDetail> getByOrderId(Long orderId);
}