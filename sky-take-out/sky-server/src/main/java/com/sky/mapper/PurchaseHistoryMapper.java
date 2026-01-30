package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.dto.PurchaseHistoryPageQueryDTO;
import com.sky.entity.PurchaseHistory;
import com.sky.vo.DishSalesStatisticsVO;
import com.sky.vo.PurchaseHistoryVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface PurchaseHistoryMapper {

    void insert(PurchaseHistory purchaseHistory);

    void insertBatch(List<PurchaseHistory> purchaseHistoryList);

    Page<PurchaseHistoryVO> pageQuery(PurchaseHistoryPageQueryDTO purchaseHistoryPageQueryDTO);

    @Select("select * from purchase_history where id = #{id}")
    PurchaseHistory getById(Long id);

    @Select("select * from purchase_history where user_id = #{userId}")
    List<PurchaseHistory> getByUserId(Long userId);

    List<DishSalesStatisticsVO> getDishSalesStatistics();
}
