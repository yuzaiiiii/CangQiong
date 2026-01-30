package com.sky.mapper;

import com.sky.entity.SetmealSalesStatistics;
import com.sky.dto.SalesStatisticsQueryDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SetmealSalesStatisticsMapper {

    /**
     * 插入或更新套餐销售统计
     * @param setmealSalesStatistics
     */
    void insertOrUpdate(SetmealSalesStatistics setmealSalesStatistics);

    /**
     * 分页查询套餐销售统计
     * @param salesStatisticsQueryDTO
     * @return
     */
    List<SetmealSalesStatistics> pageQuery(SalesStatisticsQueryDTO salesStatisticsQueryDTO);

    /**
     * 根据套餐ID查询销售统计
     * @param setmealId
     * @return
     */
    @Select("SELECT * FROM setmeal_sales_statistics WHERE setmeal_id = #{setmealId}")
    SetmealSalesStatistics getBySetmealId(Long setmealId);

    /**
     * 查询销售数量前N的套餐
     * @param limit
     * @return
     */
    List<SetmealSalesStatistics> getTopByQuantity(Integer limit);

    /**
     * 查询销售金额前N的套餐
     * @param limit
     * @return
     */
    List<SetmealSalesStatistics> getTopByAmount(Integer limit);
}