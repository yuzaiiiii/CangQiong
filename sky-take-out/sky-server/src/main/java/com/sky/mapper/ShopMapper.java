package com.sky.mapper;

import com.sky.entity.Shop;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ShopMapper {

    @Select("select * from shop where id = #{id}")
    Shop getById(Long id);

    @Select("select * from shop limit 1")
    Shop getDefaultShop();
}
