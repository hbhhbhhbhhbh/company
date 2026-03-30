package com.wuhao.wuhaozn_springboot.bean;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.stereotype.Component;

@Component
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@TableName("product_table")
public class product_bean {
    int id;
    String product_name;
    String product_price;
    String product_model;
    String product_brief;
    Integer category_id;
    String product_images;
    String product_image;
    String product_content;
    @TableField(exist = false)
    String category_name;

}
