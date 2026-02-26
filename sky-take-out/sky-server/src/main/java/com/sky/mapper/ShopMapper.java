package com.sky.mapper;

import com.sky.entity.Shop;
import org.apache.ibatis.annotations.*;

@Mapper
public interface ShopMapper {

    /**
     * 获取店铺信息
     */
    @Select("select * from shop where id = #{id}")
    Shop getById(Long id);

    /**
     * 获取默认店铺(第一个)
     */
    @Select("select * from shop limit 1")
    Shop getDefaultShop();

    /**
     * 更新店铺信息
     */
    void update(Shop shop);

    /**
     * 更新店铺状态
     */
    @Update("update shop set status = #{status} where id = #{id}")
    void updateStatus(@Param("id") Long id, @Param("status") Integer status);
}
