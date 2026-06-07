package com.example.service;

import cn.hutool.core.util.ObjectUtil;
import com.example.entity.Account;
import com.example.entity.Seller;
import com.example.exception.CustomException;
import com.example.mapper.SellerMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 管理员业务处理
 **/
@Service
public class SellerService {

    @Resource
    private SellerMapper sellerMapper;

    /**
     * 新增
     */
    public void add(Seller seller) {
        Seller dbSeller = sellerMapper.selectByUsername(seller.getUsername());
        if (ObjectUtil.isNotNull(dbSeller)) {
            throw new CustomException("用户不存在");
        }
        if (ObjectUtil.isEmpty(seller.getPassword())) {
            seller.setPassword("seller");
        }
        if (ObjectUtil.isEmpty(seller.getName())) {
            seller.setName(seller.getUsername());
        }
        seller.setRole("商户");
        sellerMapper.insert(seller);
    }

    /**
     * 删除
     */
    public void deleteById(Integer id) {
        sellerMapper.deleteById(id);
    }

    /**
     * 修改
     */
    public void updateById(Seller seller) {
        sellerMapper.updateById(seller);
    }

    /**
     * 根据ID查询
     */
    public Seller selectById(Integer id) {
        return sellerMapper.selectById(id);
    }

    /**
     * 查询所有
     */
    public List<Seller> selectAll(Seller seller) {
        return sellerMapper.selectAll(seller);
    }

    /**
     * 分页查询
     */
    public PageInfo<Seller> selectPage(Seller seller, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Seller> list = sellerMapper.selectAll(seller);
        return PageInfo.of(list);
    }

    /**
     * 登录
     */
    public Account login(Account account) {
        Seller dbSeller = sellerMapper.selectByUsername(account.getUsername());
        if (ObjectUtil.isNull(dbSeller)) {
            throw new CustomException("用户不存在");
        }
        if (!account.getPassword().equals(dbSeller.getPassword())) {
            throw new CustomException("账号或密码错误");
        }
        return dbSeller;
    }

    /**
     * 修改密码
     */
    public void updatePassword(Account account) {
        Seller dbSeller = sellerMapper.selectByUsername(account.getUsername());
        if (ObjectUtil.isNull(dbSeller)) {
            throw new CustomException("用户不存在");
        }
        if (!account.getPassword().equals(dbSeller.getPassword())) {
            throw new CustomException("原密码错误");
        }
        dbSeller.setPassword(account.getNewPassword());
        sellerMapper.updateById(dbSeller);
    }

}
