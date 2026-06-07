package com.example.service;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.example.entity.Account;
import com.example.entity.Video;
import com.example.entity.User;
import com.example.exception.CustomException;
import com.example.mapper.VideoMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 业务处理
 **/
@Service
public class VideoService {

    @Resource
    private VideoMapper videoMapper;

    /**
     * 新增
     */
    public void add(Video video) {
        videoMapper.insert(video);
    }

    /**
     * 删除
     */
    public void deleteById(Integer id) {
        videoMapper.deleteById(id);
    }

    /**
     * 修改
     */
    public void updateById(Video video) {
        videoMapper.updateById(video);
    }

    /**
     * 根据ID查询
     */
    public Video selectById(Integer id) {
        return videoMapper.selectById(id);
    }

    /**
     * 查询所有
     */
    public List<Video> selectAll(Video video) {
        return videoMapper.selectAll(video);
    }

    /**
     * 分页查询
     */
    public PageInfo<Video> selectPage(Video video, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Video> list = videoMapper.selectAll(video);
        return PageInfo.of(list);
    }




}
