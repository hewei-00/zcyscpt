package com.example.controller;

import com.example.common.Result;
import com.example.entity.Goods;
import com.example.entity.GoodsDetail;
import com.example.service.GoodsDetailService;
import com.example.service.GoodsService;
import com.example.utils.QrCodeUtil;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 管理员前端操作接口
 **/
@RestController
@RequestMapping("/goods")
public class GoodsController {

    @Resource
    private GoodsService goodsService;
    @Resource
    private GoodsDetailService goodsDetailService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody Goods goods) {
        goodsService.add(goods);
        return Result.success();
    }

    /**
     * 删除
     */
    @DeleteMapping("/delete/{id}")
    public Result deleteById(@PathVariable Integer id) {
        goodsService.deleteById(id);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result updateById(@RequestBody Goods goods) {
        goodsService.updateById(goods);
        return Result.success();
    }

    /**
     * 根据ID查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Goods goods = goodsService.selectById(id);
        return Result.success(goods);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(Goods goods) {
        List<Goods> list = goodsService.selectAll(goods);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(Goods goods,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<Goods> page = goodsService.selectPage(goods, pageNum, pageSize);
        return Result.success(page);
    }

    @GetMapping("/generateQrCode/{goodsId}")
    public Result generateQrCode(@PathVariable Integer goodsId) {
        // 1. 查询商品信息（需要已有的 GoodsMapper）
        Goods goods = goodsService.selectById(goodsId);
        if (goods == null) {
            return Result.error("商品不存在");
        }
        // 2. 确定二维码内容：通常是一个可以访问的溯源详情页 URL
        // 例如：http://localhost:8080/front/trace?code=xxx 或 ?goodsId=xxx
        String baseUrl = "http://localhost:5173"; // 根据实际前端地址
        String traceUrl = baseUrl + "/front/trace?goodsId=" + goodsId;
        // 如果使用了 trace_code 字段，可以用 trace_code 替代 goodsId
        // String traceUrl = baseUrl + "/front/trace?code=" + goods.getTraceCode();

        // 3. 生成二维码 Base64

        String qrCodeBase64 = QrCodeUtil.generateQrCodeBase64(traceUrl, 300, 300);

        Map<String, String> data = new HashMap<>();
        data.put("qrCodeBase64", qrCodeBase64);
        data.put("qrContent", traceUrl);
        return Result.success(data);
    }


@GetMapping("/trace/detail")
public Result traceDetail(@RequestParam Integer goodsId) {
    GoodsDetail trace = goodsDetailService.getByGoodsId(goodsId);
    if (trace == null) {
        return Result.error("暂无溯源信息");
    }

    return Result.success(trace);
}
}
