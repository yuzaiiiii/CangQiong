package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.dto.PurchaseHistoryDTO;
import com.sky.entity.Orders;
import com.sky.entity.OrderDetail;
import com.sky.vo.DishStatisticsVO;
import com.sky.dto.DishStatisticsDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 购买历史Mapper
 */
@Mapper
public interface PurchaseHistoryMapper {

    /**
     * 分页查询用户购买历史
     * @param purchaseHistoryDTO
     * @param userId
     * @return
     */
    Page<Orders> pageQuery(PurchaseHistoryDTO purchaseHistoryDTO, @Param("userId") Long userId);

    /**
     * 根据订单id查询订单明细
     * @param orderId
     * @return
     */
    @Select("select * from order_detail where order_id = #{orderId}")
    List<OrderDetail> getDetailsByOrderId(Long orderId);

    /**
     * 分页查询菜品销售统计
     * @param dishStatisticsDTO
     * @return
     */
    Page<DishStatisticsVO> pageQueryDishStatistics(DishStatisticsDTO dishStatisticsDTO);

    /**
     * 查询所有菜品销售统计（不分页，用于导出）
     * @param dishStatisticsDTO
     * @return
     */
    List<DishStatisticsVO> queryDishStatistics(DishStatisticsDTO dishStatisticsDTO);
}
