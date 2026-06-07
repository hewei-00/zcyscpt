package com.example.controller;

import com.example.common.Result;
import com.example.entity.GoodsDetail;
import com.example.service.GoodsDetailService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 管理员前端操作接口
 **/
@RestController
@RequestMapping("/goodsDetail")
public class GoodsDetailController {

    @Resource
    private GoodsDetailService goodsDetailService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody GoodsDetail goodsDetail) {
        goodsDetailService.add(goodsDetail);
        return Result.success();
    }

    /**
     * 删除
     */
    @DeleteMapping("/delete/{id}")
    public Result deleteById(@PathVariable Integer id) {
        goodsDetailService.deleteById(id);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result updateById(@RequestBody GoodsDetail goodsDetail) {
        goodsDetailService.updateById(goodsDetail);
        return Result.success();
    }

    /**
     * 根据ID查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        GoodsDetail goodsDetail = goodsDetailService.selectById(id);
        return Result.success(goodsDetail);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(GoodsDetail goodsDetail) {
        List<GoodsDetail> list = goodsDetailService.selectAll(goodsDetail);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(GoodsDetail goodsDetail,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<GoodsDetail> page = goodsDetailService.selectPage(goodsDetail, pageNum, pageSize);
        return Result.success(page);
    }


}
