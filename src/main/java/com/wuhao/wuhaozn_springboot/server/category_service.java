package com.wuhao.wuhaozn_springboot.server;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.wuhao.wuhaozn_springboot.bean.category_bean;

import java.util.List;

public interface category_service {
    int insert_category(category_bean categoryBean);
    IPage<category_bean> select_category_page(int page, int limit);
    int delete_category(int id);
    int update_category(category_bean categoryBean);
    List<category_bean> select_category_by_name(String name);
}
