package com.sky.mapper;

import com.sky.entity.PurchaseHistory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Mapper
public interface PurchaseHistoryMapper {

    /**
     * 批量插入购买历史记录
     * @param purchaseHistories
     */
    void batchInsert(List<PurchaseHistory> purchaseHistories);

    /**
     * 查询用户的购买历史
     * @param userId
     * @return
     */
    @Select("select * from purchase_history where user_id = #{userId} order by purchase_time desc")
    List<PurchaseHistory> listByUserId(Long userId);

    /**
     * 统计菜品的购买次数
     * @param dishId
     * @return
     */
    @Select("select sum(number) from purchase_history where dish_id = #{dishId}")
    Integer countByDishId(Long dishId);

    /**
     * 统计时间段内各菜品的购买量
     * @param map
     * @return
     */
    List<Map<String, Object>> statisticsByDish(Map<String, Object> map);

    /**
     * 查询热门菜品（购买次数最多的前N名）
     * @param limit
     * @return
     */
    List<Map<String, Object>> getPopularDishes(Integer limit);
}