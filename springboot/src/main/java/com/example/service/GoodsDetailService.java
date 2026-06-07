package com.example.service;

import cn.hutool.core.util.ObjectUtil;
import com.example.entity.Account;
import com.example.entity.GoodsDetail;
import com.example.entity.User;
import com.example.exception.CustomException;
import com.example.mapper.GoodsDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 业务处理
 **/
@Service
public class GoodsDetailService {

    @Resource
    private GoodsDetailMapper goodsDetailMapper;
    public GoodsDetail getByGoodsId(Integer goodsId) {
        return goodsDetailMapper.selectByGoodsId(goodsId);
    }

    /**
     * 新增
     */
    public void add(GoodsDetail goodsDetail) {

        goodsDetailMapper.insert(goodsDetail);
    }

    /**
     * 删除
     */
    public void deleteById(Integer id) {
        goodsDetailMapper.deleteById(id);
    }

    /**
     * 修改
     */
    public void updateById(GoodsDetail goodsDetail) {
        goodsDetailMapper.updateById(goodsDetail);
    }

    /**
     * 根据ID查询
     */
    public GoodsDetail selectById(Integer id) {
        return goodsDetailMapper.selectById(id);
    }

    /**
     * 查询所有
     */
    public List<GoodsDetail> selectAll(GoodsDetail goodsDetail) {
        return goodsDetailMapper.selectAll(goodsDetail);
    }

    /**
     * 分页查询
     */
    public PageInfo<GoodsDetail> selectPage(GoodsDetail goodsDetail, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<GoodsDetail> list = goodsDetailMapper.selectAll(goodsDetail);
        return PageInfo.of(list);
    }




}
