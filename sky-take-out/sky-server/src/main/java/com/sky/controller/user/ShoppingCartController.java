package com.sky.controller.user;

import com.sky.dto.ShoppingCartDTO;
import com.sky.entity.ShoppingCart;
import com.sky.result.Result;
import com.sky.service.ShoppingCartService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/shoppingCart")
@Slf4j
@Api(tags = "C端购物车相关接口")
public class ShoppingCartController {

    @Autowired
    private ShoppingCartService shoppingCartService;
    
    @Autowired
    private UserRemarkService userRemarkService;
    
    @Autowired
    private DishFlavorMapper dishFlavorMapper;
    
    private ShoppingCartDTO shoppingCartDTO;

    @PostMapping("/add")
    @ApiOperation("添加购物车")
    public Result add(@RequestBody ShoppingCartDTO shoppingCartDTO) {
        this.shoppingCartDTO = shoppingCartDTO;
        log.info("添加购物车，商品信息为：{}", shoppingCartDTO);
        shoppingCartService.addShoppingCart(shoppingCartDTO);
        return Result.success();
    }

    @GetMapping("/list")
    @ApiOperation("查看购物车")
    public Result<List<ShoppingCart>> list() {
        List<ShoppingCart> list = shoppingCartService.showShoppingCart();
        return Result.success(list);
    }

    @DeleteMapping("/clean")
    @ApiOperation("清空购物车")
    public Result clean(){
        shoppingCartService.cleanShoppingCart();
        return Result.success();
    }

    @PostMapping("/sub")
    @ApiOperation("删除一个商品")
    public Result sub(@RequestBody ShoppingCartDTO shoppingCartDTO) {
        log.info("删除购物车中光电一个商品：{}", shoppingCartDTO);
        shoppingCartService.subShoppingCart(shoppingCartDTO);
        return Result.success();
    }
    
    @PostMapping("/update")
    @ApiOperation("更新购物车商品数量和备注")
    public Result update(@RequestBody ShoppingCartDTO shoppingCartDTO) {
        log.info("更新购物车商品数量和备注：{}", shoppingCartDTO);
        shoppingCartService.updateShoppingCart(shoppingCartDTO);
        return Result.success();
    }
    
    @GetMapping("/flavors/{dishId}")
    @ApiOperation("获取菜品口味列表")
    public Result<List<DishFlavor>> getFlavors(@PathVariable Long dishId) {
        log.info("获取菜品口味列表，菜品ID：{}", dishId);
        List<DishFlavor> flavors = dishFlavorMapper.getByDishId(dishId);
        return Result.success(flavors);
    }
    
    @GetMapping("/remarks")
    @ApiOperation("获取历史备注列表")
    public Result<List<UserRemark>> getRemarks(@RequestParam(required = false) Long dishId, 
                                               @RequestParam(required = false) Long setmealId) {
        log.info("获取历史备注列表，菜品ID：{}，套餐ID：{}", dishId, setmealId);
        List<UserRemark> remarks = userRemarkService.list(dishId, setmealId);
        return Result.success(remarks);
    }
}
