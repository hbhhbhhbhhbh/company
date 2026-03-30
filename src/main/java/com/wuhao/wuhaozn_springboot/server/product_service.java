package com.wuhao.wuhaozn_springboot.server;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wuhao.wuhaozn_springboot.bean.product_bean;
import com.wuhao.wuhaozn_springboot.mapper.product_mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
public class product_service  implements product_ser{

    @Autowired
    product_mapper productMapper;

    @Override
    public int insert_product(product_bean productBean) {

        int code= productMapper.insert_product(productBean);

       return code;
    }

    @Override
    public IPage<product_bean> select_product(Page<product_bean> page) {

        return productMapper.select_page(page);
    }

    @Override
    public IPage<product_bean> select_jub_product(Page<product_bean> page, String productName) {


        return productMapper.select_jub_page(page,productName);
    }

    @Override
    public boolean delete_id(int id) {

        boolean tf=productMapper.delete_id(id);
        return tf;
    }
    @Override
    public boolean updateimage(String product_image,int id){

       return productMapper.update_image_name(product_image,id);

    }

    @Override
    public product_bean select_detailpage(String product_name) {

        return productMapper.select_detailpage(product_name);
    }

    @Override
    public List<product_bean> select_product() {
        return productMapper.select_product();
    }

    @Override
    public product_bean select_product_by_id(int id) {
        return productMapper.select_product_by_id(id);
    }

    @Override
    public boolean append_product_images(int id, String product_images) {
        product_bean productBean = productMapper.selectById(id);
        if (productBean == null) {
            return false;
        }
        String mergedImages = mergeImageList(productBean.getProduct_images(), product_images);
        productBean.setProduct_images(mergedImages);
        return productMapper.updateById(productBean) == 1;
    }

    @Override
    public int update_product(product_bean productBean) {
        return productMapper.update_product(productBean);
    }

    private String mergeImageList(String existing, String appended) {
        Set<String> merged = new LinkedHashSet<>();
        appendImages(merged, existing);
        appendImages(merged, appended);
        return String.join(",", merged);
    }

    private void appendImages(Set<String> target, String source) {
        if (!StringUtils.hasText(source)) {
            return;
        }
        String[] items = source.split("[,，]");
        for (String item : items) {
            String value = item == null ? "" : item.trim();
            if (!value.isEmpty()) {
                target.add(value);
            }
        }
    }

}
