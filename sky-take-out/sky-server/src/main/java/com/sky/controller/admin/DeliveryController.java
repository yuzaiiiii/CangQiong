package com.sky.controller.admin;

import com.sky.dto.RiderAssignDTO;
import com.sky.dto.RiderLocationDTO;
import com.sky.entity.Rider;
import com.sky.result.Result;
import com.sky.service.DeliveryService;
import com.sky.vo.RiderInfoVO;
import com.sky.vo.RiderLocationVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController("adminDeliveryController")
@RequestMapping("/admin/delivery")
@Api(tags = "管理端配送相关接口")
@Slf4j
public class DeliveryController {

    @Autowired
    private DeliveryService deliveryService;

    @Autowired
    private com.sky.mapper.RiderMapper riderMapper;

    @GetMapping("/riders")
    @ApiOperation("获取所有骑手列表")
    public Result<List<RiderInfoVO>> listAllRiders() {
        log.info("获取所有骑手列表");
        List<RiderInfoVO> list = deliveryService.listAllRiders();
        return Result.success(list);
    }

    @GetMapping("/riders/available")
    @ApiOperation("获取可用骑手列表")
    public Result<List<RiderInfoVO>> listAvailableRiders() {
        log.info("获取可用骑手列表");
        List<RiderInfoVO> list = deliveryService.listAvailableRiders();
        return Result.success(list);
    }

    @PostMapping("/assign")
    @ApiOperation("分配骑手")
    public Result assignRider(@RequestBody RiderAssignDTO riderAssignDTO) {
        log.info("分配骑手，订单ID：{}，骑手ID：{}", riderAssignDTO.getOrderId(), riderAssignDTO.getRiderId());
        deliveryService.assignRider(riderAssignDTO);
        return Result.success();
    }

    @GetMapping("/riderLocation/{orderId}")
    @ApiOperation("获取订单骑手位置")
    public Result<RiderLocationVO> getRiderLocation(@PathVariable Long orderId) {
        log.info("获取订单骑手位置，订单ID：{}", orderId);
        RiderLocationVO vo = deliveryService.getRiderLocationByOrderId(orderId);
        return Result.success(vo);
    }

    @PostMapping("/riderLocation")
    @ApiOperation("更新骑手位置（骑手端调用）")
    public Result updateRiderLocation(@RequestBody RiderLocationDTO riderLocationDTO) {
        log.info("更新骑手位置，骑手ID：{}", riderLocationDTO.getRiderId());
        deliveryService.updateRiderLocation(riderLocationDTO);
        return Result.success();
    }

    @PutMapping("/pickup/{orderId}")
    @ApiOperation("骑手取餐")
    public Result riderPickup(@PathVariable Long orderId) {
        log.info("骑手取餐，订单ID：{}", orderId);
        deliveryService.riderPickup(orderId);
        return Result.success();
    }

    @PutMapping("/deliver/{orderId}")
    @ApiOperation("骑手送达")
    public Result riderDeliver(@PathVariable Long orderId) {
        log.info("骑手送达，订单ID：{}", orderId);
        deliveryService.riderDeliver(orderId);
        return Result.success();
    }

    @PostMapping("/rider")
    @ApiOperation("新增骑手")
    public Result addRider(@RequestBody Rider rider) {
        log.info("新增骑手：{}", rider.getName());
        rider.setStatus(1);
        rider.setCreateTime(LocalDateTime.now());
        rider.setUpdateTime(LocalDateTime.now());
        riderMapper.insert(rider);
        return Result.success();
    }

    @PutMapping("/rider")
    @ApiOperation("修改骑手信息")
    public Result updateRider(@RequestBody Rider rider) {
        log.info("修改骑手信息：{}", rider.getId());
        rider.setUpdateTime(LocalDateTime.now());
        riderMapper.update(rider);
        return Result.success();
    }

    @PutMapping("/rider/status/{id}")
    @ApiOperation("修改骑手状态")
    public Result updateRiderStatus(@PathVariable Long id, @RequestParam Integer status) {
        log.info("修改骑手状态，骑手ID：{}，状态：{}", id, status);
        Rider rider = new Rider();
        rider.setId(id);
        rider.setStatus(status);
        rider.setUpdateTime(LocalDateTime.now());
        riderMapper.update(rider);
        return Result.success();
    }

    @DeleteMapping("/rider/{id}")
    @ApiOperation("删除骑手")
    public Result deleteRider(@PathVariable Long id) {
        log.info("删除骑手：{}", id);
        riderMapper.deleteById(id);
        return Result.success();
    }
}
