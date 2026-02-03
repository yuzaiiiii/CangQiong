package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.dto.DishPurchaseStatisticsDTO;
import com.sky.dto.PurchaseHistoryPageQueryDTO;
import com.sky.entity.PurchaseHistory;
import com.sky.vo.DishPurchaseStatisticsVO;
import com.sky.vo.PurchaseHistoryVO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 购买历史Mapper
 */
@Mapper
public interface PurchaseHistoryMapper {

    /**
     * 插入购买历史记录
     * @param purchaseHistory
     */
    @Insert("insert into purchase_history (user_id, dish_id, setmeal_id, order_id, dish_name, dish_image, " +
            "dish_flavor, quantity, unit_price, total_amount, purchase_time) " +
            "values (#{userId}, #{dishId}, #{setmealId}, #{orderId}, #{dishName}, #{dishImage}, " +
            "#{dishFlavor}, #{quantity}, #{unitPrice}, #{totalAmount}, #{purchaseTime})")
    void insert(PurchaseHistory purchaseHistory);

    /**
     * 批量插入购买历史记录
     * @param purchaseHistoryList
     */
    void insertBatch(List<PurchaseHistory> purchaseHistoryList);

    /**
     * 分页查询用户购买历史
     * @param purchaseHistoryPageQueryDTO
     * @return
     */
    Page<PurchaseHistoryVO> pageQuery(PurchaseHistoryPageQueryDTO purchaseHistoryPageQueryDTO);

    /**
     * 查询菜品购买统计
     * @param dishPurchaseStatisticsDTO
     * @return
     */
    Page<DishPurchaseStatisticsVO> dishStatistics(DishPurchaseStatisticsDTO dishPurchaseStatisticsDTO);

    /**
     * 根据用户ID查询购买历史
     * @param userId
     * @return
     */
    @Select("select * from purchase_history where user_id = #{userId} order by purchase_time desc")
    List<PurchaseHistory> getByUserId(Long userId);

    /**
     * 根据订单ID查询购买历史
     * @param orderId
     * @return
     */
    @Select("select * from purchase_history where order_id = #{orderId}")
    List<PurchaseHistory> getByOrderId(Long orderId);
}
