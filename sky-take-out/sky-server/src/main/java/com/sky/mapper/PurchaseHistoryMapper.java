package com.sky.mapper;

import com.sky.entity.PurchaseHistory;
import com.sky.dto.PurchaseHistoryPageQueryDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface PurchaseHistoryMapper {

    /**
     * 插入购买历史记录
     * @param purchaseHistory
     */
    void insert(PurchaseHistory purchaseHistory);

    /**
     * 分页查询购买历史
     * @param purchaseHistoryPageQueryDTO
     * @return
     */
    List<PurchaseHistory> pageQuery(PurchaseHistoryPageQueryDTO purchaseHistoryPageQueryDTO);

    /**
     * 根据ID查询购买历史
     * @param id
     * @return
     */
    @Select("SELECT * FROM purchase_history WHERE id = #{id}")
    PurchaseHistory getById(Long id);

    /**
     * 根据订单ID查询购买历史
     * @param orderId
     * @return
     */
    @Select("SELECT * FROM purchase_history WHERE order_id = #{orderId}")
    PurchaseHistory getByOrderId(Long orderId);

    /**
     * 根据用户ID查询购买历史数量
     * @param userId
     * @return
     */
    @Select("SELECT COUNT(*) FROM purchase_history WHERE user_id = #{userId}")
    Integer countByUserId(Long userId);
}