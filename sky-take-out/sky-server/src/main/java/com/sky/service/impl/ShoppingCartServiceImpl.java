package com.sky.service.impl;

import com.alibaba.fastjson.JSON;
import com.sky.context.BaseContext;
import com.sky.dto.ShoppingCartDTO;
import com.sky.entity.Dish;
import com.sky.entity.Setmeal;
import com.sky.entity.ShoppingCart;
import com.sky.entity.UserRemark;
import com.sky.mapper.DishMapper;
import com.sky.mapper.SetmealMapper;
import com.sky.mapper.ShoppingCartMapper;
import com.sky.mapper.UserRemarkMapper;
import com.sky.service.ShoppingCartService;
import com.sky.vo.ShoppingCartVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ShoppingCartServiceImpl implements ShoppingCartService {

    @Autowired
    private ShoppingCartMapper shoppingCartMapper;

    @Autowired
    private DishMapper dishMapper;

    @Autowired
    private SetmealMapper setmealMapper;

    @Autowired
    private UserRemarkMapper userRemarkMapper;

    @Override
    public void addShoppingCart(ShoppingCartDTO shoppingCartDTO) {
        //判断当前加入购物车中的商品是否已经存在（需要考虑口味详情）
        ShoppingCart shoppingCart = new ShoppingCart();
        BeanUtils.copyProperties(shoppingCartDTO, shoppingCart);
        Long userId = BaseContext.getCurrentId();
        shoppingCart.setUserId(userId);

        //将口味详情Map转换为JSON字符串
        if (shoppingCartDTO.getFlavorDetails() != null) {
            String flavorDetailsJson = JSON.toJSONString(shoppingCartDTO.getFlavorDetails());
            shoppingCart.setFlavorDetails(flavorDetailsJson);
        }

        //查询是否存在相同商品（包括口味）
        List<ShoppingCart> list = shoppingCartMapper.list(shoppingCart);

        //如果已经存在，增加数量
        if (list != null && list.size() > 0) {
            ShoppingCart cart = list.get(0);
            //如果传入了指定数量，则增加指定数量，否则默认加1
            Integer addNumber = shoppingCartDTO.getNumber() != null ? shoppingCartDTO.getNumber() : 1;
            cart.setNumber(cart.getNumber() + addNumber);
            shoppingCartMapper.updateNumberById(cart);
        } else {
            //不存在，则插入一条购物车数据
            Long dishId = shoppingCartDTO.getDishId();
            if (dishId != null) {
                //本次添加到购物车的为菜品
                Dish dish = dishMapper.getById(dishId);
                shoppingCart.setName(dish.getName());
                shoppingCart.setImage(dish.getImage());
                shoppingCart.setAmount(dish.getPrice());
            } else {
                //本次添加到购物车的为套餐
                Long setmealId = shoppingCartDTO.getSetmealId();
                Setmeal setmeal = setmealMapper.getById(setmealId);
                shoppingCart.setName(setmeal.getName());
                shoppingCart.setImage(setmeal.getImage());
                shoppingCart.setAmount(setmeal.getPrice());
            }
            //设置数量（如果传入了数量则使用传入的，否则默认为1）
            shoppingCart.setNumber(shoppingCartDTO.getNumber() != null ? shoppingCartDTO.getNumber() : 1);
            shoppingCart.setCreateTime(LocalDateTime.now());
            shoppingCartMapper.insert(shoppingCart);
        }

        //保存用户备注到历史记录
        if (shoppingCartDTO.getRemark() != null && !shoppingCartDTO.getRemark().trim().isEmpty()) {
            saveOrUpdateUserRemark(userId, shoppingCartDTO.getRemark());
        }
    }

    /**
     * 保存或更新用户历史备注
     * @param userId
     * @param remark
     */
    private void saveOrUpdateUserRemark(Long userId, String remark) {
        UserRemark existRemark = userRemarkMapper.getByUserIdAndRemark(userId, remark);
        if (existRemark != null) {
            //已存在，更新使用次数
            userRemarkMapper.updateUseCount(existRemark);
        } else {
            //不存在，插入新记录
            UserRemark userRemark = UserRemark.builder()
                    .userId(userId)
                    .remark(remark)
                    .useCount(1)
                    .createTime(LocalDateTime.now())
                    .updateTime(LocalDateTime.now())
                    .build();
            userRemarkMapper.insert(userRemark);
        }
    }

    /**
     * 查看购物车
     * @return
     */
    @Override
    public List<ShoppingCartVO> showShoppingCart() {
        //获取微信用户id
        Long userId = BaseContext.getCurrentId();
        ShoppingCart shoppingCart = ShoppingCart.builder().userId(userId).build();
        List<ShoppingCart> list = shoppingCartMapper.list(shoppingCart);

        //转换为VO，将JSON格式的flavorDetails转换为Map
        return list.stream().map(cart -> {
            ShoppingCartVO vo = new ShoppingCartVO();
            BeanUtils.copyProperties(cart, vo);
            //将JSON字符串转换为Map
            if (cart.getFlavorDetails() != null && !cart.getFlavorDetails().isEmpty()) {
                try {
                    Map<String, String> flavorMap = JSON.parseObject(cart.getFlavorDetails(), Map.class);
                    vo.setFlavorDetails(flavorMap);
                } catch (Exception e) {
                    log.error("解析口味详情失败: {}", cart.getFlavorDetails(), e);
                }
            }
            return vo;
        }).collect(Collectors.toList());
    }

    /**
     * 清空购物车
     */
    @Override
    public void cleanShoppingCart() {
        //获取微信用户id
        Long userId = BaseContext.getCurrentId();
        shoppingCartMapper.deleteByUserId(userId);
    }

    @Override
    public void subShoppingCart(ShoppingCartDTO shoppingCartDTO) {
        ShoppingCart shoppingCart = new ShoppingCart();
        BeanUtils.copyProperties(shoppingCartDTO, shoppingCart);
        //设置查询条件，查询当前登录用户的购物车数据
        shoppingCart.setUserId(BaseContext.getCurrentId());

        //将口味详情Map转换为JSON字符串
        if (shoppingCartDTO.getFlavorDetails() != null) {
            String flavorDetailsJson = JSON.toJSONString(shoppingCartDTO.getFlavorDetails());
            shoppingCart.setFlavorDetails(flavorDetailsJson);
        }

        List<ShoppingCart> list = shoppingCartMapper.list(shoppingCart);

        if (list != null && list.size() > 0) {
            shoppingCart = list.get(0);
            if (shoppingCart.getNumber() == 1) {
                //如果份数为1,直接删除当前记录
                shoppingCartMapper.deleteById(shoppingCart.getId());
            } else {
                //如果是多份，修改份数
                shoppingCart.setNumber(shoppingCart.getNumber() - 1);
                shoppingCartMapper.updateNumberById(shoppingCart);
            }
        }
    }

    /**
     * 修改购物车商品数量
     * @param id 购物车ID
     * @param number 数量
     */
    @Override
    public void updateNumber(Long id, Integer number) {
        if (number == null || number < 1) {
            throw new IllegalArgumentException("数量必须大于0");
        }
        ShoppingCart cart = shoppingCartMapper.getById(id);
        if (cart == null) {
            throw new RuntimeException("购物车商品不存在");
        }
        cart.setNumber(number);
        shoppingCartMapper.updateNumberById(cart);
    }

    /**
     * 修改购物车商品备注
     * @param id 购物车ID
     * @param remark 备注
     */
    @Override
    public void updateRemark(Long id, String remark) {
        ShoppingCart cart = shoppingCartMapper.getById(id);
        if (cart == null) {
            throw new RuntimeException("购物车商品不存在");
        }
        cart.setRemark(remark);
        shoppingCartMapper.updateRemarkById(cart);

        //保存用户备注到历史记录
        if (remark != null && !remark.trim().isEmpty()) {
            saveOrUpdateUserRemark(BaseContext.getCurrentId(), remark);
        }
    }
}
