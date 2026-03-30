package com.wuhao.wuhaozn_springboot.server;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wuhao.wuhaozn_springboot.bean.category_bean;
import com.wuhao.wuhaozn_springboot.mapper.category_mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class category_ser implements category_service {

    @Autowired
    category_mapper categoryMapper;

    @Override
    public int insert_category(category_bean categoryBean) {
        return categoryMapper.insert(categoryBean);
    }

    @Override
    public IPage<category_bean> select_category_page(int page, int limit) {
        Page<category_bean> categoryPage = new Page<>(page, limit);
        return categoryMapper.selectPage(categoryPage, null);
    }

    @Override
    public int delete_category(int id) {
        return categoryMapper.deleteById(id);
    }

    @Override
    public int update_category(category_bean categoryBean) {
        return categoryMapper.updateById(categoryBean);
    }

    @Override
    public List<category_bean> select_category_by_name(String name) {
        QueryWrapper<category_bean> queryWrapper = new QueryWrapper<>();
        if (name != null && !name.isEmpty()) {
            queryWrapper.like("category_name", name);
        }
        return categoryMapper.selectList(queryWrapper);
    }
}
