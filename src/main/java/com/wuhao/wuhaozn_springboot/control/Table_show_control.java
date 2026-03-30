package com.wuhao.wuhaozn_springboot.control;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wuhao.wuhaozn_springboot.bean.Image_bean;
import com.wuhao.wuhaozn_springboot.bean.product_bean;
import com.wuhao.wuhaozn_springboot.server.image_ser;
import com.wuhao.wuhaozn_springboot.server.product_ser;
import com.wuhao.wuhaozn_springboot.util.StateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.LinkedHashSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Controller
@RequestMapping("/product")
public class Table_show_control {
    @Autowired
    product_ser productService;
    @Autowired
    image_ser imageService;

    @GetMapping("/product_show_table")
    @ResponseBody
    public  Map<String, Object> product_show_table(@RequestParam("page") int num,@RequestParam("limit") int size){
        Page<product_bean> page = new Page<product_bean>(num,size);

        IPage<product_bean> iPage= productService.select_product(page);

        long tatol = iPage.getTotal();

        List<product_bean> list =  iPage.getRecords();


        Map<String,Object> map =new HashMap<>();

        map.put("code",0);
        map.put("msg","");
        map.put("count",tatol);
        map.put("data",list);

        return map;
    }

    @GetMapping("/product_showjubu_table")
    @ResponseBody
    public Map<String,Object>  product_showjubu_table(@RequestParam("page") int num,@RequestParam("limit") int size,@RequestParam("product_name") String name){

        Page<product_bean> product_beanPage =new Page<>(num,size);

        IPage<product_bean> iPage = productService.select_jub_product(product_beanPage,name);

        List<product_bean> list =  iPage.getRecords();
        Map<String,Object> map =new HashMap<>();

        map.put("code",0);
        map.put("msg","");
        map.put("count",iPage.getTotal());
        map.put("data",list);
        return map;
    }




    @PostMapping("/delete_id")
    @ResponseBody
    public StateUtil product_tables(@RequestParam("id") int id){
        boolean tf=productService.delete_id(id);
        System.out.println(tf);
        if(tf){

            return new StateUtil("成功",200);

        }

        return new StateUtil("失败",400);
    }

    @PostMapping("/updateimage")
    @ResponseBody
    public  StateUtil updateimage(String product_image,int id){

       boolean a= productService.updateimage(product_image,id);
        System.out.println(a);
        if(a){
            return  new StateUtil("成功",200);
        }
        return  new StateUtil("失败",400);

    }

    @GetMapping("/detail")
    @ResponseBody
    public product_bean product_detail(@RequestParam("id") int id) {
        return productService.select_product_by_id(id);
    }

    @PostMapping("/update_product")
    @ResponseBody
    public StateUtil update_product(product_bean productBean) {
        if (productBean == null || productBean.getId() <= 0) {
            return new StateUtil("参数错误", 400);
        }
        String normalized = normalizeImages(productBean.getProduct_images(), productBean.getProduct_image());
        if (normalized.isEmpty()) {
            return new StateUtil("请至少上传一张产品图片", 400);
        }
        productBean.setProduct_images(normalized);
        productBean.setProduct_image(normalized.split(",")[0]);
        int updated = productService.update_product(productBean);
        if (updated == 1) {
            return new StateUtil("更新成功", 200);
        }
        return new StateUtil("更新失败", 400);
    }

    @PostMapping("/add_images")
    @ResponseBody
    public StateUtil add_images(@RequestParam("id") int id, @RequestParam("product_images") String productImages) {
        boolean merged = productService.append_product_images(id, productImages);
        if (!merged) {
            return new StateUtil("产品不存在或更新失败", 400);
        }
        product_bean productBean = productService.select_product_by_id(id);
        if (productBean == null) {
            return new StateUtil("产品不存在", 400);
        }
        String[] images = productImages.split("[,，]");
        for (String image : images) {
            if (image == null || image.trim().isEmpty()) {
                continue;
            }
            int splitIndex = image.lastIndexOf("/");
            if (splitIndex < 0 || splitIndex == image.length() - 1) {
                continue;
            }
            Image_bean imageBean = new Image_bean();
            imageBean.setImage_name(image.substring(splitIndex + 1));
            imageBean.setImage_type("2");
            imageBean.setImage_to("1");
            imageBean.setImage_to_id(id);
            imageService.insert_image(imageBean);
        }
        return new StateUtil("成功", 200);
    }


   @PostMapping("/show_detailpage")
   @ResponseBody
   public StateUtil show_detailpage(String name, HttpSession httpSession){
       product_bean productBean= productService.select_detailpage(name);
       httpSession.setAttribute("detailpage_name",productBean.getProduct_name());
       httpSession.setAttribute("detailpage_content",productBean.getProduct_content());
        return new StateUtil("成功",200);
   }

    private String normalizeImages(String images, String cover) {
        Set<String> set = new LinkedHashSet<>();
        appendImageSource(set, cover);
        appendImageSource(set, images);
        return String.join(",", set);
    }

    private void appendImageSource(Set<String> set, String source) {
        if (source == null || source.trim().isEmpty()) {
            return;
        }
        String[] arr = source.split("[,，]");
        for (String item : arr) {
            String val = item == null ? "" : item.trim();
            if (!val.isEmpty()) {
                set.add(val);
            }
        }
    }





    @GetMapping("/product_table")
    public String product_table(){


        return "page/table";
}}
