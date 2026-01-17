package com.sky.mapper;

import com.sky.entity.ShopAddress;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ShopAddressMapper {

    @Select("select * from shop_address where status = 1")
    List<ShopAddress> listAllActive();
}
