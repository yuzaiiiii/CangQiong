package com.sky.mapper;

import com.sky.entity.Store;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface StoreMapper {

    /**
     * 查询所有营业中的商家
     * @return
     */
    @Select("select id, longitude, latitude from store where status = 0")
    List<Store> getOperatingStores();

    /**
     * 根据ID查询商家
     * @param id
     * @return
     */
    @Select("select * from store where id = #{id}")
    Store getById(Long id);
}
