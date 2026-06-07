package com.example.mapper;

import com.example.entity.News;
import com.example.entity.User;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 操作news相关数据接口
*/
public interface NewsMapper {

    /**
      * 新增
    */
    int insert(News news);

    /**
      * 删除
    */
    int deleteById(Integer id);

    /**
      * 修改
    */
    int updateById(News news);

    /**
      * 根据ID查询
    */
    News selectById(Integer id);



    /**
      * 查询所有
    */
    List<News> selectAll(News news);

    News selectByName(String name);
}
