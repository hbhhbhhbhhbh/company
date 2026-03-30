package com.wuhao.wuhaozn_springboot.server;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wuhao.wuhaozn_springboot.bean.product_bean;

import java.util.List;

public interface product_ser {

    public int insert_product(product_bean productBean);
    public IPage<product_bean> select_product(Page<product_bean> page);
    public IPage<product_bean> select_jub_product(Page<product_bean> page,String productName);
    public boolean delete_id (int id);
    public boolean updateimage(String product_image,int id);
    public product_bean select_detailpage(String product_name);
    public List<product_bean> select_product();
    public product_bean select_product_by_id(int id);
    public boolean append_product_images(int id,String product_images);
    public int update_product(product_bean productBean);
}
