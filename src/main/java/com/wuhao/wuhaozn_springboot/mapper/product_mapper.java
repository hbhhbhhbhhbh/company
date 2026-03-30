package com.wuhao.wuhaozn_springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wuhao.wuhaozn_springboot.bean.product_bean;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface product_mapper extends BaseMapper<product_bean> {

        @Insert("insert into product_table(product_name,product_price,product_model,product_brief,category_id,product_images,product_image,product_content) values (#{product_name},#{product_price},#{product_model},#{product_brief},#{category_id},#{product_images},#{product_image},#{product_content})")
        @Options(useGeneratedKeys = true,keyColumn = "id",keyProperty = "id")
        public int insert_product(product_bean product);

        @Select("select p.*,c.category_name as category_name from product_table p left join category_table c on p.category_id=c.id")
        public IPage<product_bean> select_page(Page<product_bean> page);

        @Select("select p.*,c.category_name as category_name from product_table p left join category_table c on p.category_id=c.id where p.product_name=#{productName}")
        public  IPage<product_bean> select_jub_page(Page<product_bean> page,String productName);

        @Delete("delete from product_table where id=#{id}")
        public boolean delete_id(int id);

        @Update("update product_table set product_image=#{product_image} where id=#{id}")
        public boolean update_image_name(String product_image,int id);

        @Update("update product_table set product_name=#{product_name},product_price=#{product_price},product_model=#{product_model},product_brief=#{product_brief},category_id=#{category_id},product_images=#{product_images},product_image=#{product_image},product_content=#{product_content} where id=#{id}")
        public int update_product(product_bean product);

        //详情页
        @Select("select p.*,c.category_name as category_name from product_table p left join category_table c on p.category_id=c.id where p.product_name=#{product_name} order by p.id desc limit 1")
        public product_bean select_detailpage(String product_name);

        @Select("select p.*,c.category_name as category_name from product_table p left join category_table c on p.category_id=c.id")
        public List<product_bean> select_product();

        @Select("select p.*,c.category_name as category_name from product_table p left join category_table c on p.category_id=c.id where p.id=#{id}")
        public product_bean select_product_by_id(int id);
}
