package com.sky.controller.user;

import com.sky.dto.ShoppingCartDTO;
import com.sky.entity.UserRemark;
import com.sky.result.Result;
import com.sky.service.ShoppingCartService;
import com.sky.service.UserRemarkService;
import com.sky.vo.ShoppingCartVO;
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

    @PostMapping("/add")
    @ApiOperation("添加购物车")
    public Result add(@RequestBody ShoppingCartDTO shoppingCartDTO) {
        log.info("添加购物车，商品信息为：{}", shoppingCartDTO);
        shoppingCartService.addShoppingCart(shoppingCartDTO);
        return Result.success();
    }

    @GetMapping("/list")
    @ApiOperation("查看购物车")
    public Result<List<ShoppingCartVO>> list() {
        List<ShoppingCartVO> list = shoppingCartService.showShoppingCart();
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
        log.info("删除购物车中一个商品：{}", shoppingCartDTO);
        shoppingCartService.subShoppingCart(shoppingCartDTO);
        return Result.success();
    }

    @PutMapping("/number/{id}")
    @ApiOperation("修改购物车商品数量")
    public Result updateNumber(@PathVariable Long id, @RequestParam Integer number) {
        log.info("修改购物车商品数量，id：{}，数量：{}", id, number);
        shoppingCartService.updateNumber(id, number);
        return Result.success();
    }

    @PutMapping("/remark/{id}")
    @ApiOperation("修改购物车商品备注")
    public Result updateRemark(@PathVariable Long id, @RequestParam String remark) {
        log.info("修改购物车商品备注，id：{}，备注：{}", id, remark);
        shoppingCartService.updateRemark(id, remark);
        return Result.success();
    }

    @GetMapping("/remarks")
    @ApiOperation("获取用户历史备注列表")
    public Result<List<UserRemark>> listUserRemarks() {
        List<UserRemark> list = userRemarkService.listByCurrentUser();
        return Result.success(list);
    }
}
