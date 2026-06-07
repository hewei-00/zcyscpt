package com.example.mapper;

import com.example.entity.GoodsDetail;
import com.example.entity.User;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 操作goodsDetail相关数据接口
*/
public interface GoodsDetailMapper {

    /**
      * 新增
    */
    int insert(GoodsDetail goodsDetail);

    /**
      * 删除
    */
    int deleteById(Integer id);

    /**
      * 修改
    */
    int updateById(GoodsDetail goodsDetail);

    /**
      * 根据ID查询
    */
    GoodsDetail selectById(Integer id);



    /**
      * 查询所有
    */
    List<GoodsDetail> selectAll(GoodsDetail goodsDetail);


    @Select("SELECT gd.*, g.name AS goodsName FROM goods_detail gd LEFT JOIN goods g ON gd.goods_id = g.id WHERE gd.goods_id = #{goodsId}")
    GoodsDetail selectByGoodsId(Integer goodsId);
}
